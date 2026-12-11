package com.lofodras.songbirds.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

/*? if >= 1.21.2 {*/
import net.minecraft.world.entity.EntitySpawnReason;
/*?} else {*/
/*import net.minecraft.world.entity.MobSpawnType;
 *//*?}*/

/*? if fabric {*/
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
*//*?}*/

public class ModEntitySpawns {

    /*? if fabric {*/
    public static void addSpawns() {
        registerSpawnPlacement(ModEntities.KINGFISHER);
        registerSpawnPlacement(ModEntities.ROBIN);
        registerSpawnPlacement(ModEntities.SPARROW);

        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.RIVER, Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                MobCategory.CREATURE, ModEntities.KINGFISHER, 5, 1, 2
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_FOREST),
                MobCategory.CREATURE, ModEntities.ROBIN, 8, 1, 3
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW, Biomes.SAVANNA),
                MobCategory.CREATURE, ModEntities.SPARROW, 11, 2, 10
        );
    }

    private static <T extends Mob> void registerSpawnPlacement(EntityType<T> entityType) {
        SpawnPlacements.register(
                entityType, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canBirdSpawn
        );
    }
    /*?}*/

    /*? if neoforge {*/
    /*public static void register(IEventBus modEventBus) {
        modEventBus.addListener((RegisterSpawnPlacementsEvent event) -> {
            event.register(ModEntities.getKingfisher(), SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canBirdSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            event.register(ModEntities.getRobin(), SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canBirdSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            event.register(ModEntities.getSparrow(), SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canBirdSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        });
    }
    *//*?}*/

    public static boolean canBirdSpawn(EntityType<? extends Mob> type, LevelAccessor level,
            /*? if >= 1.21.2 {*/ EntitySpawnReason /*?} else {*/ /*MobSpawnType *//*?}*/ spawnReason,
                                       BlockPos pos, RandomSource random) {
        return level.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON)
                && level.getRawBrightness(pos, 0) > 8;
    }
}
