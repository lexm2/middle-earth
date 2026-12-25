package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.sevenstars.middleearth.entity.EntitiesME;

import java.util.ArrayList;
import java.util.List;

// An unseen box on a spread wing that passes hits on to the beast, there only while it flies
public class FellBeastWingEntity extends Entity {
    private static final TrackedData<Integer> BEAST = DataTracker.registerData(FellBeastWingEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> PART = DataTracker.registerData(FellBeastWingEntity.class, TrackedDataHandlerRegistry.INTEGER);
    // middle of each box when gliding: blocks to the left, up and forward
    private static final Vec3d[] PARTS = {new Vec3d(2.8, 3.2, 1.0), new Vec3d(-2.8, 3.2, 1.0), new Vec3d(6.6, 4.2, 1.7), new Vec3d(-6.6, 4.2, 1.7)};
    private static final float DAMAGE = 1.5F;
    private static final double FOLDED = 0.4;

    public FellBeastWingEntity(EntityType<? extends FellBeastWingEntity> type, World world) {
        super(type, world);
        this.noClip = true;
    }

    static List<FellBeastWingEntity> spawnAll(FellBeastEntity beast, ServerWorld world) {
        List<FellBeastWingEntity> wings = new ArrayList<>();
        for (int part = 0; part < PARTS.length; part++) {
            FellBeastWingEntity wing = new FellBeastWingEntity(EntitiesME.FELL_BEAST_WING, world);
            wing.dataTracker.set(BEAST, beast.getId());
            wing.dataTracker.set(PART, part);
            wing.follow(beast);
            world.spawnEntity(wing);
            wings.add(wing);
        }
        return wings;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(BEAST, 0);
        builder.add(PART, 0);
    }

    private FellBeastEntity getBeast() {
        return this.getEntityWorld().getEntityById(this.dataTracker.get(BEAST)) instanceof FellBeastEntity beast ? beast : null;
    }

    @Override
    public void tick() {
        FellBeastEntity beast = this.getBeast();
        if (beast != null && beast.isAlive() && beast.isFlying()) this.follow(beast);
        else if (!this.getEntityWorld().isClient()) this.discard();
    }

    void follow(FellBeastEntity beast) {
        Vec3d part = PARTS[this.dataTracker.get(PART)];
        if (beast.isPlunging()) part = part.multiply(FOLDED, 1.0, 1.0);
        Vec3d offset = part.rotateY(-beast.getYaw() * MathHelper.RADIANS_PER_DEGREE);
        this.setPosition(beast.getEntityPos().add(offset).subtract(0.0, this.getHeight() / 2.0, 0.0));
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        FellBeastEntity beast = this.getBeast();
        return beast != null && beast.damage(world, source, amount * DAMAGE);
    }

    @Override
    public boolean canHit() {
        return true;
    }

    @Override
    public boolean isPartOf(Entity entity) {
        return this == entity || this.getBeast() == entity;
    }

    // so its rider can't hit it
    @Override
    public Entity getRootVehicle() {
        FellBeastEntity beast = this.getBeast();
        return beast != null ? beast.getRootVehicle() : this;
    }

    @Override
    protected void readCustomData(ReadView view) {
    }

    @Override
    protected void writeCustomData(WriteView view) {
    }
}
