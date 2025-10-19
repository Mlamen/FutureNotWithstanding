package net.mladen.mladenmod.events.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mladen.mladenmod.MladenMod;
import net.minecraft.world.entity.player.Player;

@Mod.EventBusSubscriber(modid = MladenMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CloakingClientHandler {
    @SubscribeEvent
    public static void onRenderPlayer(RenderLivingEvent.Pre<?, ?> event) {
        if (event.getEntity() instanceof Player player) {
            if (player.getPersistentData().getBoolean("NanochitinCloakActive")) {
                event.setCanceled(true);
            }
        }
    }
}
