package com.arthou.nationalityflags;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record FlagStatePayload(UUID playerId, List<String> countries) implements CustomPacketPayload {
    public static final Type<FlagStatePayload> TYPE = new Type<>(NationalityFlags.id("flag_state"));
    public static final StreamCodec<FriendlyByteBuf, FlagStatePayload> CODEC = StreamCodec.of(
        (buffer, packet) -> {
            buffer.writeUUID(packet.playerId);
            buffer.writeVarInt(packet.countries.size());
            for (String country : packet.countries) {
                buffer.writeUtf(country, FlagNetwork.MAX_COUNTRY_ID_LENGTH);
            }
        },
        buffer -> {
            UUID playerId = buffer.readUUID();
            int size = Math.min(buffer.readVarInt(), FlagCountry.values().length);
            List<String> countries = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                countries.add(buffer.readUtf(FlagNetwork.MAX_COUNTRY_ID_LENGTH));
            }
            return new FlagStatePayload(playerId, countries);
        }
    );

    @Override
    public Type<FlagStatePayload> type() {
        return TYPE;
    }
}
