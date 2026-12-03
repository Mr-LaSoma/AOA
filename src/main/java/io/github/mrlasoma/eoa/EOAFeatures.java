package io.github.mrlasoma.eoa;

import java.util.ArrayList;
import java.util.List;

import io.github.mrlasoma.eoa.common.EOABlockTags;
import io.github.mrlasoma.eoa.common.EOADataMaps;
import io.github.mrlasoma.eoa.common.EOAFeature;
import io.github.mrlasoma.eoa.common.EOAItemTags;
import io.github.mrlasoma.eoa.common.EOALang;
import io.github.mrlasoma.eoa.common.EOALoot;
import io.github.mrlasoma.eoa.common.EOARecipes;
import io.github.mrlasoma.eoa.feature.eoa.EOAItemFeature;
import io.github.mrlasoma.eoa.feature.wood.AcaciaFeature;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.level.ItemLike;

/**
 * Catalogue of all the {@link EOAFeature} implementations of the mod
 * and dispatcher for their data generation hooks.
 */
public final class EOAFeatures {

    private static final List<EOAFeature> FEATURES = List.of(
            new AcaciaFeature(),
            new EOAItemFeature());

    private EOAFeatures() {
    }

    /**
     * Collects all the items the features want to expose in the mod's
     * creative tab(s).
     * <p>
     * Each feature contributes its own items through
     * {@link EOAFeature#registerCreativeItems(java.util.function.Consumer)}.
     * The returned list is mutable and owned by the caller, so it can be
     * freely iterated or sorted before being fed to the creative tab builder.
     *
     * @return a mutable list of every creative item contributed by the features
     */
    public static List<ItemLike> creativeItems() {
        List<ItemLike> items = new ArrayList<>();
        FEATURES.forEach(f -> f.registerCreativeItems(items::add));
        return items;
    }

    /**
     * Initializes every feature of the mod.
     * <p>
     * Called from the mod constructor after the registries have been
     * attached, so that the static {@code DeferredBlock} / {@code DeferredItem}
     * fields of each feature are forced to load.
     */
    public static void initialize() {
        FEATURES.forEach(EOAFeature::initialize);
    }

    /**
     * Forwards a model generation request to every feature.
     *
     * @param blocks the block model generator
     * @param items  the item model generator
     */
    public static void generateModels(BlockModelGenerators blocks, ItemModelGenerators items) {
        FEATURES.forEach(f -> f.registerModels(blocks, items));
    }

    /**
     * Forwards a block tag generation request to every feature.
     *
     * @param tags the block tags provider
     */
    public static void generateBlockTags(EOABlockTags tags) {
        FEATURES.forEach(f -> f.registerBlockTags(tags));
    }

    /**
     * Forwards a item tag generation request to every feature.
     *
     * @param tags the block tags provider
     */
    public static void generateItemTags(EOAItemTags tags) {
        FEATURES.forEach(f -> f.registerItemTags(tags));
    }

    /**
     * Forwards a data maps generation request to every feature.
     *
     * @param maps the data maps provider
     */
    public static void generateDataMaps(EOADataMaps maps) {
        FEATURES.forEach(f -> f.registerDataMaps(maps));
    }

    /**
     * Forwards a recipe generation request to every feature.
     *
     * @param recipes the recipe provider
     */
    public static void generateRecipes(EOARecipes recipes) {
        FEATURES.forEach(f -> f.registerRecipes(recipes));
    }

    /**
     * Forwards a translation generation request to every feature.
     *
     * @param lang the language provider
     */
    public static void generateLang(EOALang lang) {
        FEATURES.forEach(f -> f.registerLang(lang));
    }

    /**
     * Forwards a loot generation request to every feature.
     *
     * @param loot the loot provider
     */
    public static void generateLoot(EOALoot loot) {
        FEATURES.forEach(f -> f.registerLoot(loot));
    }
}
