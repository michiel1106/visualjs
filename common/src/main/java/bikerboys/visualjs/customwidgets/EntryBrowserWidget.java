package bikerboys.visualjs.customwidgets;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

public class EntryBrowserWidget extends AbstractWidget {

    public EntryBrowserWidget(int x, int y) {
        super(x, y, 250, 200, Component.literal(""));
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int i, int j, float f) {
        guiGraphics.fill(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, 0xAA000000);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    @Override
    protected boolean clicked(double d, double e) {
        return super.clicked(d, e);
    }
}
