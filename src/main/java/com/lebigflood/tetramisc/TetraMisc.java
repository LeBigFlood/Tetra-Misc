package com.lebigflood.tetramisc;

import com.lebigflood.tetramisc.TetraMiscRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
//import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
//import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;



@Mod(TetraMisc.MOD_ID)
public class TetraMisc {

    public static final String MOD_ID = "tetramisc";

    public TetraMisc() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MinecraftForge.EVENT_BUS.register(this);
        //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        TetraMiscRegistry.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());

        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(TetraMiscRegistry.FORGED_FRAGMENTS);
            event.accept(TetraMiscRegistry.FORGED_COMPOUND_PLATING);
        }
    }
}