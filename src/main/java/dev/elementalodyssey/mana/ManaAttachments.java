package dev.elementalodyssey.mana;

import dev.elementalodyssey.registry.ModIds;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

public final class ManaAttachments {
    public static final AttachmentType<ManaState> MANA = AttachmentRegistry.create(
            ModIds.id("mana"),
            builder -> builder
                    .initializer(() -> ManaState.DEFAULT)
                    .persistent(ManaState.CODEC)
                    .copyOnDeath());

    private ManaAttachments() {
    }

    public static void initialize() {
        // Загрузка класса регистрирует вложение
    }
}
