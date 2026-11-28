package com.lebigflood.tetramisc.client;

import com.lebigflood.tetramisc.TetraMisc;
import com.lebigflood.tetramisc.entity.ForgedArrow;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class ForgedArrowRenderer extends ArrowRenderer<ForgedArrow> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(
                    TetraMisc.MOD_ID,
                    "textures/entity/projectiles/forged_arrow.png"
            );

    public ForgedArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(ForgedArrow entity) {
        return TEXTURE;
    }
}
