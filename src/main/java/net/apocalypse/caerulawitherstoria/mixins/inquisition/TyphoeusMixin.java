package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.entity.non_living.TyphoeusAlphaSignEntity;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.LargeArrowEntity;
import net.mcreator.caerulaarbor.entity.TyphoeusEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.UUID;

@Mixin(TyphoeusEntity.class)
public class TyphoeusMixin implements IAlphaInquisition {
    @Unique
    private static final EntityDataAccessor<Integer> caerulaWitherstoria$BADGE = SynchedEntityData.defineId(TyphoeusEntity.class, EntityDataSerializers.INT);
    @Unique
    private UUID caerulaWitherstoria$lockedEntityUUID = null;

    @Override
    public int caWitherstoria$getAlphaBadgeLevel() {
        return ((TyphoeusEntity)(Object)this).getEntityData().get(caerulaWitherstoria$BADGE);
    }
    @Override
    public void caWitherstoria$setAlphaBadgeLevel(int l) {
        ((TyphoeusEntity)(Object)this).getEntityData().set(caerulaWitherstoria$BADGE, l);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void saveBadge(CompoundTag compound, CallbackInfo ci){
        compound.putInt("AlphaBadge", caWitherstoria$getAlphaBadgeLevel());
        compound.putUUID("lockedEntity", caerulaWitherstoria$lockedEntityUUID);
    }
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readBadge(CompoundTag compound, CallbackInfo ci){
        caWitherstoria$setAlphaBadgeLevel(compound.getInt("AlphaBadge"));
        if (compound.contains("lockedEntity")) caerulaWitherstoria$lockedEntityUUID = compound.getUUID("lockedEntity");
    }
    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineBadge(CallbackInfo ci){
        ((TyphoeusEntity)(Object)this).getEntityData().define(caerulaWitherstoria$BADGE, 0);
    }
    @Inject(method = "baseTick", at = @At("HEAD"))
    private void badgeTick(CallbackInfo ci){
        TyphoeusEntity typhoeus = (TyphoeusEntity)(Object)this;
        InquisitionAlphaBadgeUtil.badgeTick(typhoeus, this);
        LivingEntity target = typhoeus.getTarget();
        if (typhoeus.level() instanceof ServerLevel serverLevel) {
            List<LargeArrowEntity> arrows = serverLevel.getEntitiesOfClass(LargeArrowEntity.class,
                    new AABB(typhoeus.position().add(1,2,1), typhoeus.position().add(-1, 0, -1)),
                    largeArrowEntity -> largeArrowEntity.tickCount > 20);
            arrows.forEach(arrow -> {
                if (arrow.getOwner() != null && arrow.getOwner().is(typhoeus)) arrow.discard();
            });
            if (target != null && target.isAlive()
                    && typhoeus.tickCount % 5 == 0 && caWitherstoria$getAlphaBadgeLevel() > 1) {
                if (caerulaWitherstoria$lockedEntityUUID == null) {
                    LivingEntity locked = InquisitionAlphaBadgeUtil.getTyphoeusLockTarget(typhoeus);
                    if (locked != null) {
                        caerulaWitherstoria$lockedEntityUUID = locked.getUUID();
                        TyphoeusAlphaSignEntity.createSign(typhoeus, locked);
                    }
                } else {
                    Entity locked = serverLevel.getEntity(caerulaWitherstoria$lockedEntityUUID);
                    if (locked == null || locked.isRemoved()) caerulaWitherstoria$lockedEntityUUID = null;
                }
            }
        }
    }
}
