package com.ncpbails.alexsdelight.tag;

import com.ncpbails.alexsdelight.AlexsDelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ADTags {

    public static final TagKey<Item> COOKED_BUNFUNGUS = modItemTag("cooked_bunfungus");
    public static final TagKey<Item> COOKED_KANGAROO = modItemTag("cooked_kangaroo");

    private static TagKey<Item> modItemTag(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(AlexsDelight.MOD_ID, path));
    }
}
