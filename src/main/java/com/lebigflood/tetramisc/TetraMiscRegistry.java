package com.lebigflood.tetramisc;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TetraMiscRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TetraMisc.MOD_ID);

    public static final RegistryObject<Item> FORGED_FRAGMENTS = ITEMS.register("forged_fragments", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FORGED_COMPOUND_PLATING = ITEMS.register("forged_compound_plating", () -> new Item(new Item.Properties()));
}