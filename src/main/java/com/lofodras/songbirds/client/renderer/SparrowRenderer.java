package com.lofodras.songbirds.client.renderer;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.SparrowModel;
import com.lofodras.songbirds.entity.SparrowEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SparrowRenderer extends MobRenderer<SparrowEntity, SparrowModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/sparrow.png");

    public SparrowRenderer(EntityRendererProvider.Context context) {
        // 0.25F to promień cienia pod ptaszkiem
        super(context, new SparrowModel(context.bakeLayer(SparrowModel.LAYER_LOCATION)), 0.25F);
    }

    @Override
    public ResourceLocation getTextureLocation(SparrowEntity entity) {
        return TEXTURE;
    }
}
