package io.github.mrlasoma.eoa.feature.eoa;

import java.util.function.Consumer;

import io.github.mrlasoma.eoa.EOARegistries;
import io.github.mrlasoma.eoa.common.EOAFeature;
import io.github.mrlasoma.eoa.common.EOALang;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredItem;

public final class EOAItemFeature implements EOAFeature {

    public static final DeferredItem<EOAItem> THE_EOA = EOARegistries.ITEMS
            .registerItem("the_eoa", EOAItem::new, () -> new Item.Properties().stacksTo(1));

    @Override
    public void initialize() {
    }

    @Override
    public String name() {
        return "the_eoa";
    }

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(THE_EOA.get(), ModelTemplates.FLAT_ITEM);
    }

    @Override
    public void registerLang(EOALang lang) {
        lang.addItem(THE_EOA, "The EOA");
    }

    @Override
    public void registerCreativeItems(Consumer<ItemLike> out) {
        out.accept(THE_EOA.get());
    }
}
