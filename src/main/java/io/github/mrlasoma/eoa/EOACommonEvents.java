package io.github.mrlasoma.eoa;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

/**
 * Common (client + server) event handlers of the mod.
 */
@EventBusSubscriber(modid = EOAConfig.MOD_ID)
public class EOACommonEvents {

    private EOACommonEvents() {
    }

    /**
     * Called when a Minecraft server is about to start.
     * <p>
     * Intended for common setup logic that needs a fully constructed
     * server instance (e.g. registering server-wide managers).
     *
     * @param event the server starting event
     */
    @SubscribeEvent
    public static void _onServerStarting(ServerStartingEvent event) {
    }
}
