package xyz.oakandfire.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import xyz.oakandfire.client.input.InputHandler;
import xyz.oakandfire.movement.PlayerLegController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientEvents {

    private static final Map<UUID, PlayerLegController> CONTROLLERS = new HashMap<>();

    /**
     * Get or create a leg controller for the given player.
     */
    public static PlayerLegController getController(Player player) {
        return CONTROLLERS.computeIfAbsent(
                player.getUUID(),
                uuid -> new PlayerLegController(player.position())
        );
    }

    /**
     * Updates leg controllers each client tick.
     */
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        PlayerLegController controller = getController(mc.player);

        // Get movement input
        Vec3 input = InputHandler.getMovementInput(mc);

        // Raise legs based on mouse input
        controller.getLeftLeg().setRaised(InputHandler.leftMouseDown);
        controller.getRightLeg().setRaised(InputHandler.rightMouseDown);

        // Update leg movement
        controller.tick(input);
    }

}