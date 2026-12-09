package com.lofodras.songbirds.client;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.KingfisherModel;
import com.lofodras.songbirds.client.model.RobinModel;
import com.lofodras.songbirds.client.model.SparrowModel;
import com.lofodras.songbirds.client.renderer.KingfisherRenderer;
import com.lofodras.songbirds.client.renderer.RobinRenderer;
import com.lofodras.songbirds.client.renderer.SparrowRenderer;
import com.lofodras.songbirds.entity.ModEntities;

/*? if fabric {*/
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
*//*?}*/

/*? if neoforge {*/
/*@EventBusSubscriber(modid = Songbirds.MOD_ID, value = Dist.CLIENT)
 *//*?}*/
public class SongbirdsClient /*? if fabric {*/ implements ClientModInitializer /*?}*/ {

    /*? if fabric {*/
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(KingfisherModel.LAYER_LOCATION, KingfisherModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.KINGFISHER, KingfisherRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(RobinModel.LAYER_LOCATION, RobinModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.ROBIN, RobinRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(SparrowModel.LAYER_LOCATION, SparrowModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.SPARROW, SparrowRenderer::new);
    }
    /*?}*/

    /*? if neoforge {*/
    /*@SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(KingfisherModel.LAYER_LOCATION, KingfisherModel::createBodyLayer);
        event.registerLayerDefinition(RobinModel.LAYER_LOCATION, RobinModel::createBodyLayer);
        event.registerLayerDefinition(SparrowModel.LAYER_LOCATION, SparrowModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.KINGFISHER.get(), KingfisherRenderer::new);
        event.registerEntityRenderer(ModEntities.ROBIN.get(), RobinRenderer::new);
        event.registerEntityRenderer(ModEntities.SPARROW.get(), SparrowRenderer::new);
    }
    *//*?}*/
}
