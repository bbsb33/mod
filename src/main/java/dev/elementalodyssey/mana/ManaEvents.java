package dev.elementalodyssey.mana;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerPlayer;

/** Точки расширения для снаряжения (бонус к запасу) и стихий (родная среда). */
public final class ManaEvents {
    public static final Event<MaxManaBonus> MAX_MANA_BONUS = EventFactory.createArrayBacked(MaxManaBonus.class,
            listeners -> player -> {
                int total = 0;
                for (MaxManaBonus listener : listeners) total += listener.bonus(player);
                return total;
            });

    public static final Event<RegenMultiplier> REGEN_MULTIPLIER = EventFactory.createArrayBacked(RegenMultiplier.class,
            listeners -> player -> {
                float total = 1.0f;
                for (RegenMultiplier listener : listeners) total *= listener.multiplier(player);
                return total;
            });

    private ManaEvents() {
    }

    @FunctionalInterface
    public interface MaxManaBonus {
        int bonus(ServerPlayer player);
    }

    @FunctionalInterface
    public interface RegenMultiplier {
        float multiplier(ServerPlayer player);
    }
}
