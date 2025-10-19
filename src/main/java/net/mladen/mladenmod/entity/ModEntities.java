package net.mladen.mladenmod.entity;

import net.mladen.mladenmod.MladenMod;
import net.mladen.mladenmod.entity.custom.PuterbugEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MladenMod.MOD_ID);

    public static final RegistryObject<EntityType<PuterbugEntity>> PUTERBUG =
            ENTITY_TYPES.register("puterbug", () -> EntityType.Builder.of(PuterbugEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.5f).build("puterbug"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}