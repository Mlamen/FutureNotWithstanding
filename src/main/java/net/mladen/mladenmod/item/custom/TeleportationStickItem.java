package net.mladen.mladenmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "mladenmod", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class TeleportationStickItem extends SwordItem {

    private static final Map<UUID, Integer> DELAY_MAP = new HashMap<>();

    public TeleportationStickItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        var level = attacker.level();

        if (!level.isClientSide()) {
            ((ServerLevel) level).sendParticles(ParticleTypes.PORTAL,
                    target.getX(), target.getY() + 1, target.getZ(),
                    40, 0.5, 0.5, 0.5, 0.05);
        }

        var dir = new net.minecraft.world.phys.Vec3(
                target.getX() - attacker.getX(),
                0,
                target.getZ() - attacker.getZ()
        ).normalize().scale(5.0D); // push force
        target.push(dir.x, 0.8D, dir.z);

        if (!level.isClientSide()) {
            DELAY_MAP.put(target.getUUID(), 10);
        }

        return super.hurtEnemy(stack, target, attacker);
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || DELAY_MAP.isEmpty()) return;

        Iterator<Map.Entry<UUID, Integer>> iterator = DELAY_MAP.entrySet().iterator();

        while (iterator.hasNext()) {
            var entry = iterator.next();
            UUID uuid = entry.getKey();
            int ticks = entry.getValue() - 1;

            if (ticks <= 0) {
                iterator.remove();

                for (ServerLevel level : event.getServer().getAllLevels()) {
                    var entity = level.getEntity(uuid);
                    if (entity instanceof LivingEntity living && !living.isRemoved()) {
                        handleDelayedEffect(level, living);
                        break;
                    }
                }
            } else {
                entry.setValue(ticks);
            }
        }
    }

    private static void handleDelayedEffect(ServerLevel level, LivingEntity target) {
        if (target instanceof ServerPlayer player) {

            double range = 50000.0;
            double randomX = player.getX() + (level.random.nextDouble() - 0.5) * range * 2;
            double randomZ = player.getZ() + (level.random.nextDouble() - 0.5) * range * 2;

            // Find surface height
            int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING, (int) randomX, (int) randomZ);
            double randomY = surfaceY + 1.0;

            // Adjust teleport Y so it’s in air or water
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos((int) randomX, (int) randomY, (int) randomZ);
            while (randomY < level.getMaxBuildHeight()) {
                BlockState state = level.getBlockState(pos);
                if (state.isAir() || state.getFluidState().isSourceOfType(net.minecraft.world.level.material.Fluids.WATER)) {
                    break;
                }
                pos.move(0, 1, 0);
                randomY++;
            }

            ((ServerLevel) level).sendParticles(ParticleTypes.PORTAL,
                    player.getX(), player.getY() + 1, player.getZ(),
                    100, 1.0, 1.0, 1.0, 0.1);
            level.playSound(null, player.blockPosition(),
                    SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS,
                    1.0F, 1.0F);

            player.teleportTo(level, randomX, randomY, randomZ,
                    player.getYRot(), player.getXRot());

            ((ServerLevel) level).sendParticles(ParticleTypes.PORTAL,
                    randomX, randomY + 1, randomZ,
                    100, 1.0, 1.0, 1.0, 0.1);
            level.playSound(null, new BlockPos((int) randomX, (int) randomY, (int) randomZ),
                    SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);

            System.out.println("Teleported player " + player.getName().getString() + " to safe air/water spot at " + randomX + "," + randomY + "," + randomZ);
        } else {
            ((ServerLevel) level).sendParticles(ParticleTypes.PORTAL,
                    target.getX(), target.getY() + 1, target.getZ(),
                    80, 0.5, 0.5, 0.5, 0.05);
            level.playSound(null, target.blockPosition(),
                    SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS,
                    1.0F, 1.0F);

            target.discard(); // instantly delete entity (no drops, no death)
            System.out.println("Deleted mob " + target.getName().getString());
        }
    }
}