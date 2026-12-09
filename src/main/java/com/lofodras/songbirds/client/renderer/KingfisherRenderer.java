package com.lofodras.songbirds.client.renderer;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.KingfisherModel;
import com.lofodras.songbirds.entity.KingfisherEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class KingfisherRenderer extends MobRenderer<KingfisherEntity, KingfisherModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/kingfisher.png");

    public KingfisherRenderer(EntityRendererProvider.Context context) {
        // 0.25F to promień cienia pod ptaszkiem
        super(context, new KingfisherModel(context.bakeLayer(KingfisherModel.LAYER_LOCATION)), 0.25F);
    }

    @Override
    public ResourceLocation getTextureLocation(KingfisherEntity entity) {
        return TEXTURE;
    }
}
