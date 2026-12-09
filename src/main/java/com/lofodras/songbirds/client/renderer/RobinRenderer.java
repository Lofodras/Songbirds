package com.lofodras.songbirds.client.renderer;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.RobinModel;
import com.lofodras.songbirds.entity.RobinEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RobinRenderer extends MobRenderer<RobinEntity, RobinModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/robin.png");

    public RobinRenderer(EntityRendererProvider.Context context) {
        // 0.25F to promień cienia pod ptaszkiem
        super(context, new RobinModel(context.bakeLayer(RobinModel.LAYER_LOCATION)), 0.25F);
    }

    @Override
    public ResourceLocation getTextureLocation(RobinEntity entity) {
        return TEXTURE;
    }
}
