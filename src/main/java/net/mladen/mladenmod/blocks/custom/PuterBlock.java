package net.mladen.mladenmod.blocks.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.mladen.mladenmod.blocks.entity.ModBlockEntities;
import net.mladen.mladenmod.blocks.entity.PuterBlockEntity;
import org.jetbrains.annotations.Nullable;

public class PuterBlock extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;

    public PuterBlock(Properties properties) {
        super(properties
                .strength(5.0f, 15.0f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops()
                .randomTicks()
        );
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PuterBlockEntity(pos, state);
    }

    @Nullable
    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) return null;

        if (type == ModBlockEntities.PUTER_BLOCK_ENTITY.get()) {
            return (BlockEntityTicker<T>) ((lvl, pos, st, be) -> PuterBlockEntity.tick(lvl, pos, st, (PuterBlockEntity) be));
        }

        return null;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.isClientSide) return;

        if (random.nextInt(50) == 0) {
            PuterBlockEntity.spawnPuterbugs(level, pos, 2 + random.nextInt(3));
            level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 1.0f, 1.0f);
            sendTeleportParticles(level, pos);
        }
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel && !level.isClientSide) {
            RandomSource random = serverLevel.getRandom();
            int count = 3 + random.nextInt(3);

            PuterBlockEntity.spawnPuterbugs(serverLevel, pos, count);
            sendTeleportParticles(serverLevel, pos);
        }

        super.playerWillDestroy(level, pos, state, player);
    }

    private void sendTeleportParticles(ServerLevel level, BlockPos pos) {
        for (int i = 0; i < 20; i++) {
            double offsetX = level.random.nextGaussian() * 0.2;
            double offsetY = level.random.nextDouble() * 0.5 + 0.2;
            double offsetZ = level.random.nextGaussian() * 0.2;
            double x = pos.getX() + 0.5 + offsetX;
            double y = pos.getY() + 0.5 + offsetY;
            double z = pos.getZ() + 0.5 + offsetZ;
            level.sendParticles(ParticleTypes.PORTAL, x, y, z, 1, 0, 0, 0, 0);
        }

        level.playSound(null, pos, SoundEvents.ENDERMAN_TELEPORT, SoundSource.BLOCKS, 0.8f, 1.2f);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return InteractionResult.PASS;
    }
}