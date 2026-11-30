package io.github.mrlasoma.eoa.mod.natural.dirt;

import io.github.mrlasoma.eoa.EOA;
import io.github.mrlasoma.eoa.mod.natural.NaturalRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DirtRegistry {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(EOA.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(EOA.MODID);

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
    }

    @EventBusSubscriber(modid = EOA.MODID)
    public static class TabEvent {
        @SubscribeEvent
        public static void addToTab(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == NaturalRegistry.CREATIVE_TAB.getKey()) {
                event.accept(DIRT_STAIRS.get());
                event.accept(DIRT_SLAB.get());
            }
        }
    }

    // +--------+
    // | Stairs |
    // +--------+
    public static final DeferredBlock<StairBlock> DIRT_STAIRS = BLOCKS.registerBlock(
            "dirt_stairs",
            props -> new StairBlock(Blocks.DIRT.defaultBlockState(), props),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));

    public static final DeferredItem<BlockItem> DIRT_STAIRS_ITEM = ITEMS.registerSimpleBlockItem(DIRT_STAIRS);

    // +------+
    // | Slab |
    // +------+
    public static final DeferredBlock<SlabBlock> DIRT_SLAB = BLOCKS.registerBlock(
            "dirt_slab",
            props -> new SlabBlock(props),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));

    public static final DeferredItem<BlockItem> DIRT_SLAB_ITEM = ITEMS.registerSimpleBlockItem(DIRT_SLAB);
}
