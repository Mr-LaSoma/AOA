package io.github.mrlasoma.eoa.common;

import io.github.mrlasoma.eoa.EOAConfig;
import io.github.mrlasoma.eoa.EOAFeatures;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * Shared language provider for the mod.
 * <p>
 * Delegates the actual translation contributions to the individual
 * {@link EOAFeature} implementations through
 * {@link EOAFeatures#generateLang(EOALang)}.
 */
public class EOALang extends LanguageProvider {

    /**
     * Creates a new English (US) language provider for the mod.
     *
     * @param output the data pack output
     */
    public EOALang(PackOutput output) {
        super(output, EOAConfig.MOD_ID, "en_us");
    }

    /** {@inheritDoc} */
    @Override
    protected void addTranslations() {
        add(EOACreativeTabs.MAIN_TITLE_KEY, "Everything of Anything");
        EOAFeatures.generateLang(this);
    }
}
