package dev.elementalodyssey.mana;

import dev.elementalodyssey.network.ManaSyncPayload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Серверная логика. Будущие заклинания вызывают только tryCast. */
public final class ManaManager {
    private static final int SYNC_INTERVAL_TICKS = 5;

    private ManaManager() {
    }

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            boolean sync = server.getTickCount() % SYNC_INTERVAL_TICKS == 0;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!player.isAlive() || player.isSpectator()) continue;
                ManaState next = get(player).tick(maxMana(player), ManaEvents.REGEN_MULTIPLIER.invoker().multiplier(player));
                player.setAttached(ManaAttachments.MANA, next);
                if (sync) sync(player);
            }
        });
    }

    public static ManaState get(ServerPlayer player) {
        return player.getAttachedOrCreate(ManaAttachments.MANA);
    }

    public static int maxMana(ServerPlayer player) {
        int total = ManaState.BASE_MAX_MANA + ManaEvents.MAX_MANA_BONUS.invoker().bonus(player);
        return Math.clamp(total, 0, ManaState.HARD_MAX_MANA);
    }

    public static boolean tryCast(ServerPlayer player, SpellTier tier, int manaCost) {
        if (manaCost < tier.minMana() || manaCost > tier.maxMana()) {
            throw new IllegalArgumentException("Cost " + manaCost + " is outside tier " + tier);
        }
        ManaState state = get(player);
        if (!state.canCast(manaCost)) return false;

        ManaState next = state.afterCast(manaCost, tier.overload());
        player.setAttached(ManaAttachments.MANA, next);
        if (next.exhausted()) {
            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, ManaState.EXHAUSTION_TICKS, 1));
        }
        sync(player);
        return true;
    }

    public static void reset(ServerPlayer player) {
        player.setAttached(ManaAttachments.MANA, get(player).full(maxMana(player)));
        player.removeEffect(MobEffects.SLOWNESS);
        sync(player);
    }

    public static void sync(ServerPlayer player) {
        if (!ServerPlayNetworking.canSend(player, ManaSyncPayload.TYPE)) return;
        ManaState state = get(player);
        ServerPlayNetworking.send(player, new ManaSyncPayload(
                state.mana(), maxMana(player), state.overload(), state.exhaustionTicks()));
    }
}
