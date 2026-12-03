package io.github.mrlasoma.eoa.common;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

/**
 * Runner used by the data generation pipeline to instantiate the
 * mod recipe provider.
 */
public class EOARecipeRunner extends RecipeProvider.Runner {

    /**
     * Creates a new recipe runner for the mod.
     *
     * @param output     the data pack output
     * @param registries the holder lookup provider
     */
    public EOARecipeRunner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    /** {@inheritDoc} */
    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new EOARecipes(registries, output);
    }

    /** {@inheritDoc} */
    @Override
    public String getName() {
        return "EOA Recipes";
    }
}
