package xyz.oakandfire.mixins;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.oakandfire.client.ClientEvents;
import xyz.oakandfire.movement.PlayerLegController;

@Mixin(Camera.class)
public class CameraMixin {

    // Modify the 'x' parameter at the HEAD of move()
    @ModifyVariable(method = "move", at = @At("HEAD"), index = 0)
    private double modifyCameraX(double x) {
        return getCameraOffset().x;
    }

    // Modify the 'y' parameter
    @ModifyVariable(method = "move", at = @At("HEAD"), index = 1)
    private double modifyCameraY(double y) {
        return getCameraOffset().y;
    }

    // Modify the 'z' parameter
    @ModifyVariable(method = "move", at = @At("HEAD"), index = 2)
    private double modifyCameraZ(double z) {
        return getCameraOffset().z;
    }

    // Compute our camera offset
    private Vec3 getCameraOffset() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return Vec3.ZERO;

        PlayerLegController controller = ClientEvents.getController(mc.player);

        Vec3 left = controller.getLeftLeg().getPosition();
        Vec3 right = controller.getRightLeg().getPosition();
        Vec3 center = left.add(right).scale(0.5);

        double bob = Math.sin((double) mc.level.getGameTime() * 0.2) * 0.05;

        return center.add(0, 1.6 + bob, 0);
    }
}