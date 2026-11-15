package io.github.ilongake.ribboneconomy.feature.jobs.farmer;

import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FarmerCooking {
    private final int[] INGREDIENTS_SLOT = {10,13,16};
    private final Map<List<Material>,String> recipes;


    public FarmerCooking(FoodRecipe recipeClass) {
        this.recipes = recipeClass.getRecipes();
    }

    public void cooking(Inventory inv){
        List<ItemStack> ingredients = new ArrayList<>();
        for (int slot: INGREDIENTS_SLOT){

            ingredients.add(inv.getItem(slot));
        }
        String identity = matcher(ingredients);
        if (identity == null){
            return;
        }

    }
    public ItemStack craftingSpecialFoods(){

    }

    private String matcher(List<ItemStack> ing){
        List<Material> materials = new ArrayList<>();
        for (ItemStack material: ing){
            materials.add(material.getType());
        }
        if (recipes.containsKey(materials)){
            return recipes.get(materials);
        }
        return null;
    }
}
