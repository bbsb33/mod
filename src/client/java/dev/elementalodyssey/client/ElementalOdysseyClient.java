package dev.elementalodyssey.client;

import dev.elementalodyssey.network.ManaSyncPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class ElementalOdysseyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ManaSyncPayload.TYPE,
                (payload, context) -> ClientManaData.set(payload));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> ClientManaData.clear());
    }
}
