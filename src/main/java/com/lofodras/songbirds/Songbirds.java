package com.lofodras.songbirds;

import com.lofodras.songbirds.entity.ModEntities;
import com.lofodras.songbirds.entity.ModEntitySpawns;
import com.lofodras.songbirds.item.ModItemGroups;
import com.lofodras.songbirds.item.ModItems;
import com.lofodras.songbirds.sound.ModSounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*? if fabric {*/
import net.fabricmc.api.ModInitializer;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
*//*?}*/

/*? if neoforge {*/
/*@Mod(Songbirds.MOD_ID)
 *//*?}*/
public class Songbirds /*? if fabric {*/ implements ModInitializer /*?}*/ {
    public static final String MOD_ID = "songbirds";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /*? if neoforge {*/
    /*public Songbirds(IEventBus modEventBus) {
        LOGGER.info("Initializing Songbirds for NeoForge!");
        ModEntities.register(modEventBus);
        ModItems.registerModItems(modEventBus);
        ModItemGroups.register(modEventBus);
        ModEntitySpawns.register(modEventBus);
        ModSounds.registerSounds(modEventBus);

    }
    *//*?}*/

    /*? if fabric {*/
    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Songbirds for Fabric!");
        ModEntities.register();
        ModItems.registerModItems();
        ModItemGroups.register();
        ModEntitySpawns.addSpawns();
        ModSounds.registerSounds();
    }
    /*?}*/
}
