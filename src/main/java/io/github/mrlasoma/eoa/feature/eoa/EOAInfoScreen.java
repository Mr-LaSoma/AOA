package io.github.mrlasoma.eoa.feature.eoa;

import java.util.List;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class EOAInfoScreen extends Screen {
    private static final List<String> LINES = List.of(
            "Hey");

    public EOAInfoScreen() {
        super(Component.literal("The EOA"));
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(this.width / 2 - 50, this.height - 40, 100, 20)
                .build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        graphics.centeredText(this.font, this.title, this.width / 2, 20, 0xFFFFFFFF);

        int y = 50;
        for (String line : LINES) {
            graphics.centeredText(this.font, Component.literal(line), this.width / 2, y, 0xFFAAAAAA);
            y += 12;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
