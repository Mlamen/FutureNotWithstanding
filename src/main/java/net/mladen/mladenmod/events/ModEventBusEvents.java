package net.mladen.mladenmod.events;


import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.entity.ModEntities;
import net.mladen.mladenmod.entity.client.PuterbugModel;
import net.mladen.mladenmod.entity.custom.PuterbugEntity;

@Mod.EventBusSubscriber(modid = MladenMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)

public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {


        event.registerLayerDefinition(PuterbugModel.LAYER_LOCATION, PuterbugModel::createBodyLayer);


    }
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.PUTERBUG.get(), PuterbugEntity.createAttributes().build());
    }

}
