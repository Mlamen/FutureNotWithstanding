package net.mladen.mladenmod.blocks.entity;

import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MladenMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<PuterBlockEntity>> PUTER_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("puter_block_entity",
                    () -> BlockEntityType.Builder.of(PuterBlockEntity::new, ModBlocks.PUTER_BLOCK.get()).build(null)
            );
    public static final RegistryObject<BlockEntityType<? extends ChestBlockEntity>> FUTURE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("future_chest_entity",
                    () -> BlockEntityType.Builder.of(ChestBlockEntity::new, ModBlocks.FUTURE_CHEST.get())
                            .build(null)
            );

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}