package com.ncpbails.alexsdelight.registry;

import com.ncpbails.alexsdelight.AlexsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ADTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS;
    public static final Supplier<CreativeModeTab> TAB;

    static {
        CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AlexsDelight.MOD_ID);
        TAB = CREATIVE_TABS.register(AlexsDelight.MOD_ID,
                () -> CreativeModeTab.builder().title(Component.translatable("itemGroup." + AlexsDelight.MOD_ID)).icon(
                        () -> new ItemStack(ADItems.LOBSTER_PASTA.get())).displayItems((parameters, output) ->
                        ADItems.CREATIVE_TAB_ITEMS.forEach((item) -> output.accept(item.get()))).build());
    }
}
