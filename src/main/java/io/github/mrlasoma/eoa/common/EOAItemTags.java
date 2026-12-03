package io.github.mrlasoma.eoa.common;

import java.util.concurrent.CompletableFuture;

import io.github.mrlasoma.eoa.EOAConfig;
import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

/**
 * Shared item tags provider for the mod.
 * <p>
 * Delegates the actual tag contributions to the individual
 * {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateItemTags(EOAItemTags)}.
 */
public class EOAItemTags extends ItemTagsProvider {

    /**
     * Creates a new item tags provider for the mod.
     *
     * @param output the data pack output
     * @param lookup the holder lookup provider
     */
    public EOAItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, lookup, EOAConfig.MOD_ID);
    }

    /** {@inheritDoc} */
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        EOAFeatures.generateItemTags(this);
    }

    /**
     * Adds the given items to the given item tag.
     * <p>
     * Public wrapper over the protected {@link #tag(TagKey)} method, so
     * that {@link EOAFeature} implementations can contribute tags without
     * touching the provider internals.
     *
     * @param tag   the tag to add the item to
     * @param items the items to add to the tag
     */
    public void add(TagKey<Item> tag, Item... items) {
        for (Item item : items) {
            tag(tag).add(item);
        }
    }
}
