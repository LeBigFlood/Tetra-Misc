package com.lebigflood.tetramisc.client;

import com.lebigflood.tetramisc.TetraMisc;
import com.lebigflood.tetramisc.entity.TetraMiscEntities;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TetraMisc.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class TetraMiscClientEvents {

    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerEntityRenderer(
                TetraMiscEntities.FORGED_ARROW.get(),
                ForgedArrowRenderer::new
        );
    }
}
