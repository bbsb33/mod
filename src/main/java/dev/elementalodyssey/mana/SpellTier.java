package dev.elementalodyssey.mana;

/** Тиры заклинаний из PART 2: диапазон маны, диапазон перезарядки (в тиках), прирост перегрузки. */
public enum SpellTier {
    BASIC(10, 15, 30, 60, 10),
    MOBILITY(25, 35, 120, 200, 20),
    SUB_ELEMENT(45, 65, 240, 400, 30),
    ULTIMATE(90, 120, 800, 1200, 50);

    private final int minMana;
    private final int maxMana;
    private final int minCooldownTicks;
    private final int maxCooldownTicks;
    private final int overload;

    SpellTier(int minMana, int maxMana, int minCooldownTicks, int maxCooldownTicks, int overload) {
        this.minMana = minMana;
        this.maxMana = maxMana;
        this.minCooldownTicks = minCooldownTicks;
        this.maxCooldownTicks = maxCooldownTicks;
        this.overload = overload;
    }

    public int minMana() { return minMana; }
    public int maxMana() { return maxMana; }
    public int minCooldownTicks() { return minCooldownTicks; }
    public int maxCooldownTicks() { return maxCooldownTicks; }
    public int overload() { return overload; }
}
