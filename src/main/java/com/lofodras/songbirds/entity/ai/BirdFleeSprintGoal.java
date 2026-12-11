package com.lofodras.songbirds.entity.ai;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class BirdFleeSprintGoal extends Goal {
    private final PathfinderMob bird;
    private final double fleeSpeed;
    private final double detectDistance;
    @Nullable
    private Player scaryPlayer;

    public BirdFleeSprintGoal(PathfinderMob bird, double fleeSpeed, double detectDistance) {
        this.bird = bird;
        this.fleeSpeed = fleeSpeed;
        this.detectDistance = detectDistance;
        // Blokuje inne cele ruchu (MOVE) na czas ucieczki
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        this.scaryPlayer = this.bird.level().getNearestPlayer(this.bird, this.detectDistance);
        if (this.scaryPlayer == null) {
            return false;
        }
        // Ptak boi się tylko, gdy gracz biegnie sprintem (i nie jest na Creative/Spectator)
        return this.scaryPlayer.isSprinting()
                && !this.scaryPlayer.isCreative()
                && !this.scaryPlayer.isSpectator();
    }

    @Override
    public void start() {
        if (this.scaryPlayer == null) return;

        // Szuka punktu 12 bloków poziomo i 7 pionowo Z DALA od gracza
        Vec3 fleePos = DefaultRandomPos.getPosAway(this.bird, 20, 10, this.scaryPlayer.position());
        if (fleePos != null) {
            // Dodajemy +3.5 bloku w górę, żeby ptak poderwał się do lotu!
            this.bird.getNavigation().moveTo(fleePos.x, fleePos.y + 4.0, fleePos.z, this.fleeSpeed);
        }
    }

    @Override
    public boolean canContinueToUse() {
        return !this.bird.getNavigation().isDone();
    }

    @Override
    public void stop() {
        this.scaryPlayer = null;
    }
}
