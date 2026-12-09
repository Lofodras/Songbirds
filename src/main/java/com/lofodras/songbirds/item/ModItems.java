package com.lofodras.songbirds.item;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.entity.ModEntities;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {

    // Zwykły, prosty przedmiot — dokładnie jak w Twoim starym kursie!
    public static final Item KINGFISHER_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "kingfisher_spawn_egg"),
            new SpawnEggItem(ModEntities.KINGFISHER, 0x1b8bb4, 0xd96b27, new Item.Properties())
    );

    public static final Item ROBIN_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "robin_spawn_egg"),
            new SpawnEggItem(ModEntities.ROBIN, 0x8c7962, 0xef8500, new Item.Properties())
    );

    public static final Item SPARROW_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "sparrow_spawn_egg"),
            new SpawnEggItem(ModEntities.SPARROW, 0x793911, 0xb1ada7, new Item.Properties())
    );

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(KINGFISHER_SPAWN_EGG);
            entries.accept(ROBIN_SPAWN_EGG);
            entries.accept(KINGFISHER_SPAWN_EGG);
        });
    }
}
