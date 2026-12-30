package com.lebigflood.tetramisc.item;

import com.lebigflood.tetramisc.TetraMisc;
import com.lebigflood.tetramisc.item.ForgedArrowItem;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class TetraMiscItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TetraMisc.MOD_ID);

    public static final RegistryObject<Item> FORGED_FRAGMENTS = ITEMS.register("forged_fragments",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(
                        ItemStack stack,
                        Level level,
                        List<Component> tooltipComponents,
                        TooltipFlag isAdvanced) {

                    tooltipComponents.add(
                        Component.literal("Obtained by salvaging plates of ancient material")
                            .withStyle(ChatFormatting.GRAY)
                    );

                    super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
                }
        });

    public static final RegistryObject<Item> FORGED_COMPOUND_PLATING = ITEMS.register("forged_compound_plating",
            () -> new Item(new Item.Properties()) {
	            @Override
	            public void appendHoverText(
			            ItemStack stack,
			            Level level,
			            List<Component> tooltipComponents,
			            TooltipFlag isAdvanced) {

		            tooltipComponents.add(
				            Component.literal("Can reinforce defensive modules crafted from ancient plates")
						            .withStyle(ChatFormatting.GRAY)
		            );

		            super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
	            }
		});

    public static final RegistryObject<Item> FORGED_ARROW = ITEMS.register("forged_arrow",
            () -> new ForgedArrowItem(new Item.Properties().fireResistant()));

    public static void register(IEventBus eventBus) {
    ITEMS.register(eventBus);
}
}