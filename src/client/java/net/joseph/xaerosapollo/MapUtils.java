package net.joseph.xaerosapollo;

import com.mamiyaotaru.voxelmap.VoxelConstants;
import com.mamiyaotaru.voxelmap.util.DimensionContainer;
import com.mamiyaotaru.voxelmap.util.Waypoint;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MapUtils {
    public static void createWaypointWrapped(String name, String symbol,
                                              int x, int y, int z, int color,
                                              boolean respectRotation, int yaw, String dimension) {;
        //Xaerosapollo.LOGGER.info("delete waypoint function started for " + name);// This is your encoded RGB color
        deleteWaypoint(name);
        float red   = ((color >> 16) & 0xFF) / 255.0f;
        float green = ((color >> 8)  & 0xFF) / 255.0f;
        float blue  = (color         & 0xFF) / 255.0f;
        TreeSet<DimensionContainer> dimensions = new TreeSet<>();
        dimensions.add(VoxelConstants.getVoxelMapInstance().getDimensionManager().getDimensionContainerByWorld(VoxelConstants.getPlayer().getWorld()));
        Waypoint waypoint = new Waypoint(name, x, z, y, true, red, green, blue, "",
                VoxelConstants.getVoxelMapInstance().getWaypointManager().getCurrentSubworldDescriptor(false),
                dimensions);
        VoxelConstants.getVoxelMapInstance().getWaypointManager().addWaypoint(waypoint);
        Xaerosapollo.LOGGER.info("added waypoint " + name);

    }
    public static void deleteWaypoint(String name) {

        List<Waypoint> waypoints = new ArrayList<>(VoxelConstants.getVoxelMapInstance()
                .getWaypointManager()
                .getWaypoints()); // create a copy to iterate over

        for (Waypoint waypoint : waypoints) {
            if (waypoint.name.equals(name)) {
                Xaerosapollo.LOGGER.info("waypoint deleted " + name);
                VoxelConstants.getVoxelMapInstance().getWaypointManager().deleteWaypoint(waypoint);
            }
        }

    }
    //WaypointSession minimapSession = BuiltInHudModules.MINIMAP.getCurrentSession().getWaypointSession();

}
