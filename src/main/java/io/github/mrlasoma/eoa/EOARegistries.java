package io.github.mrlasoma.eoa;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

// EOARegistries is the class that holdes all the DeferredRegistries
// of the EOA mod.
public class EOARegistries {

    private EOARegistries() {
    }

    // +------------+
    // | Registries |
    // +------------+

    // Registry for all the creative mod tabs inside the mod.
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, EOAConfig.MOD_ID);

    // Registry for all the items inside the mod.
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, EOAConfig.MOD_ID);

    // Registry for all the blocks inside the mod.
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, EOAConfig.MOD_ID);

    // +---------+
    // | Methods |
    // +---------+

    // Setups all the registries of the mod when the mod is constructed,
    // this should be called inside the builder of the mod class.
    public static void attach(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
        ITEMS.register(eventBus);
        BLOCKS.register(eventBus);
    }
}
