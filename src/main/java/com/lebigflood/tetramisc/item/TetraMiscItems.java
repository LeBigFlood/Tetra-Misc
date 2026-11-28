package com.lebigflood.tetramisc.item;

import com.lebigflood.tetramisc.TetraMisc;
import com.lebigflood.tetramisc.item.ForgedArrowItem;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TetraMiscItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TetraMisc.MOD_ID);

    public static final RegistryObject<Item> FORGED_FRAGMENTS = ITEMS.register("forged_fragments",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FORGED_COMPOUND_PLATING = ITEMS.register("forged_compound_plating",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FORGED_ARROW = ITEMS.register("forged_arrow",
            () -> new ForgedArrowItem(new Item.Properties().fireResistant()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}