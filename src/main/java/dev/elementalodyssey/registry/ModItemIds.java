package dev.elementalodyssey.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/** Ключи реестра. Константы добавляются вместе с модулем, который регистрирует объект. */
public final class ModItemIds {
    private ModItemIds() {
    }

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, ModIds.id(name));
    }
}
