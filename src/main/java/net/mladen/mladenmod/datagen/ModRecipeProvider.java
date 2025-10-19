package net.mladen.mladenmod.datagen;

import net.minecraft.nbt.Tag;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.item.Moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.mladen.mladenmod.MladenMod;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {


    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.STABLE_CORE.get(), 1)
                .requires(Moditems.ENDER_CORE.get())
                .requires(Moditems.SALVAGED_MECHANISM.get())
                .unlockedBy(getHasName(Moditems.ENDER_CORE.get()), has(Moditems.ENDER_CORE.get()))
                .save(pWriter);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.TELEPORTATION_STICK.get(), 1)
                .requires(Moditems.TELEPORTATION_SCHEMATIC.get())
                .requires(Moditems.SHIELDING_WAFER.get())
                .requires(Moditems.STABLE_CORE.get())
                .requires(Items.STICK)
                .unlockedBy(getHasName(Moditems.TELEPORTATION_SCHEMATIC.get()), has(Moditems.TELEPORTATION_SCHEMATIC.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.FUTURE_HELMET.get(), 1)
                .requires(Moditems.HELMET_SCHEMATIC.get())
                .requires(Moditems.SHIELDING_WAFER.get())
                .requires(Moditems.STABLE_CORE.get())
                .unlockedBy(getHasName(Moditems.HELMET_SCHEMATIC.get()), has(Moditems.HELMET_SCHEMATIC.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.FUTURE_CHESTPLATE.get(), 1)
                .requires(Moditems.CHESTPLATE_SCHEMATIC.get())
                .requires(Moditems.SHIELDING_WAFER.get())
                .requires(Moditems.STABLE_CORE.get())
                .unlockedBy(getHasName(Moditems.CHESTPLATE_SCHEMATIC.get()), has(Moditems.CHESTPLATE_SCHEMATIC.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.FUTURE_LEGGINGS.get(), 1)
                .requires(Moditems.LEGGINGS_SCHEMATIC.get())
                .requires(Moditems.SHIELDING_WAFER.get())
                .requires(Moditems.STABLE_CORE.get())
                .unlockedBy(getHasName(Moditems.LEGGINGS_SCHEMATIC.get()), has(Moditems.LEGGINGS_SCHEMATIC.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.FUTURE_BOOTS.get(), 1)
                .requires(Moditems.BOOTS_SCHEMATIC.get())
                .requires(Moditems.SHIELDING_WAFER.get())
                .requires(Moditems.STABLE_CORE.get())
                .unlockedBy(getHasName(Moditems.BOOTS_SCHEMATIC.get()), has(Moditems.BOOTS_SCHEMATIC.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.SCHEM_ITEM.get(), 1)
                .requires(Moditems.STABLE_CORE.get())
                .requires(Moditems.RECYCLED_METAL_SHIELDING_WAFER.get())
                .unlockedBy(getHasName(Moditems.STABLE_CORE.get()), has(Moditems.STABLE_CORE.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.REFINED_ENDSTONE_BUTTON.get())
                .requires(ModBlocks.REFINED_ENDSTONE.get())
                .unlockedBy(getHasName(ModBlocks.REFINED_ENDSTONE.get()), has(ModBlocks.REFINED_ENDSTONE.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.HELMET_SCHEMATIC.get(), 1)
                .requires(Moditems.SCHEM_ITEM.get())
                .requires(Items.NETHERITE_HELMET)
                .unlockedBy(getHasName(Moditems.SCHEM_ITEM.get()), has(Moditems.SCHEM_ITEM.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.CHESTPLATE_SCHEMATIC.get(), 1)
                .requires(Moditems.SCHEM_ITEM.get())
                .requires(Items.NETHERITE_CHESTPLATE)
                .unlockedBy(getHasName(Moditems.SCHEM_ITEM.get()), has(Moditems.SCHEM_ITEM.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.LEGGINGS_SCHEMATIC.get(), 1)
                .requires(Moditems.SCHEM_ITEM.get())
                .requires(Items.NETHERITE_LEGGINGS)
                .unlockedBy(getHasName(Moditems.SCHEM_ITEM.get()), has(Moditems.SCHEM_ITEM.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.BOOTS_SCHEMATIC.get(), 1)
                .requires(Moditems.SCHEM_ITEM.get())
                .requires(Items.NETHERITE_BOOTS)
                .unlockedBy(getHasName(Moditems.SCHEM_ITEM.get()), has(Moditems.SCHEM_ITEM.get()))
                .save(pWriter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.TELEPORTATION_SCHEMATIC.get(), 1)
                .requires(Moditems.SCHEM_ITEM.get())
                .requires(Items.NETHER_STAR)
                .unlockedBy(getHasName(Moditems.SCHEM_ITEM.get()), has(Moditems.SCHEM_ITEM.get()))
                .save(pWriter);



        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.FRAMED_SHIELDING.get())
                .pattern("XXX")
                .pattern("XAX")
                .pattern("XXX")
                .define('X', Moditems.ENDERIZED_SHIELDING_WAFER.get())
                .define('A', ModBlocks.SHIELDING_BLOCK.get())
                .unlockedBy(getHasName(Moditems.ENDERIZED_SHIELDING_WAFER.get()), has(Moditems.ENDERIZED_SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SPOTLIGHT_BLOCK.get())
                .pattern("XXX")
                .pattern("XAX")
                .pattern("XXX")
                .define('X', Moditems.SHIELDING_WAFER.get())
                .define('A', Items.END_ROD)
                .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.REPAIRED_MODULE.get())
                .pattern("XXX")
                .pattern("XAX")
                .pattern("XXX")
                .define('X', Moditems.ENDERIZED_SHIELDING_WAFER.get())
                .define('A', Moditems.TELEPORTATION_SCHEMATIC.get())
                .unlockedBy(getHasName(Moditems.TELEPORTATION_SCHEMATIC.get()), has(Moditems.TELEPORTATION_SCHEMATIC.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.REPAIRED_MACHINE.get())
                .pattern("XCX")
                .pattern("CAC")
                .pattern("XCX")
                .define('X', ModBlocks.ENDERIZED_SHIELDING.get())
                .define('A', ModBlocks.BROKEN_MACHINE.get())
                .define('C', Moditems.REPAIRED_MODULE.get())
                .unlockedBy(getHasName(Moditems.REPAIRED_MODULE.get()), has(Moditems.REPAIRED_MODULE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHIELDING_BLOCK.get())
                .pattern("XXX")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Moditems.SHIELDING_WAFER.get())
                .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHIELDING_PRESSURE_PLATE.get(),9)
                .pattern("XX")
                .define('X', ModBlocks.SHIELDING_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.SHIELDING_BLOCK.get()), has(ModBlocks.SHIELDING_BLOCK.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHIELDING_SLAB.get(),9)
                .pattern("XXX")
                .define('X', ModBlocks.SHIELDING_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.SHIELDING_BLOCK.get()), has(ModBlocks.SHIELDING_BLOCK.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ENDERIZED_SHIELDING_SLAB.get(),9)
                .pattern("XXX")
                .define('X', ModBlocks.ENDERIZED_SHIELDING.get())
                .unlockedBy(getHasName(ModBlocks.ENDERIZED_SHIELDING.get()), has(ModBlocks.ENDERIZED_SHIELDING.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RECYCLED_METAL_SHIELDING_SLAB.get(),9)
                .pattern("XXX")
                .define('X', ModBlocks.RECYCLED_METAL_SHIELDING.get())
                .unlockedBy(getHasName(ModBlocks.RECYCLED_METAL_SHIELDING.get()), has(ModBlocks.RECYCLED_METAL_SHIELDING.get()))
                .save(pWriter);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHIELDING_DOOR.get())
                .pattern("XX")
                .pattern("XX")
                .pattern("XX")
                .define('X', Moditems.SHIELDING_WAFER.get())
         .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SHIELDING_TRAPDOOR.get())
                .pattern("XXX")
                .define('X', Moditems.SHIELDING_WAFER.get())
                .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ENDERIZED_SHIELDING.get())
                .pattern("XXX")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Moditems.ENDERIZED_SHIELDING_WAFER.get())
                .unlockedBy(getHasName(Moditems.ENDERIZED_SHIELDING_WAFER.get()), has(Moditems.ENDERIZED_SHIELDING_WAFER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RECYCLED_METAL_SHIELDING.get())
                .pattern("XXX")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', Moditems.RECYCLED_METAL_SHIELDING_WAFER.get())
                .unlockedBy(getHasName(Moditems.RECYCLED_METAL_SHIELDING_WAFER.get()), has(Moditems.RECYCLED_METAL_SHIELDING_WAFER.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.SHIELDING_WAFER.get())
                .define('E', Moditems.NANOCHITIN.get())
                .pattern("EEE")
                .pattern("EEE")
                .pattern("EEE")
                .unlockedBy(getHasName(Moditems.NANOCHITIN.get()), has(Moditems.NANOCHITIN.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.ENDERIZED_SHIELDING_WAFER.get(),8)
                .define('A', Moditems.SHIELDING_WAFER.get())
                .define('B', Moditems.ENDER_CORE.get())
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.RECYCLED_METAL_SHIELDING_WAFER.get(),8)
                .define('A', Moditems.SHIELDING_WAFER.get())
                .define('B', Moditems.SALVAGED_METAL.get())
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy(getHasName(Moditems.SHIELDING_WAFER.get()), has(Moditems.SHIELDING_WAFER.get()))
                .save(pWriter);

    }

    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }



    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult,
                            pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer,  MladenMod.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
}