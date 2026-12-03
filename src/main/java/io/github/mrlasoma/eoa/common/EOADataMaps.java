package io.github.mrlasoma.eoa.common;

import java.util.concurrent.CompletableFuture;

import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

/**
 * Shared data map provider for the mod.
 * <p>
 * Data maps are datapack-driven, registry-attached data tables (e.g. the
 * furnace fuel burn times). This provider delegates the actual contributions
 * to the individual {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateDataMaps(EOADataMaps)}.
 */
public class EOADataMaps extends DataMapProvider {

    /**
     * Creates a new data map provider for the mod.
     *
     * @param output the data pack output
     * @param lookup the holder lookup provider
     */
    public EOADataMaps(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, lookup);
    }

    /** {@inheritDoc} */
    @Override
    protected void gather(HolderLookup.Provider provider) {
        EOAFeatures.generateDataMaps(this);
    }

    /**
     * Registers the given item as a furnace fuel with the given burn time.
     * <p>
     * Public wrapper over the protected
     * {@link #builder(net.minecraft.core.Registry)}
     * method, so that {@link EOAFeature} implementations can contribute fuel
     * entries without touching the provider internals.
     *
     * @param item      the item to register as a fuel
     * @param burnTicks the burn time of the item, in ticks (200 ticks = 10 seconds,
     *                  i.e. one smelting operation)
     */
    public void fuel(Holder<Item> item, int burnTicks) {
        builder(NeoForgeDataMaps.FURNACE_FUELS).add(item, new FurnaceFuel(burnTicks), false);
    }
}
