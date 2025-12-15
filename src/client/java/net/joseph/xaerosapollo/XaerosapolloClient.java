package net.joseph.xaerosapollo;

import build.buf.gen.lunarclient.apollo.common.v1.BlockLocation;
import build.buf.gen.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import build.buf.gen.lunarclient.apollo.waypoint.v1.RemoveWaypointMessage;
import com.google.protobuf.InvalidProtocolBufferException;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.MinecraftClient;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class XaerosapolloClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		PayloadTypeRegistry.playS2C().register(ApolloPayload.ID, ApolloPayload.CODEC);
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ClientPlayNetworking.registerGlobalReceiver(ApolloPayload.ID, (payload, context) -> {
			handleApolloMessage(payload, context);
		});

	}

	private void handleApolloMessage(ApolloPayload payload, ClientPlayNetworking.Context context) {
		byte[] messageData = payload.data();
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
		scheduler.schedule(() -> {
		MinecraftClient client = MinecraftClient.getInstance();

		client.execute(() -> {
			try {
				// First try to parse as a generic Any message to check the type URL
				com.google.protobuf.Any anyMessage = com.google.protobuf.Any.parseFrom(messageData);

				// Check if it's the expected message type
				if (anyMessage.is(DisplayWaypointMessage.class)) {
					DisplayWaypointMessage message = anyMessage.unpack(DisplayWaypointMessage.class);
					handleWaypointMessage(client, message);
				}
				else if (anyMessage.is(RemoveWaypointMessage.class)) {
					RemoveWaypointMessage message = anyMessage.unpack(RemoveWaypointMessage.class);
					Xaerosapollo.LOGGER.info("delete waypoint message received for " + message.getName());
					//MapUtils.deleteWaypoint(message.getName());

				}
				else {
					Xaerosapollo.LOGGER.warn("Received unknown message type: {}", anyMessage.getTypeUrl());
				}
			} catch (InvalidProtocolBufferException e) {
				// If parsing as Any fails, try direct parsing as a fallback
				try {
					DisplayWaypointMessage message = DisplayWaypointMessage.parseFrom(messageData);
					handleWaypointMessage(client, message);
				} catch (InvalidProtocolBufferException ex) {
					// Handle parsing errors
					Xaerosapollo.LOGGER.error("Failed to parse Apollo message", ex);
				}
			}
		});
		}, 500, TimeUnit.MILLISECONDS);
	}

	private static void handleWaypointMessage(MinecraftClient client, DisplayWaypointMessage message) {
		// Implement your waypoint rendering logic here
		// For example, add a waypoint marker to the client's HUD]
		//Xaerosapollo.LOGGER.info("hello");
		BlockLocation location = message.getLocation();
		String name = message.getName();
		MapUtils.createWaypointWrapped(name, String.valueOf(name.charAt(0)), location.getX(), location.getY(), location.getZ(),
				message.getColor().getColor(),false,10,null);

	}
}