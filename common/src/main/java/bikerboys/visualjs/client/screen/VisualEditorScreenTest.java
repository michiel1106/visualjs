package bikerboys.visualjs.client.screen;

import bikerboys.visualjs.block.*;
import bikerboys.visualjs.customwidgets.EntryBrowserWidget;
import bikerboys.visualjs.datastructs.Recipe;
import bikerboys.visualjs.mixin.ScreenInvoker;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class VisualEditorScreenTest extends Screen {

    List<AbstractBlock> abstractBlocks;
    public VisualEditorScreenTest(List<AbstractBlock> abstractBlocks) {
        super(Component.literal("editor"));
        this.abstractBlocks = new ArrayList<>(abstractBlocks);
    }

    private ItemStack cursorStack = ItemStack.EMPTY;




    @Override
    protected void init() {
        super.init();

        for (AbstractBlock block : abstractBlocks) {
            this.addRenderableWidget(block);
        }


        Button crafting = Button.builder(Component.literal("Crafting"), (button -> {
            Minecraft.getInstance().setScreen(new CustomCraftingScreen(this, abstractBlocks));
        })).size(80, 20).pos(5, 5).build();

        Recipe recipe = new Recipe(ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY);

        CraftBlock craftBlock = new CraftBlock(this.width / 2, this.height / 2, recipe, false);

      //  this.addRenderableWidget(craftBlock);

        this.addRenderableWidget(crafting);

        EntryBrowserWidget entryBrowserWidget = new EntryBrowserWidget(0, this.height - 200);

        this.addRenderableWidget(entryBrowserWidget);

    }





    public void setBlocks(List<AbstractBlock> blocks) {
        this.abstractBlocks = blocks;
    }



    public void addBlocks(List<AbstractBlock> blocks) {
        List<AbstractBlock> copy = this.abstractBlocks;
        copy.addAll(blocks);
        setBlocks(copy);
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

    public ItemStack getCursorStack() { return cursorStack; }
    public void setCursorStack(ItemStack stack) { this.cursorStack = stack; }

    @Override
    public void removeWidget(GuiEventListener guiEventListener) {
        super.removeWidget(guiEventListener);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float f) {
        if (!cursorStack.isEmpty()) {
            guiGraphics.renderItem(cursorStack, mouseX - 8, mouseY - 8);
        }

        super.render(guiGraphics, mouseX, mouseY, f);
    }


}
