package dev.elementalodyssey.command;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import dev.elementalodyssey.mana.ManaManager;
import dev.elementalodyssey.mana.ManaState;
import dev.elementalodyssey.mana.SpellTier;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/** Отладочная команда: /eo mana get | cast <тир> | reset */
public final class ManaCommand {
    private ManaCommand() {
    }

    public static void initialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registries, environment) -> {
            var cast = Commands.literal("cast");
            for (SpellTier tier : SpellTier.values()) {
                cast.then(Commands.literal(tier.name().toLowerCase(java.util.Locale.ROOT))
                        .executes(context -> cast(context, tier)));
            }
            dispatcher.register(Commands.literal("eo")
                    .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                    .then(Commands.literal("mana")
                            .then(Commands.literal("get").executes(ManaCommand::show))
                            .then(cast)
                            .then(Commands.literal("reset").executes(context -> {
                                ManaManager.reset(context.getSource().getPlayerOrException());
                                return show(context);
                            }))));
        });
    }

    private static int cast(CommandContext<CommandSourceStack> context, SpellTier tier) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        if (!ManaManager.tryCast(player, tier, tier.minMana())) {
            context.getSource().sendFailure(Component.translatable("message.elemental_odyssey.cannot_cast"));
            return 0;
        }
        return show(context);
    }

    private static int show(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        ManaState state = ManaManager.get(player);
        context.getSource().sendSuccess(() -> Component.translatable("message.elemental_odyssey.mana",
                (int) state.mana(), ManaManager.maxMana(player), (int) state.overload(),
                state.exhaustionTicks() / 20), false);
        return 1;
    }
}
