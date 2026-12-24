package dev.elementalodyssey.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

/** Ключи реестра. Константы добавляются вместе с модулем, который регистрирует объект. */
public final class ModBlockIds {
    private ModBlockIds() {
    }

    public static ResourceKey<Block> create(String name) {
        return ResourceKey.create(Registries.BLOCK, ModIds.id(name));
    }
}
