package com.example.examplemod;

import com.example.examplemod.Zejli;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    // On crée le registre pour les ENTITÉS
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ExampleMod.MODID);

    // On enregistre notre "example_entity"
    public static final RegistryObject<EntityType<Zejli>> EXAMPLE_ENTITY =
            ENTITY_TYPES.register("example_entity",
                    () -> EntityType.Builder.of(Zejli::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.0f) // Largeur, Hauteur (hitbox)
                            .build("example_entity"));

    // Méthode pour charger le registre (comme dans ExampleMod)
    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}