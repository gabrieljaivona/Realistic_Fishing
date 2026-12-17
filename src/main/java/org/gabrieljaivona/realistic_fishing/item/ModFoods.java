package org.gabrieljaivona.realistic_fishing.item;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    // Peixes crus (referência vanilla: bacalhau cru = 2 / 0.1)
    public static final FoodProperties PACU = new FoodProperties.Builder()
            .nutrition(2).saturationMod(0.1f).build();
    public static final FoodProperties PIRAPUTANGA = new FoodProperties.Builder()
            .nutrition(2).saturationMod(0.1f).build();
    public static final FoodProperties DOURADO = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.1f).build();
    public static final FoodProperties PINTADO = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.1f).build();
    public static final FoodProperties PIRANHA = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.1f).build();
    public static final FoodProperties FISH_FILLET = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.1f).build();


    // Peixes cozidos (referência vanilla: bacalhau assado = 5 / 0.6, salmão assado = 6 / 0.8)
    public static final FoodProperties COOKED_PACU = new FoodProperties.Builder()
            .nutrition(6).saturationMod(0.8f).build();
    public static final FoodProperties COOKED_DOURADO = new FoodProperties.Builder()
            .nutrition(7).saturationMod(0.8f).build();
    public static final FoodProperties COOKED_PINTADO = new FoodProperties.Builder()
            .nutrition(8).saturationMod(0.8f).build();
    public static final FoodProperties COOKED_PIRANHA = new FoodProperties.Builder()
            .nutrition(8).saturationMod(0.8f).build();
    public static final FoodProperties COOKED_PIRAPUTANGA = new FoodProperties.Builder()
            .nutrition(5).saturationMod(0.6f).build();
    public static final FoodProperties FISH_FILLET_ROAST = new FoodProperties.Builder()
            .nutrition(5).saturationMod(0.6f).build();
}
