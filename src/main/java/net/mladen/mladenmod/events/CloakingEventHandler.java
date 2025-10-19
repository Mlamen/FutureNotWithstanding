package net.mladen.mladenmod.events;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mladen.mladenmod.MladenMod;

@Mod.EventBusSubscriber(modid = MladenMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CloakingEventHandler {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;

        if (player.level().isClientSide()) return;

        boolean cloakActive = player.getPersistentData().getBoolean("NanochitinCloakActive");

        if (cloakActive) {

            player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 10, 0, false, true, true));
            player.setInvisible(true);
        } else {
            player.setInvisible(false);
        }
    }

    @SubscribeEvent
    public static void onMobTarget(LivingChangeTargetEvent event) {
        if (!(event.getNewTarget() instanceof Player player)) return;

        if (player.getPersistentData().getBoolean("NanochitinCloakActive")) {
            LivingEntity entity = event.getEntity();

            if (entity instanceof Mob mob) {
                mob.setTarget(null);
                event.setCanceled(true); // cancel the targeting
            }
        }
    }
}
