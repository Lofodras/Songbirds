package com.lofodras.songbirds.entity;

import com.lofodras.songbirds.Songbirds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/*? if >=1.21.2 {*/
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
/*?}*/

/*? if fabric {*/
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
*//*?}*/

public class ModEntities {

    private static <T extends Entity> EntityType<T> buildEntity(String name, EntityType.Builder<T> builder) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, name);
        /*? if <1.21.2 {*/
        /*return builder.build(name);
         *//*?} else {*/
        return builder.build(ResourceKey.create(Registries.ENTITY_TYPE, id));
        /*?}*/
    }

    /*? if fabric {*/
    public static final EntityType<KingfisherEntity> KINGFISHER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "kingfisher"),
            buildEntity("kingfisher", EntityType.Builder.of(KingfisherEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F))
    );

    public static final EntityType<RobinEntity> ROBIN = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "robin"),
            buildEntity("robin", EntityType.Builder.of(RobinEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F))
    );

    public static final EntityType<SparrowEntity> SPARROW = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "sparrow"),
            buildEntity("sparrow", EntityType.Builder.of(SparrowEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F))
    );

    public static EntityType<KingfisherEntity> getKingfisher() { return KINGFISHER; }
    public static EntityType<RobinEntity> getRobin() { return ROBIN; }
    public static EntityType<SparrowEntity> getSparrow() { return SPARROW; }

    public static void register() {
        FabricDefaultAttributeRegistry.register(KINGFISHER, KingfisherEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ROBIN, RobinEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SPARROW, SparrowEntity.createAttributes());
    }
    /*?}*/

    /*? if neoforge {*/
    /*public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Songbirds.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<KingfisherEntity>> KINGFISHER =
            ENTITY_TYPES.register("kingfisher", () ->
                    buildEntity("kingfisher", EntityType.Builder.of(KingfisherEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F)));

    public static final DeferredHolder<EntityType<?>, EntityType<RobinEntity>> ROBIN =
            ENTITY_TYPES.register("robin", () ->
                    buildEntity("robin", EntityType.Builder.of(RobinEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F)));

    public static final DeferredHolder<EntityType<?>, EntityType<SparrowEntity>> SPARROW =
            ENTITY_TYPES.register("sparrow", () ->
                    buildEntity("sparrow", EntityType.Builder.of(SparrowEntity::new, MobCategory.CREATURE).sized(0.4F, 0.45F)));

    public static EntityType<KingfisherEntity> getKingfisher() { return KINGFISHER.get(); }
    public static EntityType<RobinEntity> getRobin() { return ROBIN.get(); }
    public static EntityType<SparrowEntity> getSparrow() { return SPARROW.get(); }

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
        modEventBus.addListener((EntityAttributeCreationEvent event) -> {
            event.put(KINGFISHER.get(), KingfisherEntity.createAttributes().build());
            event.put(ROBIN.get(), RobinEntity.createAttributes().build());
            event.put(SPARROW.get(), SparrowEntity.createAttributes().build());
        });
    }
    *//*?}*/
}
