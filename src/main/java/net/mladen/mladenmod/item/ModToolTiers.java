package net.mladen.mladenmod.item;

import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.item.Moditems;
import net.mladen.mladenmod.util.ModTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    public static final Tier NANOCHITIN = TierSortingRegistry.registerTier(
            new ForgeTier(5, 1500, 5f, 1f, 25,
                    ModTags.Blocks.NEEDS_NANOCHITIN_TOOL, () -> Ingredient.of(Moditems.NANOCHITIN.get())),
            new ResourceLocation(MladenMod.MOD_ID, "nano_chitin"), List.of(Tiers.NETHERITE), List.of());

}

