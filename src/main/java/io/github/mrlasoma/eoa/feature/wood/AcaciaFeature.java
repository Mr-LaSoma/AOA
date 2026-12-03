package io.github.mrlasoma.eoa.feature.wood;

import io.github.mrlasoma.eoa.EOARegistries;
import io.github.mrlasoma.eoa.common.EOABlockTags;
import io.github.mrlasoma.eoa.common.EOADataMaps;
import io.github.mrlasoma.eoa.common.EOAFeature;
import io.github.mrlasoma.eoa.common.EOAItemTags;
import io.github.mrlasoma.eoa.common.EOALang;
import io.github.mrlasoma.eoa.common.EOALoot;
import io.github.mrlasoma.eoa.common.EOARecipes;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

import java.util.function.Consumer;

/**
 * Feature that adds decorative variants of the acacia wood family,
 * starting with the wall.
 */
public final class AcaciaFeature implements EOAFeature {

    private static final String BASE_NAME = "acacia";

    private static String named(String suffix) {
        return BASE_NAME + "_" + suffix;
    }

    public static final DeferredBlock<WallBlock> ACACIA_WALL = EOARegistries.BLOCKS
            .registerBlock(
                    named("wall"),
                    WallBlock::new,
                    () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS));

    public static final DeferredItem<BlockItem> ACACIA_WALL_ITEM = EOARegistries.ITEMS
            .registerSimpleBlockItem(ACACIA_WALL);

    // +--------------------------+
    // | Interface implementation |
    // +--------------------------+

    /** {@inheritDoc} */
    @Override
    public void initialize() {
    }

    /** {@inheritDoc} */
    @Override
    public String name() {
        return BASE_NAME;
    }

    /** {@inheritDoc} */
    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // +------+
        // | Wall |
        // +------+
        WallBlock wall = ACACIA_WALL.get();

        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.ACACIA_PLANKS));

        Identifier post = ModelTemplates.WALL_POST.create(wall, mapping, blockModels.modelOutput);
        Identifier low = ModelTemplates.WALL_LOW_SIDE.create(wall, mapping, blockModels.modelOutput);
        Identifier tall = ModelTemplates.WALL_TALL_SIDE.create(wall, mapping, blockModels.modelOutput);

        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createWall(wall, plainVariant(post), plainVariant(low), plainVariant(tall)));

        Identifier inventory = ModelTemplates.WALL_INVENTORY.create(wall, mapping, blockModels.modelOutput);
        blockModels.registerSimpleItemModel(wall, inventory);
    }

    /** {@inheritDoc} */
    @Override
    public void registerRecipes(EOARecipes recipes) {
        recipes.shapedRecipe(RecipeCategory.BUILDING_BLOCKS, ACACIA_WALL_ITEM.get(), 6)
                .pattern(" # ")
                .pattern("###")
                .pattern("###")
                .define('#', Blocks.ACACIA_PLANKS)
                .unlockedBy("has_acacia_planks", recipes.hasItem(Blocks.ACACIA_PLANKS))
                .save(recipes.out());
    }

    /** {@inheritDoc} */
    @Override
    public void registerBlockTags(EOABlockTags tags) {
        tags.add(BlockTags.WALLS, ACACIA_WALL.get());
        tags.add(BlockTags.MINEABLE_WITH_AXE, ACACIA_WALL.get());
    }

    /** {@inheritDoc} */
    @Override
    public void registerItemTags(EOAItemTags tags) {
        tags.add(ItemTags.WALLS, ACACIA_WALL_ITEM.get());
    }

    /** {@inheritDoc} */
    @Override
    public void registerLoot(EOALoot loot) {
        loot.dropSelf(ACACIA_WALL.get());
    }

    /** {@inheritDoc} */
    @Override
    public void registerCreativeItems(Consumer<ItemLike> out) {
        out.accept(ACACIA_WALL_ITEM.get());
    }

    /** {@inheritDoc} */
    @Override
    public void registerDataMaps(EOADataMaps maps) {
        maps.fuel(ACACIA_WALL_ITEM, 300);
    }

    /** {@inheritDoc} */
    @Override
    public void registerLang(EOALang lang) {
        lang.addBlock(ACACIA_WALL, "Acacia Wall");
    }
}
