package com.lebigflood.tetramisc.entity;

import com.lebigflood.tetramisc.entity.TetraMiscEntities;
import com.lebigflood.tetramisc.item.TetraMiscItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ForgedArrow extends AbstractArrow {

    public ForgedArrow(EntityType<? extends ForgedArrow> type, Level level) {
        super(type, level);
    }

    public ForgedArrow(Level level, LivingEntity shooter) {
        super(TetraMiscEntities.FORGED_ARROW.get(), shooter, level);
        // Vanilla arrow damage is 2.0
        this.setBaseDamage(3.0D);
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(TetraMiscItems.FORGED_ARROW.get());
    }
}
