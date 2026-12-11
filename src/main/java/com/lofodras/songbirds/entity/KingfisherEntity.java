package com.lofodras.songbirds.entity;

import com.lofodras.songbirds.entity.ai.BirdFleeSprintGoal;
import com.lofodras.songbirds.entity.ai.BirdPerchGoal;
import com.lofodras.songbirds.entity.ai.KingfisherHuntFishGoal;
import com.lofodras.songbirds.sound.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/*? if >=1.21.2 {*/
import net.minecraft.world.entity.EntitySpawnReason;
/*?}*/

public class KingfisherEntity extends Animal implements FlyingAnimal {

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState flyAnimationState = new AnimationState();

    public KingfisherEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 10, false);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6.0)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                /*? if >= 1.21.2 {*/
                .add(Attributes.TEMPT_RANGE, 10.0)
                /*?}*/
                ;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.25));
        this.goalSelector.addGoal(2, new BirdFleeSprintGoal(this, 1.4, 7.0));
        this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, this::isFood, false));
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
        this.goalSelector.addGoal(6, new KingfisherHuntFishGoal(this, 1.45));
        this.goalSelector.addGoal(7, new BirdPerchGoal(this, 1.1));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomFlyingGoal(this, 1.0));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ItemTags.FISHES);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        /*? if <1.21.2 {*/
        /*return ModEntities.getKingfisher().create(level);
         *//*?} else {*/
        return ModEntities.getKingfisher().create(level, EntitySpawnReason.BREEDING);
        /*?}*/
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.idleAnimationState.animateWhen(!this.isFlying(), this.tickCount);
            this.flyAnimationState.animateWhen(this.isFlying(), this.tickCount);
        }
    }

    @Override
    public boolean isFlying() { return !this.onGround(); }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) { return false; }

    @Override
    protected @Nullable SoundEvent getAmbientSound() { return ModSounds.getKingfisherAmbient(); }

    @Override
    public int getAmbientSoundInterval() { return 120; }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PARROT_HURT; }

    @Override
    protected @Nullable SoundEvent getDeathSound() { return SoundEvents.PARROT_DEATH; }

    @Override
    public float getVoicePitch() { return (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.3F; }
}
