package fr.dev1lroot.mcmods.pupcraft.content.entity;

import fr.dev1lroot.mcmods.pupcraft.content.HighChair;
import fr.dev1lroot.mcmods.pupcraft.content.block.HighChairBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Invisible, invulnerable seat that holds the rider on a high chair block. */
public class HighChairSeatEntity extends Entity {
    private BlockPos chairPos = BlockPos.ZERO;

    public HighChairSeatEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public HighChairSeatEntity(Level level, BlockPos pos) {
        this(HighChair.SEAT.get(), level);
        this.chairPos = pos;
        // adjust 0.45 if the rider sits too high or low on the model
        this.setPos(pos.getX() + 0.5, pos.getY() + 0.45, pos.getZ() + 0.5);
    }

    public BlockPos getChairPos() { return chairPos; }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) return;
        if (getPassengers().isEmpty() || !(level().getBlockState(chairPos).getBlock() instanceof HighChairBlock)) {
            discard();
        }
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override protected void readAdditionalSaveData(ValueInput in) {
        chairPos = new BlockPos(in.getIntOr("cx", 0), in.getIntOr("cy", 0), in.getIntOr("cz", 0));
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        out.putInt("cx", chairPos.getX());
        out.putInt("cy", chairPos.getY());
        out.putInt("cz", chairPos.getZ());
    }

    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) { return false; }
    @Override public boolean isPickable() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean isNoGravity() { return true; }
    @Override protected boolean canAddPassenger(Entity passenger) { return getPassengers().isEmpty(); }
}
