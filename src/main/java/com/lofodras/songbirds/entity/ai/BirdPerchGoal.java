package com.lofodras.songbirds.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class BirdPerchGoal extends Goal {
    private final PathfinderMob bird;
    private final double speed;
    @Nullable
    private BlockPos perchPos;
    private int restTicks;

    public BirdPerchGoal(PathfinderMob bird, double speed) {
        this.bird = bird;
        this.speed = speed;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        // Uruchamia się losowo tylko wtedy, gdy ptak aktualnie lata
        if (this.bird.onGround() || this.bird.getRandom().nextInt(60) != 0) {
            return false;
        }
        this.perchPos = this.findPerchPos();
        return this.perchPos != null;
    }

    @Override
    public void start() {
        if (this.perchPos != null) {
            this.restTicks = 60 + this.bird.getRandom().nextInt(100); // odpoczynek 3-8 sekund
            this.bird.getNavigation().moveTo(
                    this.perchPos.getX() + 0.5,
                    this.perchPos.getY() + 1.0,
                    this.perchPos.getZ() + 0.5,
                    this.speed
            );
        }
    }

    @Override
    public boolean canContinueToUse() {
        if (this.perchPos == null) return false;
        // Leci do gałęzi, a po wylądowaniu siedzi spokojnie przez restTicks
        if (!this.bird.getNavigation().isDone()) {
            return true;
        }
        return this.bird.onGround() && this.restTicks-- > 0;
    }

    @Override
    public void stop() {
        this.perchPos = null;
        this.restTicks = 0;
    }

    @Nullable
    private BlockPos findPerchPos() {
        Level level = this.bird.level();
        RandomSource random = this.bird.getRandom();
        BlockPos origin = this.bird.blockPosition();

        for (int i = 0; i < 15; i++) {
            BlockPos candidate = origin.offset(
                    random.nextInt(17) - 8,
                    random.nextInt(9) - 4,
                    random.nextInt(17) - 8
            );
            BlockState state = level.getBlockState(candidate);
            boolean isGoodPerch = state.is(BlockTags.LEAVES)
                    || state.is(BlockTags.LOGS)
                    || state.is(BlockTags.FENCES);

            if (isGoodPerch && level.getBlockState(candidate.above()).isAir()) {
                return candidate;
            }
        }
        return null;
    }
}
