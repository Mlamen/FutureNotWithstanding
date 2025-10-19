package net.mladen.mladenmod;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.blocks.entity.ModBlockEntities;
import net.mladen.mladenmod.effect.ModEffects;
import net.mladen.mladenmod.entity.ModEntities;
import net.mladen.mladenmod.entity.client.PuterbugRenderer;
import net.mladen.mladenmod.item.ModCreativeModeTabs;
import net.mladen.mladenmod.item.Moditems;
import net.mladen.mladenmod.item.custom.TeleportationStickItem;
import net.mladen.mladenmod.loot.ModLootModifiers;
import org.slf4j.Logger;

@Mod(MladenMod.MOD_ID)
public class MladenMod {

    public static final String MOD_ID = "mladenmod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MladenMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        Moditems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModEntities.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(TeleportationStickItem.class);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        if (FMLEnvironment.dist.isClient()) {
            MinecraftForge.EVENT_BUS.register(net.mladen.mladenmod.events.client.CloakingRenderHandler.class);
        }
    }


    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.PUTERBUG.get(), PuterbugRenderer::new);
        }
    }
}