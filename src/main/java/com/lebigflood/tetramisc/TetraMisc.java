package com.lebigflood.tetramisc;

import com.lebigflood.tetramisc.item.TetraMiscCreativeModeTab;
import com.lebigflood.tetramisc.item.ScrollHelper;
import com.lebigflood.tetramisc.item.TetraMiscItems;
import com.lebigflood.tetramisc.entity.TetraMiscEntities;
import com.lebigflood.tetramisc.item.CustomHexCodec;
import se.mickelus.tetra.TetraMod;
import se.mickelus.tetra.TetraRegistries;
import com.mojang.logging.LogUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
//import net.minecraftforge.fml.ModLoadingContext;
//import net.minecraftforge.fml.config.ModConfig;



@Mod(TetraMisc.MOD_ID)
public class TetraMisc {

    public static final String MOD_ID = "tetramisc";
    public static final Logger LOGGER = LogUtils.getLogger();

    public TetraMisc() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::commonSetup);
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        var bus = FMLJavaModLoadingContext.get().getModEventBus();

        TetraMiscCreativeModeTab.register(modEventBus);
        TetraMiscItems.ITEMS.register(modEventBus);
        TetraMiscEntities.ENTITY_TYPES.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        bus.addListener(this::buildCreativeTab);
        //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    public void buildCreativeTab(final BuildCreativeModeTabContentsEvent event) {
        // This method is called for every registered Creative Tab added to Minecraft, so we only want to run this code
        // whenever it's called for the Tetra creative tab (which is registered under "tetra:default"
        if (event.getTabKey().location().equals(new ResourceLocation("tetramisc:tetramisc_tab"))) {
            LOGGER.info("Registering TetraMisc schematics with Tetra creative tab");
            event.accept(this.setupSchematic("greatsword/falchion", "ancient_warfare", new String[]{"greatsword/falchion"}, false, 2, 0xf9651c, 9, 13, 6, 1));
            event.accept(this.setupSchematic("polearm/battlehammer", "ancient_warfare", new String[]{"polearm/battlehammer"}, false, 2, 0x82D81f, 4, 14, 1, 7));
            event.accept(this.setupSchematic("greatsword/estoc", "ancient_warfare", new String[]{"greatsword/estoc"}, false, 2, 0x1defcc, 3, 10, 4, 8));
            event.accept(this.setupSchematic("single/battlespade", "ancient_warfare", new String[]{ "single/battlespade" }, false, 2, 0xf0dc27, 1, 10, 5, 8));
            event.accept(this.setupSchematic("demon_core", "nuclear_stick", new String[]{"demon_core"}, false, 1, 0x27f027, 6, 3, 15, 11));
            event.accept(this.setupSchematic("energized_core/supercharge", "elements", new String[]{"energized_core/supercharge"}, true, 0, 0xfff726, 8, 7, 9, 2));
            event.accept(this.setupSchematic("frigid_core/cryogenize", "elements", new String[]{"frigid_core/cryogenize"}, true, 0, 0xdff9f7, 1, 4, 6, 3));
            event.accept(this.setupSchematic("hematic_core/transfuse", "elements", new String[]{"hematic_core/transfuse"}, true, 0, 0xbd1313, 9, 5, 11, 6));
            event.accept(this.setupSchematic("molten_core/enkindle", "elements", new String[]{"molten_core/enkindle"}, true, 0, 0xf48c14, 3, 7, 1, 12));
            event.accept(this.setupSchematic("elements_combined", "elements", new String[]{"energized_core/supercharge", "frigid_core/cryogenize", "hematic_core/transfuse", "molten_core/enkindle"}, true, 0, 0xc281ef, 7, 6, 5, 11));
        }
    }

    private static final RegistryObject<Item> tetraScroll = RegistryObject.create(new ResourceLocation("tetra:scroll_rolled"), TetraRegistries.items.getRegistryName(), TetraMod.MOD_ID);
    private ItemStack setupSchematic(String key, String details, String[] schematics, boolean isIntricate, int material, int tint, Integer... glyphs) {
        ScrollHelper data = new ScrollHelper(key, Optional.ofNullable(details), isIntricate, material, tint, Arrays.asList(glyphs), (List)Arrays.<String>stream(schematics).map(s -> new ResourceLocation(TetraMod.MOD_ID, s)).collect(Collectors.toList()), Collections.emptyList());
        ItemStack itemStack = new ItemStack((ItemLike)tetraScroll.get());
        data.write(itemStack);
        return itemStack;
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}