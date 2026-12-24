package dev.elementalodyssey;

import dev.elementalodyssey.command.ManaCommand;
import dev.elementalodyssey.mana.ManaAttachments;
import dev.elementalodyssey.mana.ManaManager;
import dev.elementalodyssey.network.ModNetworking;
import net.fabricmc.api.ModInitializer;

public final class ElementalOdyssey implements ModInitializer {
    @Override
    public void onInitialize() {
        ManaAttachments.initialize();
        ModNetworking.initialize();
        ManaManager.initialize();
        ManaCommand.initialize();
    }
}
