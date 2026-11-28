package com.lebigflood.tetramisc.item;

import com.lebigflood.tetramisc.item.TetraMiscItems;
import com.lebigflood.tetramisc.TetraMisc;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class TetraMiscCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TetraMisc.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TETRAMISC_TAB = CREATIVE_MODE_TABS.register("tetramisc_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(TetraMiscItems.FORGED_COMPOUND_PLATING.get()))
                    .title(Component.translatable("creativetab.tetramisc"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(TetraMiscItems.FORGED_FRAGMENTS.get());
                        pOutput.accept(TetraMiscItems.FORGED_COMPOUND_PLATING.get());
                        pOutput.accept(TetraMiscItems.FORGED_ARROW.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}