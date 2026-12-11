package com.lofodras.songbirds.sound;

import com.lofodras.songbirds.Songbirds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
*//*?}*/

public class ModSounds {

    /*? if fabric {*/
    public static final SoundEvent KINGFISHER_AMBIENT = registerSoundEvent("entity.kingfisher.ambient");
    public static final SoundEvent ROBIN_AMBIENT = registerSoundEvent("entity.robin.ambient");
    public static final SoundEvent SPARROW_AMBIENT = registerSoundEvent("entity.sparrow.ambient");

    private static SoundEvent registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static SoundEvent getKingfisherAmbient() { return KINGFISHER_AMBIENT; }
    public static SoundEvent getRobinAmbient() { return ROBIN_AMBIENT; }
    public static SoundEvent getSparrowAmbient() { return SPARROW_AMBIENT; }

    public static void registerSounds() {
        Songbirds.LOGGER.info("Registering Sounds for " + Songbirds.MOD_ID);
    }
    /*?}*/

    /*? if neoforge {*/
    /*public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Songbirds.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> KINGFISHER_AMBIENT =
            registerSoundEvent("entity.kingfisher.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> ROBIN_AMBIENT =
            registerSoundEvent("entity.robin.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPARROW_AMBIENT =
            registerSoundEvent("entity.sparrow.ambient");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static SoundEvent getKingfisherAmbient() { return KINGFISHER_AMBIENT.get(); }
    public static SoundEvent getRobinAmbient() { return ROBIN_AMBIENT.get(); }
    public static SoundEvent getSparrowAmbient() { return SPARROW_AMBIENT.get(); }

    public static void registerSounds(IEventBus modEventBus) {
        Songbirds.LOGGER.info("Registering Sounds for " + Songbirds.MOD_ID);
        SOUND_EVENTS.register(modEventBus);
    }
    *//*?}*/
}
