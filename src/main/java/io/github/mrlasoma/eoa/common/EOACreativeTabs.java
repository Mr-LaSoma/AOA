package io.github.mrlasoma.eoa.common;

import io.github.mrlasoma.eoa.EOAFeatures;
import io.github.mrlasoma.eoa.feature.eoa.EOAItemFeature;
import io.github.mrlasoma.eoa.EOARegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Holder for the creative mode tabs of the mod.
 * <p>
 * Each tab is registered through {@link EOARegistries#CREATIVE_TABS} and
 * populated from {@link EOAFeatures#creativeItems()}, so that features never
 * need to know about the tabs themselves.
 */
public final class EOACreativeTabs {

    /**
     * Translation key of the title of the main tab.
     * <p>
     * Must match the entry registered in {@link EOALang}.
     */
    public static final String MAIN_TITLE_KEY = "itemGroup.eoa.main";

    /**
     * Main creative mode tab of the mod.
     * <p>
     * Its icon is the first item contributed by the features, with a
     * stick as a safe fallback should no feature expose any item yet.
     */
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = EOARegistries.CREATIVE_TABS
            .register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable(MAIN_TITLE_KEY))
                    .icon(() -> new ItemStack(EOAItemFeature.THE_EOA.get()))
                    .displayItems((params, output) -> EOAFeatures.creativeItems().forEach(output::accept))
                    .build());

    private EOACreativeTabs() {
    }

    /**
     * Forces the class to load, and therefore the {@link #MAIN} tab to be
     * registered.
     * <p>
     * Called from the mod constructor, after the deferred registers have
     * been attached to the mod event bus.
     */
    public static void initialize() {
    }
}
