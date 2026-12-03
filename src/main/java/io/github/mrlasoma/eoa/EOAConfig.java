package io.github.mrlasoma.eoa;

import net.neoforged.fml.ModContainer;

// EOAConfig is the class that contains all the configurations
// or config variables of the EOA (everything of anything) mod.
public class EOAConfig {

    // MOD_ID of the EOA mod.
    // This is the global identifier of the mod, and should be
    // equal to the grandle.proprieties one.
    public static final String MOD_ID = "eoa";

    private EOAConfig() {}

    // Setups the configuration of the mod when the mod is constructed,
    // this should be called inside the builder of the mod class.
    public static void attach(ModContainer container) {}
}
