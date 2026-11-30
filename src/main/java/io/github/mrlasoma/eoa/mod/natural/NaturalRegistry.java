package io.github.mrlasoma.eoa.mod.natural;

import io.github.mrlasoma.eoa.EOA;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredHolder;

public class NaturalRegistry {
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = EOA.CREATIVE_MOD_TABS
            .register("eoa_natural_blocks", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.eoa.natural_blocks"))
                    .icon(() -> new ItemStack(Blocks.DIRT))
                    .build());

    public static void init() {
    }
}
