package net.mladen.mladenmod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.entity.ModEntities;
import net.mladen.mladenmod.item.custom.TeleportationStickItem;

import java.util.Map;



public class Moditems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MladenMod.MOD_ID);

    public static final RegistryObject<Item> NANOCHITIN = ITEMS.register("nano_chitin",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SHIELDING_WAFER = ITEMS.register("shielding_wafer",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SALVAGED_MECHANISM = ITEMS.register("salvaged_mechanism",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENDER_CORE = ITEMS.register("ender_core",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STABLE_CORE = ITEMS.register("stable_core",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCHEM_ITEM = ITEMS.register("schem_item",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FUTURE_HELMET = ITEMS.register("future_helmet",
            () -> new ModArmorItem(ModArmorMaterials.NANOCHITIN, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> FUTURE_CHESTPLATE = ITEMS.register("future_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.NANOCHITIN, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> FUTURE_LEGGINGS = ITEMS.register("future_leggings",
            () -> new ModArmorItem(ModArmorMaterials.NANOCHITIN, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> FUTURE_BOOTS = ITEMS.register("future_boots",
            () -> new ModArmorItem(ModArmorMaterials.NANOCHITIN, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> HELMET_SCHEMATIC = ITEMS.register("helmet_schematic",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHESTPLATE_SCHEMATIC = ITEMS.register("chestplate_schematic",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LEGGINGS_SCHEMATIC = ITEMS.register("leggings_schematic",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BOOTS_SCHEMATIC = ITEMS.register("boots_schematic",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TELEPORTATION_SCHEMATIC = ITEMS.register("teleportation_schematic",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENDERIZED_SHIELDING_WAFER = ITEMS.register("enderized_shielding_wafer",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RECYCLED_METAL_SHIELDING_WAFER = ITEMS.register("recycled_metal_shielding_wafer",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SALVAGED_METAL = ITEMS.register("salvaged_metal",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> REPAIRED_MODULE = ITEMS.register("repaired_module",
            () -> new Item(new Item.Properties()));





    public static final RegistryObject<Item> TELEPORTATION_STICK = ITEMS.register("usb_stick",
            () -> new TeleportationStickItem(ModToolTiers.NANOCHITIN, 1, 3f, new Item.Properties()));


    public static final RegistryObject<Item> PUTERBUG_SPAWNEGG = ITEMS.register("puterbug_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PUTERBUG, 0xf8ffdb, 0xd738d9, new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

@Mod.EventBusSubscriber(modid = MladenMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
class ModItemEvents {


        }

