package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.ai.pathing.BirdPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.ai.pathing.TargetPathNode;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

// Vanilla birds always prefer the air. These walk or wade to a spot on the ground nearby, and fly to anything else
public class WalkingBirdPathNodeMaker extends BirdPathNodeMaker {
    private static final int MAX_CLIMB = 2;
    // goals raise a target by this to fly there: more than they would climb on foot, so they take off even when the raised spot isn't open air
    static final int FLIGHT_HEIGHT = MAX_CLIMB + 2;
    private static final float NO_FOOTING_PENALTY = 4.0F;
    private boolean walking;

    @Override
    public PathNode getStart() {
        // vanilla starts at the surface even when the bird stands on the bottom
        BlockPos feet = BlockPos.ofFloored(this.entity.getX(), this.entity.getY() + 0.5, this.entity.getZ());
        return this.entity.isOnGround() && this.canPathThrough(feet) ? this.getStart(feet) : super.getStart();
    }

    // asked for once per search with the target, before any step is priced
    @Override
    public TargetPathNode getNode(double x, double y, double z) {
        TargetPathNode target = super.getNode(x, y, z);
        this.walking = this.getNodeType(target.x, target.y, target.z) != PathNodeType.OPEN && target.y - this.entity.getBlockY() <= MAX_CLIMB
                && this.getNodeType(target.x, target.y - 1, target.z) != PathNodeType.LEAVES;
        return target;
    }

    @Nullable
    @Override
    protected PathNode getPassableNode(int x, int y, int z) {
        PathNode node = super.getPassableNode(x, y, z);
        if (node != null && this.walking) {
            if (node.type == PathNodeType.WALKABLE) node.penalty = 0.0F;
            else if (!this.hasFooting(node)) node.penalty = Math.max(node.penalty, NO_FOOTING_PENALTY);
        }
        return node;
    }

    private boolean hasFooting(PathNode node) {
        return node.type != PathNodeType.OPEN && this.getNodeType(node.x, node.y - 1, node.z) != PathNodeType.WATER;
    }
}
