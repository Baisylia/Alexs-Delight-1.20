package com.ncpbails.alexsdelight.data;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.ncpbails.alexsdelight.AlexsDelight;
import com.ncpbails.alexsdelight.registry.ADItems;
import com.ncpbails.alexsdelight.tag.ADTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTags extends ItemTagsProvider {
    public ModItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTagProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, blockTagProvider, AlexsDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ADTags.COOKED_BUNFUNGUS).add(ADItems.COOKED_BUNFUNGUS.get(), ADItems.COOKED_BUNFUNGUS_DRUMSTICK.get());
        tag(ADTags.COOKED_KANGAROO).add(ADItems.COOKED_KANGAROO_SHANK.get(), AMItemRegistry.COOKED_KANGAROO_MEAT.get());
    }
}
