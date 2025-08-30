package bikerboys.visualjs.client.screen;

import bikerboys.visualjs.block.AbstractBlock;
import bikerboys.visualjs.block.CraftBlock;
import bikerboys.visualjs.block.DropdownWidget;
import bikerboys.visualjs.block.ItemWidget;
import bikerboys.visualjs.mixin.ScreenInvoker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class VisualEditorScreenTest extends Screen {
    public VisualEditorScreenTest(Component component) {
        super(component);
    }


    @Override
    protected void init() {
        super.init();

        DropdownWidget crafting = new DropdownWidget(5, 5, 80, 20, Component.literal("Crafting"));

        crafting.addOption(Component.literal("Shaped"), (button -> {
            this.addRenderableWidget(new CraftBlock(this.width/2, this.height/2));
        }));

        this.addRenderableWidget(crafting);



    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {

        if (ItemWidget.currentlyDragging != null) {
            if (amount > 0) {
                ItemWidget.currentlyDragging.addAmount(1);

            } else if (amount < 0) {
                ItemWidget.currentlyDragging.addAmount(-1);
            }

        }

        return super.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    public void removeWidget(GuiEventListener guiEventListener) {
        super.removeWidget(guiEventListener);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);
    }


}
