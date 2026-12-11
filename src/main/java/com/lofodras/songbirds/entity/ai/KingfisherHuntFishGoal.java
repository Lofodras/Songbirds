package com.lofodras.songbirds.entity.ai;

import com.lofodras.songbirds.entity.KingfisherEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

public class KingfisherHuntFishGoal extends Goal {
    private final KingfisherEntity kingfisher;
    private final double diveSpeed;
    @Nullable
    private AbstractFish targetFish;
    private int cooldownTicks;

    public KingfisherHuntFishGoal(KingfisherEntity kingfisher, double diveSpeed) {
        this.kingfisher = kingfisher;
        this.diveSpeed = diveSpeed;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (this.kingfisher.isBaby()) return false;
        if (this.cooldownTicks > 0) {
            this.cooldownTicks--;
            return false;
        }
        if (this.kingfisher.getRandom().nextInt(40) != 0) {
            return false;
        }

        AABB searchBox = this.kingfisher.getBoundingBox().inflate(10.0, 6.0, 10.0);
        List<AbstractFish> fishes = this.kingfisher.level().getEntitiesOfClass(
                AbstractFish.class,
                searchBox,
                fish -> fish.isAlive() && fish.isInWater()
        );

        if (fishes.isEmpty()) return false;
        this.targetFish = fishes.get(this.kingfisher.getRandom().nextInt(fishes.size()));
        return true;
    }

    @Override
    public void tick() {
        if (this.targetFish == null || !this.targetFish.isAlive()) return;

        this.kingfisher.getLookControl().setLookAt(this.targetFish, 30.0F, 30.0F);
        // Nurkuje tuż nad rybę
        this.kingfisher.getNavigation().moveTo(
                this.targetFish.getX(),
                this.targetFish.getY() + 0.4,
                this.targetFish.getZ(),
                this.diveSpeed
        );

        // Gdy zbliży się na mniej niż 1.3 bloku — łapie rybę!
        if (this.kingfisher.distanceToSqr(this.targetFish) < 1.7) {
            this.kingfisher.playSound(SoundEvents.GENERIC_SPLASH, 0.7F, 1.4F);
            this.targetFish.hurt(this.kingfisher.damageSources().mobAttack(this.kingfisher), 10.0F);
            this.cooldownTicks = 400; // 20 sekund przerwy po udanym polowaniu
            this.targetFish = null;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return this.targetFish != null && this.targetFish.isAlive() && this.targetFish.isInWater();
    }

    @Override
    public void stop() {
        this.targetFish = null;
    }
}
