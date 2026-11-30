package io.github.mrlasoma.eoa;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import io.github.mrlasoma.eoa.mod.natural.NaturalRegistry;
import io.github.mrlasoma.eoa.mod.natural.dirt.DirtRegistry;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EOA.MODID)
public class EOA {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "eoa";
    // Logger for the mod
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, MODID);

    public EOA(IEventBus modEventBus, ModContainer modContainer) {
        CREATIVE_MOD_TABS.register(modEventBus);
        NaturalRegistry.init();
        DirtRegistry.register(modEventBus);
    }
}
