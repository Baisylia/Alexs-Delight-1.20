package com.ncpbails.alexsdelight.data.recipe;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.ncpbails.alexsdelight.AlexsDelight;
import com.ncpbails.alexsdelight.registry.ADItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

public class SmeltingRecipes {
    public static void register(RecipeOutput output) {
        tripleRecipe(ADItems.RAW_BISON.get(), ADItems.COOKED_BISON.get(), 1, 200, output);
        tripleRecipe(ADItems.BISON_MINCE.get(), ADItems.BISON_PATTY.get(), 1, 200, output);
        tripleRecipe(ADItems.RAW_BUNFUNGUS.get(), ADItems.COOKED_BUNFUNGUS.get(), 1, 200, output);
        tripleRecipe(ADItems.RAW_BUNFUNGUS_DRUMSTICK.get(), ADItems.COOKED_BUNFUNGUS_DRUMSTICK.get(), 1, 200, output);
        tripleRecipe(ADItems.RAW_CATFISH_SLICE.get(), ADItems.COOKED_CATFISH_SLICE.get(), 1, 200, output);
        tripleRecipe(AMItemRegistry.CENTIPEDE_LEG.get(), ADItems.COOKED_CENTIPEDE_LEG.get(), 1, 200, output);
        tripleRecipe(ADItems.KANGAROO_SHANK.get(), ADItems.COOKED_KANGAROO_SHANK.get(), 1, 200, output);
        tripleRecipe(ADItems.LOOSE_MOOSE_RIB.get(), ADItems.COOKED_LOOSE_MOOSE_RIB.get(), 1, 200, output);
    }

    private static void tripleRecipe(Item input, Item result, float experience, int cookingTime, RecipeOutput output) {
        String name = BuiltInRegistries.ITEM.getKey(input).getPath();
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(input), RecipeCategory.FOOD, result, experience, cookingTime)
                .unlockedBy("has_" + name, InventoryChangeTrigger.TriggerInstance.hasItems(input)).save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "smelting/" + name + "_from_campfire"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.MISC, result, experience, cookingTime)
                .unlockedBy("has_" + name, InventoryChangeTrigger.TriggerInstance.hasItems(input)).save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "smelting/" + name + "_from_smelting"));

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(input), RecipeCategory.MISC, result, experience, cookingTime)
                .unlockedBy("has_" + name, InventoryChangeTrigger.TriggerInstance.hasItems(input)).save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "smelting/" + name + "_from_smoking"));

    }
}
