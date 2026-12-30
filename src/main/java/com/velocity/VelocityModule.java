package com.velocity;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class VelocityModule {
    private final VelocitySettings settings;
    private double lastX, lastY, lastZ;
    private boolean initialized;

    public VelocityModule(VelocitySettings settings) { this.settings = settings; }

    public void onClientTick() {
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.thePlayer;
        if (player == null || mc.theWorld == null) {
            initialized = false;
            return;
        }
        if (!initialized) {
            remember(player);
            return;
        }

        if (settings.enabled && !player.isDead) {
            double dx = player.motionX - lastX;
            double dy = player.motionY - lastY;
            double dz = player.motionZ - lastZ;

            // Detect abrupt velocity changes locally; no packets are read, altered, or cancelled.
            // Thresholds filter ordinary acceleration, walking and most jump/fall changes.
            boolean horizontalImpulse = dx * dx + dz * dz > 0.0100D;
            boolean verticalImpulse = Math.abs(dy) > 0.18D;

            if (horizontalImpulse && settings.horizontalEnabled) {
                player.motionX = lastX + settings.apply((float) dx, settings.horizontal);
                player.motionZ = lastZ + settings.apply((float) dz, settings.horizontal);
            }
            // Require a simultaneous horizontal impulse to avoid treating an ordinary jump as knockback.
            if (horizontalImpulse && verticalImpulse && settings.verticalEnabled) {
                player.motionY = lastY + settings.apply((float) dy, settings.vertical);
            }
        }
        remember(player);
    }

    private void remember(EntityPlayer player) {
        lastX = player.motionX;
        lastY = player.motionY;
        lastZ = player.motionZ;
        initialized = true;
    }

    public VelocitySettings getSettings() { return settings; }
}
