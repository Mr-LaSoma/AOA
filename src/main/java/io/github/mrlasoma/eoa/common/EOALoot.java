package io.github.mrlasoma.eoa.common;

import java.util.Set;

import io.github.mrlasoma.eoa.EOARegistries;
import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

/**
 * Shared block loot table provider for the mod.
 * <p>
 * Delegates the actual loot contributions to the individual
 * {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateLoot(EOALoot)}.
 */
public class EOALoot extends BlockLootSubProvider {

    /**
     * Creates a new block loot table provider for the mod.
     *
     * @param registries the holder lookup provider
     */
    public EOALoot(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    /** {@inheritDoc} */
    @Override
    protected void generate() {
        EOAFeatures.generateLoot(this);
    }

    /**
     * Registers the "drops itself" loot table for the given block.
     * <p>
     * Public wrapper over the protected {@link #dropSelf(Block)} method,
     * so that {@link EOAFeature} implementations can declare self-dropping
     * blocks without touching the provider internals.
     *
     * @param block the block that should drop itself when broken
     */
    @Override
    public void dropSelf(Block block) {
        super.dropSelf(block);
    }

    /**
     * Returns every block registered by the mod.
     * <p>
     * Used by the data generator to report blocks that were registered
     * without a corresponding loot table, so that missing entries are
     * caught at datagen time instead of silently producing empty drops
     * in game.
     *
     * @return the iterable of all the mod-registered blocks
     */
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return EOARegistries.BLOCKS.getEntries().stream().<Block>map(h -> h.get()).toList();
    }
}
