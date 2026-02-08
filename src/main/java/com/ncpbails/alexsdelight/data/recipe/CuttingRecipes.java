package com.ncpbails.alexsdelight.data.recipe;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.ncpbails.alexsdelight.AlexsDelight;
import com.ncpbails.alexsdelight.registry.ADItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

public class CuttingRecipes {
    public static void register(RecipeOutput output) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ADItems.RAW_BISON.get()), Ingredient.of(CommonTags.TOOLS_KNIFE), ADItems.BISON_MINCE.get(), 2)
                .save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ADItems.RAW_BUNFUNGUS.get()), Ingredient.of(CommonTags.TOOLS_KNIFE), ADItems.RAW_BUNFUNGUS_DRUMSTICK.get(), 2)
                .save(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(AMItemRegistry.KANGAROO_MEAT.get()), Ingredient.of(CommonTags.TOOLS_KNIFE), ADItems.KANGAROO_SHANK.get(), 2)
                .save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "kangaroo_meat"));
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(AMItemRegistry.MOOSE_RIBS.get()), Ingredient.of(CommonTags.TOOLS_KNIFE), ADItems.LOOSE_MOOSE_RIB.get(), 2)
                .save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "moose_ribs"));
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(AMItemRegistry.RAW_CATFISH.get()), Ingredient.of(CommonTags.TOOLS_KNIFE), ADItems.RAW_CATFISH_SLICE.get(), 2)
                .save(output, ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, "raw_catfish"));
    }
}
