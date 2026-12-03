package io.github.mrlasoma.eoa;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@EventBusSubscriber(modid = EOAConfig.MOD_ID)
public class EOACommonEvents {
    private EOACommonEvents() {
    }

    @SubscribeEvent
    public static void _onServerStarting(ServerStartingEvent event) {
    }
}
