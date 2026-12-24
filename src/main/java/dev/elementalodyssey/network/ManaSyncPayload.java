package dev.elementalodyssey.network;

import dev.elementalodyssey.registry.ModIds;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ManaSyncPayload(float mana, int maxMana, float overload, int exhaustionTicks)
        implements CustomPacketPayload {
    public static final Type<ManaSyncPayload> TYPE = new Type<>(ModIds.id("mana_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ManaSyncPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, ManaSyncPayload::mana,
            ByteBufCodecs.VAR_INT, ManaSyncPayload::maxMana,
            ByteBufCodecs.FLOAT, ManaSyncPayload::overload,
            ByteBufCodecs.VAR_INT, ManaSyncPayload::exhaustionTicks,
            ManaSyncPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
