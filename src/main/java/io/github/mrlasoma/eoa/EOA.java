package io.github.mrlasoma.eoa;

import io.github.mrlasoma.eoa.common.EOACreativeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * Main entry point of the EOA (Everything Of Anything) mod.
 * <p>
 * Instantiated by the NeoForge injector when the mod is loaded.
 */
@Mod(EOAConfig.MOD_ID)
public class EOA {

    /**
     * Constructor invoked by NeoForge while the mod is being constructed.
     * <p>
     * It wires up the configuration, the deferred registries and the
     * feature catalogue of the mod.
     *
     * @param eventBus  the mod event bus, used to register deferred
     *                  registries and event listeners
     * @param container the mod container the configuration is attached to
     */
    public EOA(IEventBus eventBus, ModContainer container) {
        EOAConfig.attach(container);
        EOARegistries.attach(eventBus);
        EOAFeatures.initialize();
        EOACreativeTabs.initialize();
    }
}
