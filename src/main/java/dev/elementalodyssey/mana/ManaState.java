package dev.elementalodyssey.mana;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/** Неизменяемое состояние маны игрока. Вся игровая арифметика здесь. */
public record ManaState(float mana, float overload, int exhaustionTicks, int ticksSinceCast) {
    public static final int BASE_MAX_MANA = 100;
    public static final int HARD_MAX_MANA = 500;
    public static final float REGEN_PER_TICK = 5.0f / 20.0f;
    public static final float MAX_OVERLOAD = 100.0f;
    public static final int EXHAUSTION_TICKS = 6 * 20;
    // В спецификации спад перегрузки не задан: 3 с паузы, затем 5% в секунду
    public static final int DECAY_DELAY_TICKS = 3 * 20;
    public static final float DECAY_PER_TICK = 5.0f / 20.0f;

    public static final ManaState DEFAULT = new ManaState(BASE_MAX_MANA, 0, 0, DECAY_DELAY_TICKS);

    public static final Codec<ManaState> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.FLOAT.fieldOf("mana").forGetter(ManaState::mana),
            Codec.FLOAT.fieldOf("overload").forGetter(ManaState::overload),
            Codec.INT.fieldOf("exhaustion_ticks").forGetter(ManaState::exhaustionTicks),
            Codec.INT.fieldOf("ticks_since_cast").forGetter(ManaState::ticksSinceCast)
    ).apply(i, ManaState::new));

    public boolean exhausted() {
        return exhaustionTicks > 0;
    }

    public boolean canCast(int cost) {
        return !exhausted() && mana >= cost;
    }

    /** Списывает ману и добавляет перегрузку. Вызывать только после canCast. */
    public ManaState afterCast(int cost, int overloadGain) {
        float next = Math.min(MAX_OVERLOAD, overload + overloadGain);
        int exhaustion = next >= MAX_OVERLOAD ? EXHAUSTION_TICKS : 0;
        return new ManaState(mana - cost, next, exhaustion, 0);
    }

    public ManaState tick(int maxMana, float regenMultiplier) {
        float nextMana = Math.min(maxMana, mana + REGEN_PER_TICK * regenMultiplier);
        int since = Math.min(DECAY_DELAY_TICKS, ticksSinceCast + 1);
        if (exhausted()) {
            int left = exhaustionTicks - 1;
            return new ManaState(nextMana, left == 0 ? 0 : overload, left, since);
        }
        float nextOverload = since >= DECAY_DELAY_TICKS ? Math.max(0, overload - DECAY_PER_TICK) : overload;
        return new ManaState(nextMana, nextOverload, 0, since);
    }

    public ManaState full(int maxMana) {
        return new ManaState(maxMana, 0, 0, DECAY_DELAY_TICKS);
    }
}
