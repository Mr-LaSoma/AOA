package io.github.mrlasoma.eoa;

import net.neoforged.fml.ModContainer;

/**
 * Holds the global constants and the configuration of the EOA
 * (Everything Of Anything) mod.
 */
public class EOAConfig {

    /**
     * Unique identifier of the mod.
     * <p>
     * Must match the {@code mod_id} declared in {@code gradle.properties}
     * and in {@code neoforge.mods.toml}.
     */
    public static final String MOD_ID = "eoa";

    private EOAConfig() {
    }

    /**
     * Sets up the configuration of the mod.
     * <p>
     * Called from the mod constructor, before any registry or feature is
     * initialized.
     *
     * @param container the mod container the configuration is bound to
     */
    public static void attach(ModContainer container) {
    }
}
