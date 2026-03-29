package xyz.oakandfire.client.input;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class InputHandler {

    public static boolean leftMouseDown = false;
    public static boolean rightMouseDown = false;

    public static Vec3 getMovementInput(Minecraft mc) {
        double x = 0;
        double z = 0;

        if (mc.options.keyUp.isDown()) z += 1;
        if (mc.options.keyDown.isDown()) z -= 1;
        if (mc.options.keyLeft.isDown()) x += 1;
        if (mc.options.keyRight.isDown()) x -= 1;

        return new Vec3(x, 0, z).normalize();
    }
}