package io.github.mrlasoma.eoa;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Holder for all the {@link DeferredRegister}s of the mod.
 */
public class EOARegistries {

    private EOARegistries() {
    }

    // +------------+
    // | Registries |
    // +------------+

    /** Registry for the creative mode tabs of the mod. */
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, EOAConfig.MOD_ID);

    /** Registry for the items of the mod. */
    public static final DeferredRegister.Items ITEMS = DeferredRegister
            .createItems(EOAConfig.MOD_ID);

    /** Registry for the blocks of the mod. */
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister
            .createBlocks(EOAConfig.MOD_ID);

    // +---------+
    // | Methods |
    // +---------+

    /**
     * Attaches all the deferred registers of the mod to the given mod event bus.
     * <p>
     * Called from the mod constructor.
     *
     * @param eventBus the mod event bus the registers are attached to
     */
    public static void attach(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
        ITEMS.register(eventBus);
        BLOCKS.register(eventBus);
    }
}
