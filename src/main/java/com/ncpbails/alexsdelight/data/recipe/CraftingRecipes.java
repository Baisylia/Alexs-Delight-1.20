package com.ncpbails.alexsdelight.data.recipe;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.ncpbails.alexsdelight.registry.ADItems;
import com.ncpbails.alexsdelight.tag.ADTags;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;

public class CraftingRecipes {
    public static void register(RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BARBECUE_STICK.get(), 2)
                .requires(ModItems.TOMATO.get())
                .requires(ModItems.ONION.get())
                .requires(AMItemRegistry.COOKED_MOOSE_RIBS.get())
                .requires(Items.COOKED_CHICKEN)
                .requires(Items.STICK)
                .requires(Items.STICK)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.COOKED_MOOSE_RIBS.get(), Items.COOKED_CHICKEN))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ADItems.BISON_BURGER.get(), 1)
                .requires(CommonTags.FOODS_LEAFY_GREEN)
                .requires(CommonTags.CROPS_TOMATO)
                .requires(ADItems.BISON_PATTY.get())
                .requires(Tags.Items.CROPS_BEETROOT)
                .requires(Tags.Items.FOODS_BREAD)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ADItems.BISON_PATTY.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ADItems.BUNFUNGUS_SANDWICH.get(), 1)
                .requires(ADItems.COOKED_BUNFUNGUS.get())
                .requires(ModItems.RED_MUSHROOM_COLONY.get())
                .requires(ModItems.RED_MUSHROOM_COLONY.get())
                .requires(Tags.Items.FOODS_BREAD)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ADItems.COOKED_BUNFUNGUS.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ADItems.GONGYLIDIA_BRUSCHETTA.get(), 2)
                .requires(CommonTags.FOODS_LEAFY_GREEN)
                .requires(CommonTags.CROPS_TOMATO)
                .requires(AMItemRegistry.GONGYLIDIA.get())
                .requires(Tags.Items.FOODS_BREAD)
                .requires(AMItemRegistry.FISH_OIL.get())
                .unlockedBy("has_gongylidia", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.GONGYLIDIA.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ADItems.MAGGOT_SALAD.get(), 1)
                .requires(AMItemRegistry.MAGGOT.get())
                .requires(CommonTags.FOODS_CABBAGE)
                .requires(CommonTags.CROPS_TOMATO)
                .requires(CommonTags.CROPS_ONION)
                .requires(Tags.Items.CROPS_BEETROOT)
                .requires(Items.BOWL)
                .unlockedBy("has_maggot", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.MAGGOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ADItems.MAGGOT_SALAD.get(), 1)
                .requires(AMItemRegistry.MAGGOT.get())
                .requires(ModItems.MIXED_SALAD.get())
                .unlockedBy("has_maggot", InventoryChangeTrigger.TriggerInstance.hasItems(
                        AMItemRegistry.MAGGOT.get()))
                .save(output, ResourceLocation.fromNamespaceAndPath("alexsdelight", "maggot_salad_alt"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, AMItemRegistry.KANGAROO_BURGER.get(), 1)
                .requires(Tags.Items.FOODS_BREAD)
                .requires(ADTags.COOKED_KANGAROO)
                .requires(ADTags.COOKED_KANGAROO)
                .requires(CommonTags.FOODS_LEAFY_GREEN)
                .requires(Tags.Items.CROPS_CARROT)
                .unlockedBy("has_meat", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ADItems.COOKED_KANGAROO_SHANK.get(), AMItemRegistry.COOKED_KANGAROO_MEAT.get()))
                .save(output, ResourceLocation.fromNamespaceAndPath("alexsmobs", "kangaroo_burger"));
    }
}
