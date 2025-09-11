package bikerboys.visualjs.datastructs;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class RecipeEntry {

    public List<ItemStack> inputItems;
    public ItemStack outputitems;
    public boolean shaped;

    public RecipeEntry(List<ItemStack> inputItems, ItemStack outputitems, boolean shaped) {
        this.inputItems = inputItems;
        this.outputitems = outputitems;
        this.shaped = shaped;
    }

}
