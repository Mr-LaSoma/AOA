package io.github.mrlasoma.eoa.common;

import java.util.function.Consumer;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.level.ItemLike;

/**
 * A self-contained feature of the mod.
 * <p>
 * Implementations register their own blocks and items and know how to
 * contribute to data generation (models, recipes, tags and translations),
 * keeping every related piece of code in a single place.
 */
public interface EOAFeature {

    /**
     * Called during mod initialization to force the JVM to load the static
     * fields of the implementing class (typically the {@code DeferredBlock}
     * and {@code DeferredItem} declarations).
     * <p>
     * Most implementations are expected to leave this method empty.
     */
    void initialize();

    /**
     * Contributes block states and block/item models for this feature.
     * <p>
     * Called from the shared {@link EOAModelProvider} during client data
     * generation.
     *
     * @param blockModels the generator used to produce block states and
     *                    block models
     * @param itemModels  the generator used to produce item models
     */
    default void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    }

    /**
     * Contributes recipes for this feature.
     * <p>
     * Called from the shared {@link EOARecipes} provider during server
     * data generation.
     *
     * @param recipes the recipe provider used to build and save the recipes
     */
    default void registerRecipes(EOARecipes recipes) {
    }

    /**
     * Contributes block tags for this feature.
     * <p>
     * Called from the shared {@link EOABlockTags} provider during server
     * data generation. The default implementation does nothing; override it
     * when the feature adds blocks that must belong to one or more tags.
     *
     * @param tags the tag provider used to add the blocks to the tags
     */
    default void registerBlockTags(EOABlockTags tags) {
    }

    /**
     * Contributes item tags for this feature.
     * <p>
     * Called from the shared {@link EOAItemTags} provider during server
     * data generation. The default implementation does nothing; override it
     * when the feature adds blocks that must belong to one or more tags.
     *
     * @param tags the tag provider used to add the items to the tags
     */
    default void registerItemTags(EOAItemTags tags) {
    }

    /**
     * Contributes data maps for this feature.
     * <p>
     * Called from the shared {@link EOADataMaps} provider during server
     * data generation. The default implementation does nothing; override it
     * when the feature needs to register datapack-driven data, such as
     * furnace fuel burn times, compostables or parrot imitations.
     *
     * @param maps the data map provider used to register the entries
     */
    default void registerDataMaps(EOADataMaps maps) {
    }

    /**
     * Contributes block loot tables for this feature.
     * <p>
     * Called from the shared {@link EOALoot} provider during server data
     * generation. The default implementation does nothing; override it when
     * the feature adds blocks that need a custom loot table (drops, silk
     * touch behaviour, fortune handling, etc.).
     *
     * @param loot the loot provider used to register the loot tables
     */
    default void registerLoot(EOALoot loot) {
    }

    /**
     * Contributes the items this feature wants to expose in the mod's
     * creative tab(s).
     * <p>
     * Called from {@link EOAFeatures#creativeItems()}. The default
     * implementation does nothing; override it when the feature registers
     * items that should be visible in the creative inventory.
     *
     * @param out the consumer that collects the contributed items
     */
    default void registerCreativeItems(Consumer<ItemLike> out) {
    }

    /**
     * Contributes translations for this feature.
     * <p>
     * Called from the shared {@link EOALang} provider during client data
     * generation.
     *
     * @param lang the language provider used to add the translation entries
     */
    default void registerLang(EOALang lang) {
    }

    /**
     * Returns the basic name of this feature.
     * <p>
     * Mainly used for logging and for deriving the registry ids of the
     * feature's content.
     *
     * @return the feature name
     */
    String name();
}
