package net.mladen.mladenmod.blocks.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

// Note: Some Forge mappings move ChunkPos around — this import works for 1.20+
import net.minecraft.world.level.ChunkPos;

public class RepairedMachineBlock extends Block {

    public RepairedMachineBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (level.isClientSide) {
            if (random.nextInt(60) == 0) {
                level.playLocalSound(
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        SoundEvents.CONDUIT_AMBIENT,
                        SoundSource.BLOCKS,
                        1.0F, // volume
                        1.0F, // pitch
                        false
                );
            }
        }
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        // Trigger only on the server when powered
        if (!level.isClientSide && level.hasNeighborSignal(pos)) {
            triggerChunkDeletion(level, pos);
        }
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
    }

    private void triggerChunkDeletion(Level level, BlockPos pos) {
        // Play Wither spawn sound
        level.playSound(null, pos, SoundEvents.WITHER_SPAWN, SoundSource.BLOCKS, 1.0F, 1.0F);

        // Identify the chunk
        ChunkPos chunkPos = new ChunkPos(pos);

        // Manually compute chunk block bounds (each chunk is 16×16 blocks)
        int startX = chunkPos.x * 16;
        int startZ = chunkPos.z * 16;
        int endX = startX + 15;
        int endZ = startZ + 15;

        // Clear all non-bedrock blocks in this chunk
        for (int x = startX; x <= endX; x++) {
            for (int z = startZ; z <= endZ; z++) {
                for (int y = level.getMinBuildHeight(); y <= level.getMaxBuildHeight(); y++) {
                    BlockPos targetPos = new BlockPos(x, y, z);
                    BlockState targetState = level.getBlockState(targetPos);

                    // Skip bedrock
                    if (!targetState.is(Blocks.BEDROCK)) {
                        level.setBlock(targetPos, Blocks.AIR.defaultBlockState(), 3);
                    }
                }
            }
        }

        // Finally, remove the machine block itself
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
    }
}
