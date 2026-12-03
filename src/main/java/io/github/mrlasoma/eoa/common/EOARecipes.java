package io.github.mrlasoma.eoa.common;

import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.world.level.ItemLike;

/**
 * Shared recipe provider for the mod.
 * <p>
 * Delegates the actual recipe contributions to the individual
 * {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateRecipes(EOARecipes)}.
 * <p>
 * Exposes a few thin public wrappers over the protected members of
 * {@link RecipeProvider}, so that features never need to access them
 * directly.
 */
public class EOARecipes extends RecipeProvider {

    /**
     * Creates a new recipe provider for the mod.
     *
     * @param registries the holder lookup provider
     * @param output     the recipe output
     */
    public EOARecipes(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    /** {@inheritDoc} */
    @Override
    protected void buildRecipes() {
        EOAFeatures.generateRecipes(this);
    }

    /**
     * Starts a new shaped recipe builder.
     * <p>
     * Public wrapper over the protected
     * {@link #shaped(RecipeCategory, ItemLike, int)} method.
     *
     * @param cat    the recipe category
     * @param result the item produced by the recipe
     * @param count  the amount of the result produced by the recipe
     * @return a shaped recipe builder
     */
    public ShapedRecipeBuilder shapedRecipe(RecipeCategory cat, ItemLike result, int count) {
        return shaped(cat, result, count);
    }

    /**
     * Builds the "unlocked by" criterion for the given item.
     * <p>
     * Public wrapper over the protected {@link #has(ItemLike)} method.
     *
     * @param item the item the recipe is unlocked by
     * @return the corresponding criterion
     */
    public Criterion<?> hasItem(ItemLike item) {
        return has(item);
    }

    /**
     * Returns the recipe output this provider writes to.
     *
     * @return the recipe output
     */
    public RecipeOutput out() {
        return this.output;
    }
}
