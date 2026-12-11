package com.lofodras.songbirds.item;

import com.lofodras.songbirds.Songbirds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/*? if fabric {*/
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
*//*?}*/

public class ModItemGroups {

    /*? if fabric {*/
    public static final CreativeModeTab SONGBIRDS_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "songbirds_tab"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.songbirds.songbirds_tab"))
                    .icon(() -> new ItemStack(ModItems.KINGFISHER_FEATHER))
                    .displayItems((parameters, output) -> {
                        // Tutaj wrzucasz wszystkie przedmioty i jajka spawnu z moda:
                        output.accept(ModItems.KINGFISHER_SPAWN_EGG);
                        output.accept(ModItems.ROBIN_SPAWN_EGG);
                        output.accept(ModItems.SPARROW_SPAWN_EGG);

                        output.accept(ModItems.KINGFISHER_FEATHER);
                        output.accept(ModItems.ROBIN_FEATHER);
                        output.accept(ModItems.SPARROW_FEATHER);
                    })
                    .build()
    );

    public static void register() {
        // Wywołanie w Songbirds.onInitialize() ładuje statyczne pole SONGBIRDS_TAB
    }
    /*?}*/

    /*? if neoforge {*/
    /*public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, Songbirds.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SONGBIRDS_TAB =
            CREATIVE_MODE_TABS.register("songbirds_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.songbirds.songbirds_tab"))
                    .icon(() -> new ItemStack(ModItems.KINGFISHER_FEATHER.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.KINGFISHER_SPAWN_EGG.get());
                        output.accept(ModItems.ROBIN_SPAWN_EGG.get());
                        output.accept(ModItems.SPARROW_SPAWN_EGG.get());

                        output.accept(ModItems.KINGFISHER_FEATHER.get());
                        output.accept(ModItems.ROBIN_FEATHER.get());
                        output.accept(ModItems.SPARROW_FEATHER.get());
                    })
                    .build());

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
    *//*?}*/
}
