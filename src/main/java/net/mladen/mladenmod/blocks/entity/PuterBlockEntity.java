package net.mladen.mladenmod.blocks.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.mladen.mladenmod.entity.ModEntities;
import net.mladen.mladenmod.entity.custom.PuterbugEntity;

public class PuterBlockEntity extends BlockEntity {

    private int soundTickCounter = 0;

    public PuterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PUTER_BLOCK_ENTITY.get(), pos, state);
    }

    // Called every tick by the ticker
    public static void tick(Level level, BlockPos pos, BlockState state, PuterBlockEntity blockEntity) {
        if (level.isClientSide()) return;

        blockEntity.soundTickCounter++;

        // Every 80 ticks (~4 seconds), play beacon hum
        if (blockEntity.soundTickCounter >= 80) {
            level.playSound(
                    null,
                    pos,
                    SoundEvents.BEACON_AMBIENT,
                    SoundSource.BLOCKS,
                    1.0F,
                    1.0F
            );
            blockEntity.soundTickCounter = 0;
        }
    }

    // Your existing bug spawning logic
    public static void spawnPuterbugs(Level world, BlockPos origin, int count) {
        if (world.isClientSide() || !(world instanceof net.minecraft.server.level.ServerLevel serverLevel)) return;

        RandomSource rnd = world.getRandom();

        for (int i = 0; i < count; i++) {
            double dx = (rnd.nextDouble() - 0.5) * 4.0;
            double dz = (rnd.nextDouble() - 0.5) * 4.0;
            double dy = rnd.nextDouble() * 1.5;

            double x = origin.getX() + 0.5 + dx;
            double y = origin.getY() + 0.5 + dy;
            double z = origin.getZ() + 0.5 + dz;

            PuterbugEntity bug = ModEntities.PUTERBUG.get().create(world);
            if (bug == null) continue;

            bug.setPos(x, y, z);
            bug.setDeltaMovement(
                    (rnd.nextDouble() - 0.5) * 0.2,
                    0.1 + rnd.nextDouble() * 0.1,
                    (rnd.nextDouble() - 0.5) * 0.2
            );

            bug.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(origin), null, null, null);
            serverLevel.addFreshEntity(bug);
        }
    }
}



