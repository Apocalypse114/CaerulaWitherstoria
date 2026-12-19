package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaCarmen;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.SaintCarmenEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SaintCarmenEntity.class)
public class CarmenMixin implements IAlphaCarmen {
    @Unique
    private static final EntityDataAccessor<Integer> caerulaWitherstoria$BADGE = SynchedEntityData.defineId(SaintCarmenEntity.class, EntityDataSerializers.INT);
    @Unique
    private int caerulaWitherstoria$reviveAmmoCooldown = 100;

    @Override
    public int caWitherstoria$getAlphaBadgeLevel() {
        return ((SaintCarmenEntity)(Object)this).getEntityData().get(caerulaWitherstoria$BADGE);
    }
    @Override
    public void caWitherstoria$setAlphaBadgeLevel(int l) {
        ((SaintCarmenEntity)(Object)this).getEntityData().set(caerulaWitherstoria$BADGE, l);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void saveBadge(CompoundTag compound, CallbackInfo ci){
        compound.putInt("AlphaBadge", caWitherstoria$getAlphaBadgeLevel());
        compound.putInt("reviveCooldown", caerulaWitherstoria$reviveAmmoCooldown);
    }
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readBadge(CompoundTag compound, CallbackInfo ci){
        caWitherstoria$setAlphaBadgeLevel(compound.getInt("AlphaBadge"));
        caerulaWitherstoria$reviveAmmoCooldown = compound.getInt("reviveCooldown");
    }
    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineBadge(CallbackInfo ci){
        ((SaintCarmenEntity)(Object)this).getEntityData().define(caerulaWitherstoria$BADGE, 0);
    }
    @Inject(method = "baseTick", at = @At("HEAD"))
    private void badgeTick(CallbackInfo ci){
        SaintCarmenEntity me = ((SaintCarmenEntity)(Object)this);
        InquisitionAlphaBadgeUtil.badgeTick(me, this);
        int l = caWitherstoria$getAlphaBadgeLevel();
        if (l > 0) {
            if (caerulaWitherstoria$reviveAmmoCooldown > 0) caerulaWitherstoria$reviveAmmoCooldown --;
            else {
                int bullet = me.getEntityData().get(SaintCarmenEntity.DATA_bullet);
                if (bullet < 3){
                    caerulaWitherstoria$reviveAmmoCooldown = 100;
                    me.getEntityData().set(SaintCarmenEntity.DATA_bullet, bullet + 1);
                }
            }
        }
    }

    @Override
    public int caWitherstoria$getAmmoCooldown() {
        return caerulaWitherstoria$reviveAmmoCooldown;
    }

    @Override
    public void caWitherstoria$setAmmoCooldown(int c) {
        caerulaWitherstoria$reviveAmmoCooldown = c;
    }
}
