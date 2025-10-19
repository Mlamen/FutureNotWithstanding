package net.mladen.mladenmod.blocks;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.custom.PuterBlock;
import net.mladen.mladenmod.blocks.custom.RepairedMachineBlock;
import net.mladen.mladenmod.blocks.custom.SingleChestBlock;
import net.mladen.mladenmod.item.Moditems;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MladenMod.MOD_ID);

    public static final RegistryObject<Block> FRAMED_SHIELDING = registerBlock("framed_shielding", () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> SHIELDING_PANELS = registerBlock("shielding_panels", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> ENDERIZED_SHIELDING = registerBlock("enderized_shielding", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING = registerBlock("recycled_metal_shielding", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> BROKEN_MACHINE = registerBlock("broken_machine",
            () -> new net.mladen.mladenmod.block.custom.BrokenMachineBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> DRYWALL_BLOCK = registerBlock("drywall_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> SHIELDING_BLOCK = registerBlock("shielding_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> REFINED_ENDSTONE = registerBlock("refined_endstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE)));
    public static final RegistryObject<Block> BARREN_EARTH = registerBlock("barren_earth",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIRT)));
    public static final RegistryObject<Block> SPOTLIGHT_BLOCK = registerBlock("spotlight_block",
            () -> new Block(BlockBehaviour.Properties
                    .of()
                    .mapColor(MapColor.METAL)
                    .strength(0.3f)
                    .lightLevel(state -> 15)
                    .noOcclusion()
            ));
    public static final RegistryObject<Block> REPAIRED_MACHINE = registerBlock("repaired_machine",
            () -> new RepairedMachineBlock(BlockBehaviour.Properties
                    .of()
                    .strength(5f)
                    .requiresCorrectToolForDrops()));



    public static final RegistryObject<Block> ENDERIZED_SHIELDING_STAIRS = registerBlock("enderized_shielding_stairs",
            () -> new StairBlock(() -> ModBlocks.ENDERIZED_SHIELDING.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.COPPER)));
    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING_STAIRS = registerBlock("recycled_metal_shielding_stairs",
            () -> new StairBlock(() -> ModBlocks.RECYCLED_METAL_SHIELDING.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.COPPER)));
    public static final RegistryObject<Block> ENDERIZED_SHIELDING_BUTTON = registerBlock("enderized_shielding_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.COPPER),
                    BlockSetType.IRON, 5, true));
    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING_BUTTON = registerBlock("recycled_metal_shielding_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.COPPER),
                    BlockSetType.IRON, 20, true));
    public static final RegistryObject<Block> ENDERIZED_SHIELDING_PRESSURE_PLATE = registerBlock("enderized_shielding_pressure_plate",
                () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS, BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.COPPER),
                    BlockSetType.IRON));
    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING_PRESSURE_PLATE = registerBlock("recycled_metal_shielding_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.COPPER),
                    BlockSetType.IRON));

    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING_FENCE = registerBlock("recycled_metal_shielding_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.COPPER)));

    public static final RegistryObject<Block> SHIELDING_SLAB = registerBlock("shielding_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> ENDERIZED_SHIELDING_SLAB = registerBlock("enderized_shielding_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> RECYCLED_METAL_SHIELDING_SLAB = registerBlock("recycled_metal_shielding_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));

    public static final RegistryObject<Block> REFINED_ENDSTONE_BUTTON = registerBlock("refined_endstone_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON), BlockSetType.IRON, 10, true));
    public static final RegistryObject<Block> SHIELDING_PRESSURE_PLATE = registerBlock("shielding_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.copy(Blocks.STONE_PRESSURE_PLATE), BlockSetType.IRON));


    public static final RegistryObject<Block> SHIELDING_DOOR = registerBlock("shielding_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_DOOR), BlockSetType.IRON));

    public static final RegistryObject<Block> SHIELDING_TRAPDOOR = registerBlock("shielding_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_TRAPDOOR), BlockSetType.IRON));

    public static final RegistryObject<Block> PUTER_BLOCK =
            registerBlock("puter_block",
                    () -> new PuterBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK))
            );
    public static final RegistryObject<Block> FUTURE_CHEST = registerBlock("future_chest",
            () -> new SingleChestBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(2.5f).sound(SoundType.WOOD))
    );

    public static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return Moditems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}