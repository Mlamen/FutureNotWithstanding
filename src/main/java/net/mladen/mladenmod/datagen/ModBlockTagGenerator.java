package net.mladen.mladenmod.datagen;

import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.item.Moditems;
import net.mladen.mladenmod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MladenMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {


        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.SHIELDING_BLOCK.get(),
                        ModBlocks.SHIELDING_SLAB.get(),
                        ModBlocks.FRAMED_SHIELDING.get(),
                        ModBlocks.REPAIRED_MACHINE.get(),
                        ModBlocks.SPOTLIGHT_BLOCK.get(),
                        ModBlocks.REFINED_ENDSTONE.get(),
                        ModBlocks.ENDERIZED_SHIELDING.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING.get(),
                        ModBlocks.ENDERIZED_SHIELDING_SLAB.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get(),
                        ModBlocks.ENDERIZED_SHIELDING_STAIRS.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get(),
                        ModBlocks.SHIELDING_PANELS.get(),
                        ModBlocks.SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.FUTURE_CHEST.get(),
                        ModBlocks.REFINED_ENDSTONE.get(),
                        ModBlocks.PUTER_BLOCK.get(),
                        ModBlocks.BROKEN_MACHINE.get(),
                        ModBlocks.SHIELDING_DOOR.get(),
                        ModBlocks.SHIELDING_TRAPDOOR.get(),
                        ModBlocks.ENDERIZED_SHIELDING_BUTTON.get(),
                        ModBlocks.SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get(),
                        ModBlocks.REFINED_ENDSTONE_BUTTON.get());

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.BARREN_EARTH.get());




        this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.DRYWALL_BLOCK.get());

        this.tag(BlockTags.NEEDS_DIAMOND_TOOL).add
                        (ModBlocks.REFINED_ENDSTONE.get(),
                        ModBlocks.REFINED_ENDSTONE_BUTTON.get());

        this.tag(ModTags.Blocks.UNMINEABLE_BLOCK).add(
                ModBlocks.SHIELDING_BLOCK.get(),
                ModBlocks.FRAMED_SHIELDING.get(),
                ModBlocks.ENDERIZED_SHIELDING.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING.get(),
                ModBlocks.SHIELDING_SLAB.get(),
                ModBlocks.REPAIRED_MACHINE.get(),
                ModBlocks.SPOTLIGHT_BLOCK.get(),
                ModBlocks.REFINED_ENDSTONE.get(),
                ModBlocks.ENDERIZED_SHIELDING_SLAB.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get(),
                ModBlocks.ENDERIZED_SHIELDING_STAIRS.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get(),
                ModBlocks.SHIELDING_PANELS.get(),
                ModBlocks.PUTER_BLOCK.get(),
                ModBlocks.BROKEN_MACHINE.get(),
                ModBlocks.SHIELDING_DOOR.get(),
                ModBlocks.SHIELDING_TRAPDOOR.get(),
                ModBlocks.ENDERIZED_SHIELDING_BUTTON.get(),
                ModBlocks.SHIELDING_PRESSURE_PLATE.get(),
                ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get(),
                ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get(),
                ModBlocks.SHIELDING_PRESSURE_PLATE.get());







        this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL).add(
                        ModBlocks.SHIELDING_BLOCK.get(),
                        ModBlocks.FRAMED_SHIELDING.get(),
                        ModBlocks.ENDERIZED_SHIELDING.get(),
                        ModBlocks.REPAIRED_MACHINE.get(),
                        ModBlocks.SPOTLIGHT_BLOCK.get(),
                        ModBlocks.REFINED_ENDSTONE.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING.get(),
                        ModBlocks.SHIELDING_SLAB.get(),
                        ModBlocks.ENDERIZED_SHIELDING_SLAB.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get(),
                        ModBlocks.ENDERIZED_SHIELDING_STAIRS.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get(),
                        ModBlocks.SHIELDING_PANELS.get(),
                        ModBlocks.PUTER_BLOCK.get(),
                        ModBlocks.BROKEN_MACHINE.get(),
                        ModBlocks.SHIELDING_DOOR.get(),
                        ModBlocks.SHIELDING_TRAPDOOR.get(),
                        ModBlocks.ENDERIZED_SHIELDING_BUTTON.get(),
                        ModBlocks.SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get(),
                        ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get(),
                        ModBlocks.SHIELDING_PRESSURE_PLATE.get());





    }
}