package org.gabrieljaivona.realistic_fishing.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.gabrieljaivona.realistic_fishing.Realistic_fishing;
import org.gabrieljaivona.realistic_fishing.block.ModBlocks;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Realistic_fishing.MOD_ID);

    public static final RegistryObject<CreativeModeTab> REALISTIC_FISHING_TAB = CREATIVE_MODE_TABS.register("realistic_fishing_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SALT.get()))
                    .title(Component.translatable("creativetab.realistic_fishing_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        //Blocos
                        pOutput.accept((ModBlocks.SALT_BLOCK.get()));

                        //Peixes Assados
                        pOutput.accept(ModItems.COOKED_PACU.get());
                        pOutput.accept(ModItems.COOKED_DOURADO.get());
                        pOutput.accept(ModItems.COOKED_PIRAPUTANGA.get());
                        pOutput.accept(ModItems.COOKED_PINTADO.get());
                        pOutput.accept(ModItems.COOKED_PIRANHA.get());
                        pOutput.accept(ModItems.FISH_FILLET_ROAST.get());

                        //Peixes Cru
                        pOutput.accept(ModItems.PACU.get());
                        pOutput.accept(ModItems.DOURADO.get());
                        pOutput.accept(ModItems.PIRAPUTANGA.get());
                        pOutput.accept(ModItems.PINTADO.get());
                        pOutput.accept(ModItems.PIRANHA.get());
                        pOutput.accept(ModItems.FISH_FILLET.get());


                        //Varas

                        //Outros
                        pOutput.accept(ModItems.SALT.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
