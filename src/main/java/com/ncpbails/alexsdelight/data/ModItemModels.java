package com.ncpbails.alexsdelight.data;

import com.ncpbails.alexsdelight.AlexsDelight;
import com.ncpbails.alexsdelight.registry.ADItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModels extends ItemModelProvider {
    public ModItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AlexsDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        ADItems.ITEMS.getEntries().forEach(item -> basicItem(item.get()));
    }
}
