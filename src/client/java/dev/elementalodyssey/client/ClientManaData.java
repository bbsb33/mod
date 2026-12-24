package dev.elementalodyssey.client;

import dev.elementalodyssey.network.ManaSyncPayload;

/** Последнее состояние от сервера. Отсюда будет читать HUD. */
public final class ClientManaData {
    private static final ManaSyncPayload EMPTY = new ManaSyncPayload(0, 0, 0, 0);
    private static ManaSyncPayload current = EMPTY;

    private ClientManaData() {
    }

    public static ManaSyncPayload get() {
        return current;
    }

    static void set(ManaSyncPayload payload) {
        current = payload;
    }

    static void clear() {
        current = EMPTY;
    }
}
