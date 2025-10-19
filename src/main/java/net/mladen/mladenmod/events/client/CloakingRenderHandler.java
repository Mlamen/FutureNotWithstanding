package net.mladen.mladenmod.events.client;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.effect.ModEffects;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = MladenMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CloakingRenderHandler {

    private static final Map<LivingEntityRenderer<?, ?>, List<RenderLayer<?, ?>>> REMOVED_LAYERS = new IdentityHashMap<>();

    @SubscribeEvent
    public static void onRenderLivingPre(RenderLivingEvent.Pre<?, ?> event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!player.hasEffect(ModEffects.CLOAKING.get())) return;

        LivingEntityRenderer<?, ?> renderer = event.getRenderer();

        List<RenderLayer<?, ?>> layers = getLayers(renderer);
        if (layers == null) return;

        List<RenderLayer<?, ?>> removed = new ArrayList<>();
        layers.removeIf(layer -> {
            if (layer instanceof HumanoidArmorLayer<?, ?, ?> armorLayer) {
                removed.add(armorLayer);
                return true;
            }
            return false;
        });

        if (!removed.isEmpty()) {
            REMOVED_LAYERS.put(renderer, removed);
        }
    }

    @SubscribeEvent
    public static void onRenderLivingPost(RenderLivingEvent.Post<?, ?> event) {
        LivingEntityRenderer<?, ?> renderer = event.getRenderer();
        List<RenderLayer<?, ?>> saved = REMOVED_LAYERS.remove(renderer);
        if (saved == null || saved.isEmpty()) return;

        List<RenderLayer<?, ?>> layers = getLayers(renderer);
        if (layers != null) {
            layers.addAll(saved);
        }
    }

    /** Access the protected 'layers' field reflectively */
    @SuppressWarnings("unchecked")
    private static List<RenderLayer<?, ?>> getLayers(LivingEntityRenderer<?, ?> renderer) {
        try {
            Field field = LivingEntityRenderer.class.getDeclaredField("layers");
            field.setAccessible(true);
            return (List<RenderLayer<?, ?>>) field.get(renderer);
        } catch (Exception e) {
            // In case of obfuscation (e.g. runtime names like f_115290_)
            try {
                Field[] fields = LivingEntityRenderer.class.getDeclaredFields();
                for (Field f : fields) {
                    if (List.class.isAssignableFrom(f.getType())) {
                        f.setAccessible(true);
                        return (List<RenderLayer<?, ?>>) f.get(renderer);
                    }
                }
            } catch (Exception ignored) {}
        }
        return null;
    }
}