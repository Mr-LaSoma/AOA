package io.github.mrlasoma.eoa;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

// EOA is the main class of the mod, and it's constructed
// by the neofroge injector.
@Mod(EOAConfig.MOD_ID)
public class EOA {

    // Constructor called on starting the mod.
    public EOA(IEventBus eventBus, ModContainer container) {
        EOAConfig.attach(container);
        EOARegistries.attach(eventBus);
    }
}
