package io.github.mrlasoma.eoa.common;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

/**
 * Shared loot table provider for the mod.
 * <p>
 * Wires the mod block loot provider ({@link EOALoot}) into the vanilla
 * {@link LootTableProvider} pipeline, so that its output is written to the
 * {@code loot_table} directory of the generated data pack.
 */
public class EOALootTables extends LootTableProvider {

    /**
     * Creates a new loot table provider for the mod.
     * <p>
     * Only the block loot context is registered: the mod currently ships
     * no entity, chest or fishing loot tables. Add further
     * {@link SubProviderEntry} entries here if that changes.
     *
     * @param output     the data pack output
     * @param registries the holder lookup provider
     */
    public EOALootTables(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(),
                List.of(new SubProviderEntry(EOALoot::new, LootContextParamSets.BLOCK)),
                registries);
    }
}
