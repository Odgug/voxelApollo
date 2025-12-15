package net.joseph.xaerosapollo.mixin.client;

import com.mamiyaotaru.voxelmap.WaypointManager;
import com.mamiyaotaru.voxelmap.util.Waypoint;
import net.joseph.xaerosapollo.Xaerosapollo;
import net.joseph.xaerosapollo.XaerosapolloClient;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@Mixin(WaypointManager.class)
public class ExampleClientMixin {
	@Inject(at = @At("HEAD"), method = "addWaypoint",remap = false)
	private void init(Waypoint newWaypoint, CallbackInfo ci) {
		// This code is injected into the start of MinecraftServer.loadWorld()V
		//Xaerosapollo.LOGGER.info(newWaypoint.toString());
	}
}