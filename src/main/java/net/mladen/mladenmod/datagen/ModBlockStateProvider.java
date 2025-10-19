package net.mladen.mladenmod.datagen;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.mladen.mladenmod.blocks.custom.PuterBlock;

import net.minecraft.core.Direction;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MladenMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        // --- SIMPLE BLOCKS ---
        blockWithItem(ModBlocks.DRYWALL_BLOCK);
        blockWithItem(ModBlocks.FRAMED_SHIELDING);
        blockWithItem(ModBlocks.SHIELDING_BLOCK);
        blockWithItem(ModBlocks.SPOTLIGHT_BLOCK);
        blockWithItem(ModBlocks.REPAIRED_MACHINE);
        blockWithItem(ModBlocks.BARREN_EARTH);
        blockWithItem(ModBlocks.REFINED_ENDSTONE);

        // --- PUTER BLOCK ---
        getVariantBuilder(ModBlocks.PUTER_BLOCK.get()).forAllStates(state -> {
            Direction dir = state.getValue(PuterBlock.FACING);
            ModelFile model = models().cubeBottomTop(
                    "puter_block",
                    modLoc("block/puter_block_side"),
                    modLoc("block/puter_block_bottom"),
                    modLoc("block/puter_block_top")
            );

            int xRot = 0;
            int yRot = 0;

            switch (dir) {
                case UP -> { xRot = 0; yRot = 0; }
                case DOWN -> { xRot = 180; yRot = 0; }
                case NORTH -> { xRot = 90; yRot = 0; }
                case SOUTH -> { xRot = 270; yRot = 0; }
                case WEST -> { xRot = 90; yRot = 270; }
                case EAST -> { xRot = 90; yRot = 90; }
            }

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationX(xRot)
                    .rotationY(yRot)
                    .build();
        });

        // --- LOG-LIKE BLOCKS ---
        logBlock(((RotatedPillarBlock) ModBlocks.BROKEN_MACHINE.get()));
        blockItem(ModBlocks.BROKEN_MACHINE);

        logBlock(((RotatedPillarBlock) ModBlocks.SHIELDING_PANELS.get()));
        blockItem(ModBlocks.SHIELDING_PANELS);

        logBlock(((RotatedPillarBlock) ModBlocks.ENDERIZED_SHIELDING.get()));
        blockItem(ModBlocks.ENDERIZED_SHIELDING);

        logBlock(((RotatedPillarBlock) ModBlocks.RECYCLED_METAL_SHIELDING.get()));
        blockItem(ModBlocks.RECYCLED_METAL_SHIELDING);

        // --- STAIRS, SLABS, BUTTONS, PRESSURE PLATES, ETC ---
        stairsBlock(((StairBlock) ModBlocks.ENDERIZED_SHIELDING_STAIRS.get()), blockTexture(ModBlocks.ENDERIZED_SHIELDING.get()));
        stairsBlock(((StairBlock) ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()));

        slabBlock(((SlabBlock) ModBlocks.SHIELDING_SLAB.get()), blockTexture(ModBlocks.SHIELDING_BLOCK.get()), blockTexture(ModBlocks.SHIELDING_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.ENDERIZED_SHIELDING_SLAB.get()), blockTexture(ModBlocks.ENDERIZED_SHIELDING.get()), blockTexture(ModBlocks.ENDERIZED_SHIELDING.get()));
        slabBlock(((SlabBlock) ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()));

        buttonBlock(((ButtonBlock) ModBlocks.REFINED_ENDSTONE_BUTTON.get()), blockTexture(ModBlocks.REFINED_ENDSTONE.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.SHIELDING_PRESSURE_PLATE.get()), blockTexture(ModBlocks.SHIELDING_BLOCK.get()));
        buttonBlock(((ButtonBlock) ModBlocks.ENDERIZED_SHIELDING_BUTTON.get()), blockTexture(ModBlocks.ENDERIZED_SHIELDING.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get()), blockTexture(ModBlocks.ENDERIZED_SHIELDING.get()));
        buttonBlock(((ButtonBlock) ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()));
        fenceBlock(((FenceBlock) ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get()), blockTexture(ModBlocks.RECYCLED_METAL_SHIELDING.get()));

        // --- DOOR + TRAPDOOR ---
        doorBlockWithRenderType(((DoorBlock) ModBlocks.SHIELDING_DOOR.get()),
                modLoc("block/shielding_door_bottom"), modLoc("block/shielding_door_top"), "cutout");
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.SHIELDING_TRAPDOOR.get()),
                modLoc("block/shielding_trapdoor"), true, "cutout");


        getVariantBuilder(ModBlocks.FUTURE_CHEST.get())
                .forAllStates(state -> ConfiguredModel.builder()
                        .modelFile(models()
                                .getBuilder("future_chest")
                                .parent(new ModelFile.UncheckedModelFile(mcLoc("block/template_chest")))
                                .texture("particle", modLoc("block/future_chest"))
                                .texture("texture", modLoc("block/future_chest")))
                        .build());


        simpleBlockItem(ModBlocks.FUTURE_CHEST.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/future_chest")));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void blockItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockItem(blockRegistryObject.get(), new ModelFile.UncheckedModelFile(MladenMod.MOD_ID +
                ":block/" + ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath()));
    }
}