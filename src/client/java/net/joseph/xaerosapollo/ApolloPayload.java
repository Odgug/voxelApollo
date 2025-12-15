package net.joseph.xaerosapollo;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ApolloPayload(byte[] data) implements CustomPayload {

    public static final Identifier PAYLOAD_ID = Identifier.of("lunar", "apollo");

    public static final Id<ApolloPayload> ID = new Id<>(PAYLOAD_ID);
    public static final PacketCodec<RegistryByteBuf, ApolloPayload> CODEC = PacketCodec.of(
            (buf, payload) -> payload.writeBytes(buf.data), // Encoder
            buf -> {
                byte[] data = new byte[buf.readableBytes()];
                buf.readBytes(data);
                return new ApolloPayload(data); // Decoder
            }
    );
    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
