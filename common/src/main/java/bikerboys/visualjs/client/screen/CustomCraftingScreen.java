package bikerboys.visualjs.client.screen;

import bikerboys.visualjs.block.AbstractBlock;
import bikerboys.visualjs.block.CraftBlock;
import bikerboys.visualjs.datastructs.Recipe;
import bikerboys.visualjs.mixin.RecipeBookComponentInvoker;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.searchtree.SearchRegistry;
import net.minecraft.client.searchtree.SearchTree;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CustomCraftingScreen extends CraftingScreen {
    private static final ResourceLocation CREATIVE_TABS_LOCATION = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
    private static final SimpleContainer ITEM_CONTAINER = new SimpleContainer(45);
    private static final int SIDE_PANEL_WIDTH = 195;
    private static final int ITEM_ROWS = 5;
    private static final int ITEM_COLS = 9;
    private boolean draggingItem = false;
    private Screen parent;
    private float scrollOffs;
    private boolean scrolling;
    private EditBox searchBox;
    private NonNullList<ItemStack> displayedItems = NonNullList.create();
    private boolean sidePanelVisible = true;
    private int sidePanelX;
    private int sidePanelY;
    public List<AbstractBlock> blocks;
    private final CraftingContainer craftSlots = new TransientCraftingContainer(this.menu, 1, 1);

    public CustomCraftingScreen(Screen parent, List<AbstractBlock> blocks) {
        super(new CraftingMenu(1, Minecraft.getInstance().player.getInventory()),
                Minecraft.getInstance().player.getInventory(),
                Component.literal("Crafting"));
        this.parent = parent;
        this.blocks = new ArrayList<>(blocks);

    }





    @Override
    protected <T extends GuiEventListener & Renderable & NarratableEntry> T addRenderableWidget(T guiEventListener) {
        if (guiEventListener instanceof ImageButton button) {
            return guiEventListener;
        } else {
            if (guiEventListener instanceof AbstractBlock block) {

                this.blocks.add(block);
            }

            return super.addRenderableWidget(guiEventListener);
        }

    }

    @Override
    protected void init() {
       super.init();


        this.menu.slots.set(0, new Slot(craftSlots, 0, 124, 35));



        // Calculate side panel position (right side of crafting screen)
        this.sidePanelX = this.leftPos + this.imageWidth + 10;
        this.sidePanelY = this.topPos;

        // Initialize search box
        this.searchBox = new EditBox(this.font, sidePanelX + 82, sidePanelY + 6, 80, 9,
                Component.translatable("itemGroup.search"));
        this.searchBox.setMaxLength(50);
        this.searchBox.setBordered(false);
        this.searchBox.setVisible(true);
        this.searchBox.setTextColor(16777215);
        this.addWidget(this.searchBox);

        // Load all items initially
        refreshDisplayedItems("");

        // Add toggle button for side panel
        Button togglePanel = Button.builder(Component.literal("Items"),
                        (btn) -> this.sidePanelVisible = !this.sidePanelVisible)
                .size(50, 20)
                .pos(this.leftPos - 55, this.topPos + 20)
                .build();
        this.addRenderableWidget(togglePanel);


        Button exportShaped = Button.builder(Component.literal("Shaped"), (button -> {
            onPress(button, true);
        }))
                .size(60, 20)
                .pos(this.width/2 + 10, this.height/2 - 105)
                .build();

        Button exportShapeless = Button.builder(Component.literal("Shapeless"), (button -> {
            onPress(button, false);
                }))
                .size(60, 20)
                .pos(this.width/2 - 72, this.height/2 - 105)
                .build();


        this.addRenderableWidget(exportShaped);
        this.addRenderableWidget(exportShapeless);
    }

    private void onPress(Button button, boolean shaped) {

        List<ItemStack> itemStacks = new ArrayList<>();









        for (int i = 0; i < 10; i++) {
            Slot slot = this.menu.getSlot(i);

            itemStacks.add(slot.getItem().copy().copy());
        }

        Recipe recipe = new Recipe(
                itemStacks.get(0),
                itemStacks.get(1),
                itemStacks.get(2),
                itemStacks.get(3),
                itemStacks.get(4),
                itemStacks.get(5),
                itemStacks.get(6),
                itemStacks.get(7),
                itemStacks.get(8),
                itemStacks.get(9)
        );



        CraftBlock craftBlock = new CraftBlock(100, 100, recipe, shaped);
        this.addRenderableWidget(craftBlock);
        craftBlock.setFocused(true);

        craftBlock.active = true;

    }

    private void refreshDisplayedItems(String searchText) {
        this.displayedItems.clear();

        var registry = net.minecraft.core.registries.BuiltInRegistries.ITEM;
        String lowerSearch = searchText.toLowerCase(Locale.ROOT);

        for (var item : registry) {
            ItemStack stack = new ItemStack(item);
            if (lowerSearch.isEmpty() || stack.getHoverName().getString().toLowerCase(Locale.ROOT).contains(lowerSearch)) {
                this.displayedItems.add(stack);
            }
        }

        this.scrollOffs = 0.0F;
        scrollTo(0.0F);
    }
    private void scrollTo(float scroll) {
        this.scrollOffs = Mth.clamp(scroll, 0.0F, 1.0F);
        int startIndex = getRowIndexForScroll(this.scrollOffs);

        for (int row = 0; row < ITEM_ROWS; row++) {
            for (int col = 0; col < ITEM_COLS; col++) {
                int index = col + (row + startIndex) * ITEM_COLS;
                if (index >= 0 && index < displayedItems.size()) {
                    ITEM_CONTAINER.setItem(col + row * ITEM_COLS, displayedItems.get(index));
                } else {
                    ITEM_CONTAINER.setItem(col + row * ITEM_COLS, ItemStack.EMPTY);
                }
            }
        }
    }

    private int getRowIndexForScroll(float scroll) {
        return Math.max((int)(scroll * calculateRowCount() + 0.5), 0);
    }

    private int calculateRowCount() {
        return Mth.positiveCeilDiv(displayedItems.size(), ITEM_COLS) - ITEM_ROWS;
    }

    private boolean canScroll() {
        return displayedItems.size() > ITEM_ROWS * ITEM_COLS;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // First check if clicking on side panel
        if (button == 0 && sidePanelVisible && isMouseOverSidePanel(mouseX, mouseY)) {
            // Check if clicking on scrollbar
            if (insideScrollbar(mouseX, mouseY) && canScroll()) {
                this.scrolling = true;
                return true;
            }

            // Check if clicking on an item slot
            if (isMouseOverItemSlot(mouseX, mouseY)) {
                handleItemSlotClick(mouseX, mouseY);
                return true; // Return true to prevent parent from handling the click
            }

            // Check if clicking on search box

        }

        // If not clicking on side panel, let parent handle it
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            this.scrolling = false;

            // If we were dragging an item from the side panel, don't let parent handle the release
            if (this.draggingItem) {
                this.draggingItem = false;
                return true; // Return true to prevent parent from handling the release
            }
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (sidePanelVisible && canScroll() && isMouseOverSidePanel(mouseX, mouseY)) {
            this.scrollOffs = Mth.clamp(this.scrollOffs - (float)(delta / calculateRowCount()), 0.0F, 1.0F);
            scrollTo(this.scrollOffs);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {

        List<AbstractBlock> temp = blocks;


        for (AbstractBlock block : temp) {
            if (block.dragging) {
                if (block.isMouseOver(mouseX, mouseY)) {
                    block.onDrag(mouseX, mouseY, dragX, dragY);

                    return true;
                }
            }
        }

        if (this.scrolling && sidePanelVisible) {
            int scrollBarTop = sidePanelY + 18;
            int scrollBarBottom = scrollBarTop + 112;
            this.scrollOffs = ((float)mouseY - scrollBarTop - 7.5F) / (scrollBarBottom - scrollBarTop - 15.0F);
            this.scrollOffs = Mth.clamp(this.scrollOffs, 0.0F, 1.0F);
            scrollTo(this.scrollOffs);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }



    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.searchBox.keyPressed(keyCode, scanCode, modifiers)) {
            refreshDisplayedItems(this.searchBox.getValue());
            return true;
        }

        if (keyCode == InputConstants.KEY_ESCAPE && this.searchBox.isFocused()) {
            this.searchBox.setFocused(false);
            return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        if (this.searchBox.charTyped(codePoint, modifiers)) {
            refreshDisplayedItems(this.searchBox.getValue());
            return true;
        }
        return super.charTyped(codePoint, modifiers);
    }

    private boolean isMouseOverSidePanel(double mouseX, double mouseY) {
        return mouseX >= sidePanelX && mouseX <= sidePanelX + SIDE_PANEL_WIDTH &&
                mouseY >= sidePanelY && mouseY <= sidePanelY + this.imageHeight;
    }

    private boolean insideScrollbar(double mouseX, double mouseY) {
        int scrollX = sidePanelX + 175;
        int scrollY = sidePanelY + 18;
        return mouseX >= scrollX && mouseY >= scrollY &&
                mouseX < scrollX + 12 && mouseY < scrollY + 112;
    }

    private boolean isMouseOverItemSlot(double mouseX, double mouseY) {
        return mouseX >= sidePanelX + 9 && mouseX <= sidePanelX + 9 + 162 &&
                mouseY >= sidePanelY + 18 && mouseY <= sidePanelY + 18 + 90;
    }

    private void handleItemSlotClick(double mouseX, double mouseY) {
        int slotX = (int)((mouseX - sidePanelX - 9) / 18);
        int slotY = (int)((mouseY - sidePanelY - 18) / 18);

        if (slotX >= 0 && slotX < ITEM_COLS && slotY >= 0 && slotY < ITEM_ROWS) {
            int slotIndex = slotX + slotY * ITEM_COLS;
            ItemStack stack = ITEM_CONTAINER.getItem(slotIndex);

            if (!stack.isEmpty()) {
                // Pick up the item (set to maximum stack size like creative mode)
                ItemStack carriedStack = stack.copy();
                carriedStack.setCount(carriedStack.getMaxStackSize());
                this.menu.setCarried(carriedStack);

                // Set flag to indicate we're dragging an item from side panel
                this.draggingItem = true;
            }
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        super.render(guiGraphics, mouseX, mouseY, partialTicks);

        if (sidePanelVisible) {
            renderSidePanel(guiGraphics, mouseX, mouseY, partialTicks);
        }

    }



    private void renderSidePanel(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        // Render background
        guiGraphics.blit(
                new ResourceLocation("textures/gui/container/creative_inventory/tab_item_search.png"),
                sidePanelX, sidePanelY, 0, 0, SIDE_PANEL_WIDTH, this.imageHeight
        );

        // Render search box
        this.searchBox.render(guiGraphics, mouseX, mouseY, partialTicks);

        // Render scrollbar
        if (canScroll()) {
            int scrollX = sidePanelX + 175;
            int scrollY = sidePanelY + 18;
            int scrollPos = scrollY + (int)((112 - 15) * scrollOffs);
            guiGraphics.blit(CREATIVE_TABS_LOCATION, scrollX, scrollPos, 232, 0, 12, 15);
        }

        // Render items
        for (int row = 0; row < ITEM_ROWS; row++) {
            for (int col = 0; col < ITEM_COLS; col++) {
                int x = sidePanelX + 9 + col * 18;
                int y = sidePanelY + 18 + row * 18;
                int slotIndex = col + row * ITEM_COLS;
                ItemStack stack = ITEM_CONTAINER.getItem(slotIndex);

                if (!stack.isEmpty()) {
                    guiGraphics.renderItem(stack, x, y);
                    guiGraphics.renderItemDecorations(this.font, stack, x, y);
                }
            }
        }

        // Render tooltip if hovering over item
        if (isMouseOverItemSlot(mouseX, mouseY)) {
            int slotX = (int)((mouseX - sidePanelX - 9) / 18);
            int slotY = (int)((mouseY - sidePanelY - 18) / 18);

            if (slotX >= 0 && slotX < ITEM_COLS && slotY >= 0 && slotY < ITEM_ROWS) {
                int slotIndex = slotX + slotY * ITEM_COLS;
                ItemStack stack = ITEM_CONTAINER.getItem(slotIndex);

                if (!stack.isEmpty()) {
                    guiGraphics.renderTooltip(this.font, stack, mouseX, mouseY);
                }
            }
        }
    }

    @Override
    public void onClose() {
        super.onClose();
        if (parent instanceof VisualEditorScreenTest test) {
            test.addBlocks(blocks);
        }

        Minecraft.getInstance().setScreen(parent);
    }
}