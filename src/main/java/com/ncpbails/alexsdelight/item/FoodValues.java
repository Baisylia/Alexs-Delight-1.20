package com.ncpbails.alexsdelight.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class FoodValues {

    //MEATS
    public static final FoodProperties RAW_BISON = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.5F).build();
    public static final FoodProperties COOKED_BISON = (new FoodProperties.Builder()).nutrition(10).saturationModifier(1.0F).build();
    public static final FoodProperties RAW_BUNFUNGUS = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.4F).build();
    public static final FoodProperties COOKED_BUNFUNGUS = (new FoodProperties.Builder()).nutrition(7).saturationModifier(0.7F).build();
    public static final FoodProperties COOKED_CENTIPEDE_LEG = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.7F).build();

    //CUTS
    public static final FoodProperties KANGAROO_SHANK = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).fast().build();
    public static final FoodProperties COOKED_KANGAROO_SHANK = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.4F).fast().build();
    public static final FoodProperties LOOSE_MOOSE_RIB = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).fast().build();
    public static final FoodProperties COOKED_LOOSE_MOOSE_RIB = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.4F).fast().build();
    public static final FoodProperties BISON_MINCE = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).fast().build();
    public static final FoodProperties BISON_PATTY = (new FoodProperties.Builder()).nutrition(5).saturationModifier(0.7F).fast().build();
    public static final FoodProperties RAW_BUNFUNGUS_DRUMSTICK = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).fast().build();
    public static final FoodProperties COOKED_BUNFUNGUS_DRUMSTICK = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.4F).fast().build();
    public static final FoodProperties RAW_CATFISH_SLICE = (new FoodProperties.Builder()).nutrition(1).saturationModifier(0.2F).fast().build();
    public static final FoodProperties COOKED_CATFISH_SLICE = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.3F).fast().build();

    //MEALS
    public static final FoodProperties GONGYLIDIA_BRUSCHETTA = (new FoodProperties.Builder()).nutrition(10).saturationModifier(1.0F).build();
    public static final FoodProperties MAGGOT_SALAD = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, vectorwing.farmersdelight.common.FoodValues.SHORT_DURATION, 0), 1.0F).build();

    public static final FoodProperties KANGAROO_STEW = (new FoodProperties.Builder()).nutrition(10).saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, vectorwing.farmersdelight.common.FoodValues.LONG_DURATION, 0), 1.0F).build();
    public static final FoodProperties ACACIA_BLOSSOM_SOUP = (new FoodProperties.Builder()).nutrition(12).saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, vectorwing.farmersdelight.common.FoodValues.LONG_DURATION, 0), 1.0F).build();
    public static final FoodProperties LOBSTER_PASTA = (new FoodProperties.Builder()).nutrition(10).saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, vectorwing.farmersdelight.common.FoodValues.LONG_DURATION, 0), 1.0F).build();
    public static final FoodProperties BISON_BURGER = (new FoodProperties.Builder()).nutrition(12).saturationModifier(1.1F).build();
    public static final FoodProperties BUNFUNGUS_SANDWICH = (new FoodProperties.Builder()).nutrition(10).saturationModifier(1.0F).build();
    public static final FoodProperties KANGAROO_PASTA = (new FoodProperties.Builder()).nutrition(10).saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, vectorwing.farmersdelight.common.FoodValues.LONG_DURATION, 0), 1.0F).build();

}
