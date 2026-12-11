package com.lofodras.songbirds.item;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.entity.ModEntities;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

/*? if >=1.21.2 {*/
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
*//*?}*/

public class ModItems {

    private static Item.Properties itemProps(String name) {
        Item.Properties props = new Item.Properties();
        /*? if >=1.21.2 {*/
        props.setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, name)));
        /*?}*/
        return props;
    }

    private static SpawnEggItem createSpawnEgg(String name, EntityType<? extends Mob> entity, int primaryColor, int secondaryColor) {
        /*? if <1.21.2 {*/
        /*return new SpawnEggItem(entity, primaryColor, secondaryColor, itemProps(name));
         *//*?} else {*/
        return new SpawnEggItem(entity, itemProps(name));
        /*?}*/
    }
    /*? if fabric {*/
    public static final Item KINGFISHER_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "kingfisher_spawn_egg"),
            createSpawnEgg("kingfisher_spawn_egg", ModEntities.KINGFISHER, 0x1b8bb4, 0xd96b27)
    );

    public static final Item ROBIN_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "robin_spawn_egg"),
            createSpawnEgg("robin_spawn_egg", ModEntities.ROBIN, 0x8c7962, 0xef8500)
    );

    public static final Item SPARROW_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "sparrow_spawn_egg"),
            createSpawnEgg("sparrow_spawn_egg", ModEntities.SPARROW, 0x793911, 0xb1ada7)
    );

    public static final Item KINGFISHER_FEATHER = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "kingfisher_feather"),
            new Item(itemProps("kingfisher_feather"))
    );

    public static final Item ROBIN_FEATHER = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "robin_feather"),
            new Item(itemProps("robin_feather"))
    );

    public static final Item SPARROW_FEATHER = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "sparrow_feather"),
            new Item(itemProps("sparrow_feather"))
    );

    public static void registerModItems() {
    }
    /*?}*/

    /*? if neoforge {*/
    /*public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Songbirds.MOD_ID);

    public static final DeferredItem<Item> KINGFISHER_SPAWN_EGG = ITEMS.register("kingfisher_spawn_egg",
            () -> createSpawnEgg("kingfisher_spawn_egg", ModEntities.getKingfisher(), 0x1b8bb4, 0xd96b27));
    public static final DeferredItem<Item> ROBIN_SPAWN_EGG = ITEMS.register("robin_spawn_egg",
            () -> createSpawnEgg("robin_spawn_egg", ModEntities.getRobin(), 0x8c7962, 0xef8500));
    public static final DeferredItem<Item> SPARROW_SPAWN_EGG = ITEMS.register("sparrow_spawn_egg",
            () -> createSpawnEgg("sparrow_spawn_egg", ModEntities.getSparrow(), 0x793911, 0xb1ada7));

    public static final DeferredItem<Item> KINGFISHER_FEATHER = ITEMS.register("kingfisher_feather",
            () -> new Item(itemProps("kingfisher_feather")));
    public static final DeferredItem<Item> ROBIN_FEATHER = ITEMS.register("robin_feather",
            () -> new Item(itemProps("robin_feather")));
    public static final DeferredItem<Item> SPARROW_FEATHER = ITEMS.register("sparrow_feather",
            () -> new Item(itemProps("sparrow_feather")));

    public static void registerModItems(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
    *//*?}*/
}
