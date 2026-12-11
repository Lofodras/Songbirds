package com.lofodras.songbirds.client.renderer;

/*? if >=1.21.2 {*/
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class BirdRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState flyAnimationState = new AnimationState();
    public int variant = 0;
}
/*?}*/
