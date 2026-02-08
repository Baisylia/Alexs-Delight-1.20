package com.ncpbails.alexsdelight.data;

import com.ncpbails.alexsdelight.data.recipe.CookingRecipes;
import com.ncpbails.alexsdelight.data.recipe.CraftingRecipes;
import com.ncpbails.alexsdelight.data.recipe.CuttingRecipes;
import com.ncpbails.alexsdelight.data.recipe.SmeltingRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipes extends RecipeProvider {
    public ModRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    protected void buildRecipes(@NotNull RecipeOutput output) {
        CraftingRecipes.register(output);
        CookingRecipes.register(output);
        CuttingRecipes.register(output);
        SmeltingRecipes.register(output);
    }
}
