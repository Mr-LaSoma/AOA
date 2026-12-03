package io.github.mrlasoma.eoa.common;

import io.github.mrlasoma.eoa.EOAConfig;
import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;

/**
 * Shared model provider for the mod.
 * <p>
 * Delegates the actual model contributions to the individual
 * {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateModels}.
 */
public class EOAModelProvider extends ModelProvider {

    /**
     * Creates a new model provider for the mod.
     *
     * @param output the data pack output
     */
    public EOAModelProvider(PackOutput output) {
        super(output, EOAConfig.MOD_ID);
    }

    /** {@inheritDoc} */
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        EOAFeatures.generateModels(blockModels, itemModels);
    }
}
