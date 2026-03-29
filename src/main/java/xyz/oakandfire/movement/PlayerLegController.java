package xyz.oakandfire.movement;

import net.minecraft.world.phys.Vec3;

public class PlayerLegController {

    private final Leg leftLeg;
    private final Leg rightLeg;

    public PlayerLegController(Vec3 playerPos) {
        this.leftLeg = new Leg(playerPos.add(-0.3, 0, 0));
        this.rightLeg = new Leg(playerPos.add(0.3, 0, 0));
    }

    public Leg getLeftLeg() {
        return leftLeg;
    }

    public Leg getRightLeg() {
        return rightLeg;
    }

    public void tick(Vec3 input) {
        leftLeg.move(input);
        rightLeg.move(input);

        leftLeg.tick();
        rightLeg.tick();
    }
}