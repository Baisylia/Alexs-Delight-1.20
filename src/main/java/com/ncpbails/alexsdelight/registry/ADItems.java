package com.ncpbails.alexsdelight.registry;

import com.google.common.collect.Sets;
import com.ncpbails.alexsdelight.AlexsDelight;
import com.ncpbails.alexsdelight.item.FoodValues;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import java.util.LinkedHashSet;
import java.util.function.Supplier;

public class ADItems {

    public static final DeferredRegister<Item> ITEMS;
    public static LinkedHashSet<Supplier<Item>> CREATIVE_TAB_ITEMS;

    // CUTS
    public static Supplier<Item> KANGAROO_SHANK;
    public static Supplier<Item> COOKED_KANGAROO_SHANK;
    public static Supplier<Item> LOOSE_MOOSE_RIB;
    public static Supplier<Item> COOKED_LOOSE_MOOSE_RIB;
    public static Supplier<Item> BISON_MINCE;
    public static Supplier<Item> BISON_PATTY;
    public static Supplier<Item> RAW_BUNFUNGUS_DRUMSTICK;
    public static Supplier<Item> COOKED_BUNFUNGUS_DRUMSTICK;
    public static Supplier<Item> RAW_CATFISH_SLICE;
    public static Supplier<Item> COOKED_CATFISH_SLICE;

    // MEATS
    public static Supplier<Item> RAW_BISON;
    public static Supplier<Item> COOKED_BISON;
    public static Supplier<Item> RAW_BUNFUNGUS;
    public static Supplier<Item> COOKED_BUNFUNGUS;
    public static Supplier<Item> COOKED_CENTIPEDE_LEG;

    // MEALS
    public static Supplier<Item> GONGYLIDIA_BRUSCHETTA;
    public static Supplier<Item> MAGGOT_SALAD;
    public static Supplier<Item> KANGAROO_STEW;
    public static Supplier<Item> ACACIA_BLOSSOM_SOUP;
    public static Supplier<Item> LOBSTER_PASTA;
    public static Supplier<Item> BISON_BURGER;
    public static Supplier<Item> BUNFUNGUS_SANDWICH;
    public static Supplier<Item> KANGAROO_PASTA;

    static {
        ITEMS = DeferredRegister.create(Registries.ITEM, AlexsDelight.MOD_ID);
        CREATIVE_TAB_ITEMS = Sets.newLinkedHashSet();

        //CUTS
        KANGAROO_SHANK = registerWithTab("kangaroo_shank",
                () -> new Item(foodItem(FoodValues.KANGAROO_SHANK)));

        COOKED_KANGAROO_SHANK = registerWithTab("cooked_kangaroo_shank",
                () -> new Item(foodItem(FoodValues.COOKED_KANGAROO_SHANK)));

        LOOSE_MOOSE_RIB = registerWithTab("loose_moose_rib",
                () -> new Item(foodItem(FoodValues.LOOSE_MOOSE_RIB)));

        COOKED_LOOSE_MOOSE_RIB = registerWithTab("cooked_loose_moose_rib",
                () -> new Item(foodItem(FoodValues.COOKED_LOOSE_MOOSE_RIB)));

        BISON_MINCE = registerWithTab("bison_mince",
                () -> new Item(foodItem(FoodValues.BISON_MINCE)));

        BISON_PATTY = registerWithTab("bison_patty",
                () -> new Item(foodItem(FoodValues.BISON_PATTY)));

        RAW_BUNFUNGUS_DRUMSTICK = registerWithTab("raw_bunfungus_drumstick",
                () -> new Item(foodItem(FoodValues.RAW_BUNFUNGUS_DRUMSTICK)));

        COOKED_BUNFUNGUS_DRUMSTICK = registerWithTab("cooked_bunfungus_drumstick",
                () -> new Item(foodItem(FoodValues.COOKED_BUNFUNGUS_DRUMSTICK)));

        COOKED_CATFISH_SLICE = registerWithTab("cooked_catfish_slice",
                () -> new Item(foodItem(FoodValues.COOKED_CATFISH_SLICE)));

        RAW_CATFISH_SLICE = registerWithTab("raw_catfish_slice",
                () -> new Item(foodItem(FoodValues.RAW_CATFISH_SLICE)));


        //MEATS

        RAW_BISON = registerWithTab("raw_bison",
                () -> new Item(foodItem(FoodValues.RAW_BISON)));

        COOKED_BISON = registerWithTab("cooked_bison",
                () -> new Item(foodItem(FoodValues.COOKED_BISON)));

        RAW_BUNFUNGUS = registerWithTab("raw_bunfungus",
                () -> new Item(foodItem(FoodValues.RAW_BUNFUNGUS)));

        COOKED_BUNFUNGUS = registerWithTab("cooked_bunfungus",
                () -> new Item(foodItem(FoodValues.COOKED_BUNFUNGUS)));

        COOKED_CENTIPEDE_LEG = registerWithTab("cooked_centipede_leg",
                () -> new Item(foodItem(FoodValues.COOKED_CENTIPEDE_LEG)));


        //MEALS
        GONGYLIDIA_BRUSCHETTA = registerWithTab("gongylidia_bruschetta",
                () -> new Item(foodItem(FoodValues.GONGYLIDIA_BRUSCHETTA)));

        MAGGOT_SALAD = registerWithTab("maggot_salad",
                () -> new ConsumableItem(bowlFoodItem(FoodValues.MAGGOT_SALAD)));

        KANGAROO_STEW = registerWithTab("kangaroo_stew",
                () -> new ConsumableItem(bowlFoodItem(FoodValues.KANGAROO_STEW)));

        ACACIA_BLOSSOM_SOUP = registerWithTab("acacia_blossom_soup",
                () -> new ConsumableItem(bowlFoodItem(FoodValues.ACACIA_BLOSSOM_SOUP)));

        LOBSTER_PASTA = registerWithTab("lobster_pasta",
                () -> new ConsumableItem(bowlFoodItem(FoodValues.LOBSTER_PASTA)));

        BISON_BURGER = registerWithTab("bison_burger",
                () -> new Item(foodItem(FoodValues.BISON_BURGER)));

        BUNFUNGUS_SANDWICH = registerWithTab("bunfungus_sandwich",
                () -> new Item(foodItem(FoodValues.BUNFUNGUS_SANDWICH)));

        KANGAROO_PASTA = registerWithTab("kangaroo_pasta",
                () -> new ConsumableItem(bowlFoodItem(FoodValues.KANGAROO_PASTA)));

    }

    public static Supplier<Item> registerWithTab(String name, Supplier<Item> supplier) {
        Supplier<Item> item = ITEMS.register(name, supplier);
        CREATIVE_TAB_ITEMS.add(item);
        return item;
    }

    public static Item.Properties foodItem(FoodProperties food) {
        return (new Item.Properties()).food(food);
    }

    public static Item.Properties bowlFoodItem(FoodProperties food) {
        return (new Item.Properties()).food(food).craftRemainder(Items.BOWL).stacksTo(16);
    }

}
