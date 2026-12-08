package com.arthou.nationalityflags;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record SelectFlagPayload(String countryId) implements CustomPacketPayload {
    public static final Type<SelectFlagPayload> TYPE = new Type<>(NationalityFlags.id("toggle_flag"));
    public static final StreamCodec<FriendlyByteBuf, SelectFlagPayload> CODEC = StreamCodec.of(
        (buffer, packet) -> buffer.writeUtf(packet.countryId, FlagNetwork.MAX_COUNTRY_ID_LENGTH),
        buffer -> new SelectFlagPayload(buffer.readUtf(FlagNetwork.MAX_COUNTRY_ID_LENGTH))
    );

    @Override
    public Type<SelectFlagPayload> type() {
        return TYPE;
    }
}
