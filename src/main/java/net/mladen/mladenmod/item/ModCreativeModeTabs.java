package net.mladen.mladenmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab>   CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MladenMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MLADEN_TAB = CREATIVE_MODE_TABS.register("mladen_tab" ,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.PUTERBUG_SPAWNEGG.get()))
                    .title(Component.translatable("creativetab.mladen_tab"))
                    .displayItems((itemDisplayParameters, output) ->  {


                        output.accept(ModBlocks.DRYWALL_BLOCK.get());
                        output.accept(Moditems.NANOCHITIN.get());
                        output.accept(Moditems.ENDER_CORE.get());
                        output.accept(Moditems.SALVAGED_MECHANISM.get());
                        output.accept(Moditems.SALVAGED_METAL.get());
                        output.accept(Moditems.SCHEM_ITEM.get());
                        output.accept(Moditems.STABLE_CORE.get());
                        output.accept(Moditems.SHIELDING_WAFER.get());
                        output.accept(Moditems.ENDERIZED_SHIELDING_WAFER.get());
                        output.accept(Moditems.RECYCLED_METAL_SHIELDING_WAFER.get());
                        output.accept(Moditems.HELMET_SCHEMATIC.get());
                        output.accept(Moditems.CHESTPLATE_SCHEMATIC.get());
                        output.accept(Moditems.LEGGINGS_SCHEMATIC.get());
                        output.accept(Moditems.BOOTS_SCHEMATIC.get());
                        output.accept(Moditems.TELEPORTATION_SCHEMATIC.get());

                        output.accept(Moditems.FUTURE_HELMET.get());
                        output.accept(Moditems.FUTURE_CHESTPLATE.get());
                        output.accept(Moditems.FUTURE_LEGGINGS.get());
                        output.accept(Moditems.FUTURE_BOOTS.get());
                        output.accept(Moditems.REPAIRED_MODULE.get());
                        output.accept(Moditems.TELEPORTATION_STICK.get());





                        output.accept(ModBlocks.BARREN_EARTH.get());


                        output.accept(ModBlocks.SHIELDING_BLOCK.get());
                        output.accept(ModBlocks.SHIELDING_PANELS.get());
                        output.accept(ModBlocks.ENDERIZED_SHIELDING.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING.get());
                        output.accept(ModBlocks.FRAMED_SHIELDING.get());
                        output.accept(ModBlocks.SHIELDING_SLAB.get());
                        output.accept(ModBlocks.ENDERIZED_SHIELDING_SLAB.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get());
                        output.accept(ModBlocks.SHIELDING_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.REFINED_ENDSTONE.get());
                        output.accept(ModBlocks.REFINED_ENDSTONE_BUTTON.get());
                        output.accept(ModBlocks.ENDERIZED_SHIELDING_BUTTON.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get());
                        output.accept(ModBlocks.ENDERIZED_SHIELDING_STAIRS.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get());
                        output.accept(ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get());
                        output.accept(Moditems.PUTERBUG_SPAWNEGG.get());
                        output.accept(ModBlocks.BROKEN_MACHINE.get());
                        output.accept(ModBlocks.PUTER_BLOCK.get());
                        output.accept(ModBlocks.REPAIRED_MACHINE.get());
                        output.accept(ModBlocks.SPOTLIGHT_BLOCK.get());


                        output.accept(ModBlocks.SHIELDING_DOOR.get());
                        output.accept(ModBlocks.SHIELDING_TRAPDOOR.get());
                        //couldnt get this to work in time man output.accept(ModBlocks.FUTURE_CHEST.get());







                    }

                    )

                    .build());




    public static void register(IEventBus eventBus) {


        CREATIVE_MODE_TABS.register(eventBus);
    }
}
