package dev.elementalodyssey.registry;

import net.minecraft.resources.Identifier;

public final class ModIds {
    public static final String MOD_ID = "elemental_odyssey";

    private ModIds() {
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
