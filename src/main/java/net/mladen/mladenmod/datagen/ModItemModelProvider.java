package net.mladen.mladenmod.datagen;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.blocks.ModBlocks;
import net.mladen.mladenmod.item.Moditems;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;

public class ModItemModelProvider extends ItemModelProvider {

    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MladenMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(Moditems.NANOCHITIN);
        simpleItem(Moditems.SHIELDING_WAFER);
        simpleItem(Moditems.ENDERIZED_SHIELDING_WAFER);
        simpleItem(Moditems.RECYCLED_METAL_SHIELDING_WAFER);
        simpleItem(Moditems.SALVAGED_METAL);
        simpleItem(Moditems.SALVAGED_MECHANISM);
        simpleItem(Moditems.ENDER_CORE);
        simpleItem(Moditems.STABLE_CORE);
        simpleItem(Moditems.SCHEM_ITEM);
        simpleItem(Moditems.HELMET_SCHEMATIC);
        simpleItem(Moditems.CHESTPLATE_SCHEMATIC);
        simpleItem(Moditems.LEGGINGS_SCHEMATIC);
        simpleItem(Moditems.BOOTS_SCHEMATIC);
        simpleItem(Moditems.TELEPORTATION_SCHEMATIC);
        simpleItem(Moditems.REPAIRED_MODULE);



        withExistingParent("puter_block", modLoc("block/puter_block"));




        simpleBlockItem(ModBlocks.SHIELDING_DOOR);
        trapdoorItem(ModBlocks.SHIELDING_TRAPDOOR);


        trimmedArmorItem(Moditems.FUTURE_HELMET);
        trimmedArmorItem(Moditems.FUTURE_CHESTPLATE);
        trimmedArmorItem(Moditems.FUTURE_LEGGINGS);
        trimmedArmorItem(Moditems.FUTURE_BOOTS);
        handheldItem(Moditems.TELEPORTATION_STICK);




        buttonItem(ModBlocks.REFINED_ENDSTONE_BUTTON, ModBlocks.REFINED_ENDSTONE);
        buttonItem(ModBlocks.ENDERIZED_SHIELDING_BUTTON, ModBlocks.ENDERIZED_SHIELDING);
        buttonItem(ModBlocks.RECYCLED_METAL_SHIELDING_BUTTON, ModBlocks.RECYCLED_METAL_SHIELDING);

        evenSimplerBlockItem(ModBlocks.SHIELDING_SLAB);
        evenSimplerBlockItem(ModBlocks.ENDERIZED_SHIELDING_SLAB);
        evenSimplerBlockItem(ModBlocks.RECYCLED_METAL_SHIELDING_SLAB);
        evenSimplerBlockItem(ModBlocks.SHIELDING_PRESSURE_PLATE);
        evenSimplerBlockItem(ModBlocks.ENDERIZED_SHIELDING_PRESSURE_PLATE);
        evenSimplerBlockItem(ModBlocks.RECYCLED_METAL_SHIELDING_PRESSURE_PLATE);

        fenceItem(ModBlocks.RECYCLED_METAL_SHIELDING_FENCE, ModBlocks.RECYCLED_METAL_SHIELDING);

        evenSimplerBlockItem(ModBlocks.ENDERIZED_SHIELDING_STAIRS);
        evenSimplerBlockItem(ModBlocks.RECYCLED_METAL_SHIELDING_STAIRS);

        withExistingParent(ModBlocks.FUTURE_CHEST.getId().getPath(),
                modLoc("block/future_chest"));


        withExistingParent(Moditems.PUTERBUG_SPAWNEGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    private void trimmedArmorItem(RegistryObject<Item> itemRegistryObject) {
        final String MOD_ID = MladenMod.MOD_ID;

        if(itemRegistryObject.get() instanceof ArmorItem armorItem) {
            trimMaterials.entrySet().forEach(entry -> {

                ResourceKey<TrimMaterial> trimMaterial = entry.getKey();
                float trimValue = entry.getValue();

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = "item/" + armorItem;
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = new ResourceLocation(MOD_ID, armorItemPath);
                ResourceLocation trimResLoc = new ResourceLocation(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = new ResourceLocation(MOD_ID, currentTrimName);


                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");


                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc)
                        .texture("layer1", trimResLoc);


                this.withExistingParent(itemRegistryObject.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                new ResourceLocation(MOD_ID,
                                        "item/" + itemRegistryObject.getId().getPath()));
            });
        }
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(MladenMod.MOD_ID,"item/" + item.getId().getPath()));

    }

    public void evenSimplerBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(MladenMod.MOD_ID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void trapdoorItem(RegistryObject<Block> block) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath() + "_bottom"));
    }

    public void fenceItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  new ResourceLocation(MladenMod.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void buttonItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  new ResourceLocation(MladenMod.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void wallItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  new ResourceLocation(MladenMod.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }


    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(MladenMod.MOD_ID,"item/" + item.getId().getPath()));
    }

    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/handheld")).texture("layer0",
                new ResourceLocation(MladenMod.MOD_ID,"item/" + item.getId().getPath()));
    }



}