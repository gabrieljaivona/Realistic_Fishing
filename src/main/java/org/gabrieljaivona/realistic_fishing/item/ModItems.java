package org.gabrieljaivona.realistic_fishing.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.gabrieljaivona.realistic_fishing.Realistic_fishing;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Realistic_fishing.MOD_ID);

    public static final RegistryObject<Item> SALT = ITEMS.register("salt",
            () -> new Item(new Item.Properties()));

    // Peixes crus
    public static final RegistryObject<Item> PACU = registerFood("pacu", ModFoods.PACU);
    public static final RegistryObject<Item> DOURADO = registerFood("dourado", ModFoods.DOURADO);
    public static final RegistryObject<Item> PIRAPUTANGA = registerFood("piraputanga", ModFoods.PIRAPUTANGA);
    public static final RegistryObject<Item> PINTADO = registerFood("pintado", ModFoods.PINTADO);
    public static final RegistryObject<Item> PIRANHA = registerFood("piranha", ModFoods.PIRANHA);

    public static final RegistryObject<Item> FISH_FILLET = registerFood("fish_fillet", ModFoods.FISH_FILLET);

    // Peixes cozidos
    public static final RegistryObject<Item> COOKED_PACU = registerFood("cooked_pacu", ModFoods.COOKED_PACU);
    public static final RegistryObject<Item> COOKED_DOURADO = registerFood("cooked_dourado", ModFoods.COOKED_DOURADO);
    public static final RegistryObject<Item> COOKED_PIRAPUTANGA = registerFood("cooked_piraputanga", ModFoods.COOKED_PIRAPUTANGA);
    public static final RegistryObject<Item> COOKED_PINTADO = registerFood("cooked_pintado", ModFoods.COOKED_PINTADO);
    public static final RegistryObject<Item> COOKED_PIRANHA = registerFood("cooked_piranha", ModFoods.COOKED_PIRANHA);

    public static final RegistryObject<Item> FISH_FILLET_ROAST = registerFood("fish_fillet_roast", ModFoods.FISH_FILLET_ROAST);

    // Frutas

    private static RegistryObject<Item> registerFood(String name, FoodProperties food) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().food(food)));
    }

    public static void register(IEventBus eventBus) {
         ITEMS.register(eventBus);
    }

}
