package net.mladen.mladenmod.events;

import net.mladen.mladenmod.util.ModTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mladenmod")
public class UnmineableBlockHandler {

    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        BlockState state = event.getState();

        if (state.is(ModTags.Blocks.UNMINEABLE_BLOCK)) {
            ItemStack heldItem = player.getMainHandItem();

            // Check if holding Netherite pickaxe
            if (!(heldItem.getItem() instanceof PickaxeItem pickaxe) || pickaxe.getTier() != Tiers.NETHERITE) {
                // Cancel mining by setting speed to 0
                event.setNewSpeed(0.0F);
            }
        }
    }
}
