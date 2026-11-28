package com.lebigflood.tetramisc.entity;

import com.lebigflood.tetramisc.TetraMisc;
import com.lebigflood.tetramisc.entity.ForgedArrow;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TetraMiscEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TetraMisc.MOD_ID);

    public static final RegistryObject<EntityType<ForgedArrow>> FORGED_ARROW = ENTITY_TYPES.register("forged_arrow",
            () -> EntityType.Builder.<ForgedArrow>of(ForgedArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build("forged_arrow")
    );
}
