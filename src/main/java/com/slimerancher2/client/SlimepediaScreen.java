package com.slimerancher2.client;

import com.slimerancher2.entity.SlimeSpecies;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SlimepediaScreen extends Screen {
    public SlimepediaScreen() {
        super(Component.translatable("screen.slimerancher2.slimepedia.title"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 16, 0xFF7BAC);

        int y = 38;
        int col = 0;
        for (SlimeSpecies s : SlimeSpecies.values()) {
            int x = (col == 0) ? 24 : this.width / 2 + 12;
            String line = s.getDisplayName() + " | " + s.getDiet().name() + " | Fav: " + s.getFavoriteFood() + " (" + s.getBasePlortValue() + " NB)";
            graphics.drawString(this.font, line, x, y, 0xFFFFFF);
            if (col == 1) y += 13;
            col = 1 - col;
        }
    }
}
