package bikerboys.visualjs.datastructs;

import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Recipe {
    public ItemStack result;
    public ItemStack input0;
    public ItemStack input1;
    public ItemStack input2;
    public ItemStack input3;
    public ItemStack input4;
    public ItemStack input5;
    public ItemStack input6;
    public ItemStack input7;
    public ItemStack input8;


    public Recipe(ItemStack result,
                  ItemStack input0,
                  ItemStack input1,
                  ItemStack input2,
                  ItemStack input3,
                  ItemStack input4,
                  ItemStack input5,
                  ItemStack input6,
                  ItemStack input7,
                  ItemStack input8) {
        this.result = result;

        this.input0 = input0;
        this.input1 = input1;
        this.input2 = input2;
        this.input3 = input3;
        this.input4 = input4;
        this.input5 = input5;
        this.input6 = input6;
        this.input7 = input7;
        this.input8 = input8;
    }


    public ArrayList<ItemStack> getInputItems() {
        ArrayList<ItemStack> list = new ArrayList<>();

        list.add(input0);
        list.add(input1);
        list.add(input2);
        list.add(input3);
        list.add(input4);
        list.add(input5);
        list.add(input6);
        list.add(input7);
        list.add(input8);

        return list;
    }

    public ItemStack getResult() {
        return result;
    }
}
