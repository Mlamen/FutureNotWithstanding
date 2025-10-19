package net.mladen.mladenmod.datagen.loot;

import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.item.Moditems;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.InvertedLootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {

    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.SHIELDING_BLOCK.get());
        this.dropSelf(ModBlocks.ENDERIZED_SHIELDING.get());
        this.dropSelf(ModBlocks.RECYCLED_METAL_SHIELDING.get());
        this.dropSelf(ModBlocks.REFINED_ENDSTONE.get());
        this.dropSelf(ModBlocks.SHIELDING_PANELS.get());
        this.dropSelf(ModBlocks.DRYWALL_BLOCK.get());
        this.dropSelf(ModBlocks.FRAMED_SHIELDING.get());
        this.dropSelf(ModBlocks.SPOTLIGHT_BLOCK.get());
        this.dropSelf(ModBlocks.REPAIRED_MACHINE.get());
        this.dropSelf(ModBlocks.BARREN_EARTH.get());


        this.add(ModBlocks.BROKEN_MACHINE.get(), block -> createBrokenMachineLoot(block));

        this.add(ModBlocks.PUTER_BLOCK.get(), block -> createSilkTouchOnlyTable(ModBlocks.PUTER_BLOCK.get()));

        this.dropSelf(ModBlocks.REFINED_ENDSTONE_BUTTON.get());
        this.dropSelf(ModBlocks.ENDERIZED_SHIELDING_BUTTON.get());
        this.dropSelf(ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON.get());
        this.dropSelf(ModBlocks.SHIELDING_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.ENDERIZED_SHIELDING_STAIRS.get());
        this.dropSelf(ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS.get());
        this.dropSelf(ModBlocks.RECYCLED_METAL_SHIELDING_FENCE.get());
        this.dropSelf(ModBlocks.SHIELDING_TRAPDOOR.get());
        //not enough time to finish the chest
        this.dropSelf(ModBlocks.FUTURE_CHEST.get());

        this.add(ModBlocks.SHIELDING_SLAB.get(), block -> createSlabItemTable(ModBlocks.SHIELDING_SLAB.get()));
        this.add(ModBlocks.ENDERIZED_SHIELDING_SLAB.get(), block -> createSlabItemTable(ModBlocks.ENDERIZED_SHIELDING_SLAB.get()));
        this.add(ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get(), block -> createSlabItemTable(ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get()));
        this.add(ModBlocks.SHIELDING_DOOR.get(), block -> createDoorTable(ModBlocks.SHIELDING_DOOR.get()));
    }

    private LootTable.Builder createBrokenMachineLoot(Block block) {
        return LootTable.lootTable()

                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(block)
                                .when(MatchTool.toolMatches(
                                        ItemPredicate.Builder.item().hasEnchantment(
                                                new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.atLeast(1))
                                        )
                                ))
                        )
                )


                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.SALVAGED_METAL.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F)))
                                .when(InvertedLootItemCondition.invert(
                                        MatchTool.toolMatches(
                                                ItemPredicate.Builder.item().hasEnchantment(
                                                        new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.atLeast(1))
                                                )
                                        )
                                ))
                        )
                )


                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.SALVAGED_MECHANISM.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .when(LootItemRandomChanceCondition.randomChance(0.5F))
                                .when(InvertedLootItemCondition.invert(
                                        MatchTool.toolMatches(
                                                ItemPredicate.Builder.item().hasEnchantment(
                                                        new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.atLeast(1))
                                                )
                                        )
                                ))
                        )
                );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}