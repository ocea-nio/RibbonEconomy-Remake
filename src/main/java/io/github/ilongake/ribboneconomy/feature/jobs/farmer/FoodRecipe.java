package io.github.ilongake.ribboneconomy.feature.jobs.farmer;

import org.bukkit.Material;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FoodRecipe {
    private final Map<List<Material>, String> recipes;
    private final Map<String,String> headList;
    public FoodRecipe(){
        recipes = new HashMap<>();
        headList = new HashMap<>();
        init();
    }

    private void init(){
        //List
        List<Material> humburgerRecipe = List.of(Material.BREAD, Material.COOKED_BEEF, Material.BREAD);
        List<Material> saladRecipe = List.of(Material.BUSH, Material.CARROT, Material.POTATOES);
        List<Material> bagelRecipe = List.of(Material.WHEAT, null , Material.WHEAT);
        List<Material> hotcakeRecipe = List.of(Material.WHEAT,Material.HONEYCOMB,Material.WHEAT);
        List<Material> sandwitchRecipe = List.of(Material.BREAD,Material.PORKCHOP,Material.BREAD);
        List<Material> applepieRecipe = List.of(Material.APPLE,Material.HONEYCOMB,Material.WHEAT);
        List<Material> tinBreadRecipe = List.of(Material.WHEAT,Material.WHEAT,Material.WHEAT);
        List<Material> carrotcakeRecipe = List.of(Material.CARROT,Material.SUGAR,Material.WHEAT);
        List<Material> omeletteRecipe = List.of(Material.EGG,Material.ROSE_BUSH,Material.WHEAT);
        List<Material> enchantedMangoRecipe = List.of(Material.DIAMOND_BLOCK,Material.APPLE,Material.DIAMOND_BLOCK);
        List<Material> trencherRecipe = List.of(Material.MILK_BUCKET,Material.POTATO,Material.COD);
        //put
        recipes.put(humburgerRecipe,"humburger");
        recipes.put(saladRecipe,"salad");
        recipes.put(bagelRecipe,"bagel");
        recipes.put(hotcakeRecipe,"hotcake");
        recipes.put(sandwitchRecipe,"sandwitch");
        recipes.put(applepieRecipe,"applepie");
        recipes.put(tinBreadRecipe,"tinBread");
        recipes.put(carrotcakeRecipe,"carrotcake");
        recipes.put(omeletteRecipe,"omelette");
        recipes.put(enchantedMangoRecipe,"enchantedMango");
        recipes.put(trencherRecipe,"trencher");
        //Head
        headList.put("humburger","http://textures.minecraft.net/texture/bf56126532ea06229c9e34a0c768de817bacb26583e23f3eeceb02478f3d22ab");
        headList.put("salad","http://textures.minecraft.net/texture/6cef25cdba566ab7b632a5d5544fade9e0d1ecb2dd3081ff786f92246dcfa0ce");
        headList.put("bagal","http://textures.minecraft.net/texture/b8828a3799e997e00e42fed55c8049f407a5ff18c5b65a25af307a234cb27e23");
        headList.put("hotcake","http://textures.minecraft.net/texture/906fff67256f4076798608cea4db576e2d31eb20ed461c261a7463eb237c0f76");
        headList.put("sandwitchg","http://textures.minecraft.net/texture/b0750a8b9d632e928ea3f81efc87d3bf93f32cb71567f2805174e00b9f538118");
        headList.put("applepie","http://textures.minecraft.net/texture/5a2e7ed90f6413639844011bbe266189a385d98d5ce8c5f8fae3c378002ccecf");
        headList.put("tinBread","http://textures.minecraft.net/texture/7608244398a48cfd35dcf42a6cc4c86e1478a2926585226457546e7b7e749d5");
        headList.put("carrotcake","http://textures.minecraft.net/texture/9c48d958f005bfeb44a951a5e26e23fdfd02717c47353d756c804942099d7284");
        headList.put("omelette","http://textures.minecraft.net/texture/6eed0accf4be7d97ff76c819144a474ea3fb2a67c7f673990df4fcdee4e476fb");
        headList.put("enchantedMango","http://textures.minecraft.net/texture/7b3b317f9fe632f0d72541b40174c63881a8dcf73e8fc299c2728eb96534347c");
        headList.put("trencher","http://textures.minecraft.net/texture/32a76a54829da9a60fe1cb1aab40332312dd41f4a0a758c0bc71710814577779");
    }

    public Map<List<Material>,String> getRecipes(){
        return recipes;
    }

    public String getHeadURL(String id){
        return headList.get(id);
    }
}
