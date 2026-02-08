package com.ncpbails.alexsdelight.data.recipe;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.ncpbails.alexsdelight.registry.ADItems;
import com.ncpbails.alexsdelight.tag.ADTags;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;

public class CookingRecipes {
    public static void register(RecipeOutput output) {
        CookingPotRecipeBuilder.cookingPotRecipe(ADItems.ACACIA_BLOSSOM_SOUP.get(), 1, 200, 0.33F, Items.BOWL)
                .addIngredient(CommonTags.CROPS_ONION)
                .addIngredient(CommonTags.FOODS_PASTA)
                .addIngredient(AMItemRegistry.ACACIA_BLOSSOM.get())
                .unlockedBy("has_acacia_blossom", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.ACACIA_BLOSSOM.get()))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(ADItems.KANGAROO_PASTA.get(), 1, 200, 0.35F, Items.BOWL)
                .addIngredient(ADTags.COOKED_KANGAROO)
                .addIngredient(ModItems.TOMATO_SAUCE.get())
                .addIngredient(CommonTags.FOODS_PASTA)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ADItems.COOKED_KANGAROO_SHANK.get(), AMItemRegistry.COOKED_KANGAROO_MEAT.get()))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(ADItems.KANGAROO_STEW.get(), 1, 200, 0.33F, Items.BOWL)
                .addIngredient(ADTags.COOKED_KANGAROO)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(Tags.Items.CROPS_BEETROOT)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ADItems.COOKED_KANGAROO_SHANK.get(), AMItemRegistry.COOKED_KANGAROO_MEAT.get()))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);

        CookingPotRecipeBuilder.cookingPotRecipe(ADItems.LOBSTER_PASTA.get(), 1, 200, 0.35F, Items.BOWL)
                .addIngredient(AMItemRegistry.LOBSTER_TAIL.get())
                .addIngredient(CommonTags.FOODS_PASTA)
                .addIngredient(ModItems.TOMATO_SAUCE.get())
                .unlockedBy("has_tail", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.LOBSTER_TAIL.get()))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output);
    }

}
