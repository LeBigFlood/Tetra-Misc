package com.lebigflood.tetramisc.item;

import com.lebigflood.tetramisc.entity.ForgedArrow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ForgedArrowItem extends ArrowItem {

    public ForgedArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter) {
        return new ForgedArrow(level, shooter);
    }
}
