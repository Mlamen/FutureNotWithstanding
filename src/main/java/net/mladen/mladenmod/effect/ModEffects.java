package net.mladen.mladenmod.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mladen.mladenmod.MladenMod;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MladenMod.MOD_ID);

    public static final RegistryObject<MobEffect> CLOAKING =
            EFFECTS.register("cloaking", CloakingEffect::new);
}
