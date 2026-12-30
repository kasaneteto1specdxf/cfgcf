package com.velocity;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/** Applies local motion adjustments at the end of the client tick. */
public class VelocityHandler {
    private final VelocityModule module;
    public VelocityHandler(VelocityModule module) { this.module = module; }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) module.onClientTick();
    }
}
