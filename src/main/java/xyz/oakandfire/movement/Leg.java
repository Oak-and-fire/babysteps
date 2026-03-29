package xyz.oakandfire.movement;

import net.minecraft.world.phys.Vec3;

public class Leg {

    private Vec3 position;
    private boolean raised;

    public Leg(Vec3 startPos) {
        this.position = startPos;
        this.raised = false;
    }

    public Vec3 getPosition() {
        return position;
    }

    public boolean isRaised() {
        return raised;
    }

    public void setRaised(boolean raised) {
        this.raised = raised;
    }

    public void move(Vec3 input) {
        if (!raised) return;

        // slow, awkward movement
        this.position = this.position.add(input.scale(0.1));
    }

    public void tick() {
        // later: gravity / snapping / smoothing
    }
}