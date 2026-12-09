package com.lofodras.songbirds.entity;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class KingfisherEntity extends PathfinderMob implements FlyingAnimal {

    // Stany animacji – przechowują informację, czy ptak aktualnie siedzi, czy leci
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState flyAnimationState = new AnimationState();

    public KingfisherEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        // Mówimy grze, że ten mob potrafi poruszać się w powietrzu
        this.moveControl = new FlyingMoveControl(this, 10, false);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        // Nawigacja powietrzna (szukanie drogi w 3D, a nie tylko po ziemi)
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    // Statystyki moba: 6 HP (3 serduszka) i prędkość lotu
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6.0)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    // Lista zadań (AI) od najważniejszego (0) do najmniej ważnego (3)
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this)); // Nie tonie w wodzie
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.25)); // Ucieka, gdy ktoś go uderzy
        this.goalSelector.addGoal(2, new WaterAvoidingRandomFlyingGoal(this, 1.0)); // Lata losowo po okolicy
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F)); // Patrzy na gracza
    }

    // Wywołuje się 20 razy na sekundę (co tick)
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            // Jeśli nie jest w powietrzu -> odtwarzaj 'idle', jeśli leci -> odtwarzaj 'fly'
            this.idleAnimationState.animateWhen(!this.isFlying(), this.tickCount);
            this.flyAnimationState.animateWhen(this.isFlying(), this.tickCount);
        }
    }

    @Override
    public boolean isFlying() {
        return !this.onGround();
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false; // Ptaki nie giną od upadku z wysokości
    }
}
