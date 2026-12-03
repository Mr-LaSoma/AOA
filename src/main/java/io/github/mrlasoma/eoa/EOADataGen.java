package io.github.mrlasoma.eoa;

import io.github.mrlasoma.eoa.common.EOABlockTags;
import io.github.mrlasoma.eoa.common.EOADataMaps;
import io.github.mrlasoma.eoa.common.EOALang;
import io.github.mrlasoma.eoa.common.EOALootTables;
import io.github.mrlasoma.eoa.common.EOAModelProvider;
import io.github.mrlasoma.eoa.common.EOARecipeRunner;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * Central entry point of the mod data generation pipeline.
 * <p>
 * Registers the client and server data providers that delegate the
 * actual work to the individual {@link EOAFeature} implementations.
 */
@EventBusSubscriber(modid = EOAConfig.MOD_ID)
public class EOADataGen {

    /**
     * Registers all the client-side data providers (models and
     * translations).
     *
     * @param event the client gather data event
     */
    @SubscribeEvent
    public static void gatherClient(GatherDataEvent.Client event) {
        event.createProvider(EOAModelProvider::new);
        event.createProvider(EOALang::new);
        event.createProvider(EOADataMaps::new);
        event.createProvider(EOALootTables::new);
    }

    /**
     * Registers all the server-side data providers (recipes and block
     * tags).
     *
     * @param event the server gather data event
     */
    @SubscribeEvent
    public static void gatherServer(GatherDataEvent.Server event) {
        event.createProvider(EOARecipeRunner::new);
        event.createProvider(EOABlockTags::new);
    }
}
