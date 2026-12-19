package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.TribunalHealerEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TribunalHealerEntity.class)
public class HealerMixin implements IAlphaInquisition {
    @Unique
    private static final EntityDataAccessor<Integer> caerulaWitherstoria$BADGE = SynchedEntityData.defineId(TribunalHealerEntity.class, EntityDataSerializers.INT);

    @Override
    public int caWitherstoria$getAlphaBadgeLevel() {
        return ((TribunalHealerEntity)(Object)this).getEntityData().get(caerulaWitherstoria$BADGE);
    }
    @Override
    public void caWitherstoria$setAlphaBadgeLevel(int l) {
        ((TribunalHealerEntity)(Object)this).getEntityData().set(caerulaWitherstoria$BADGE, l);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void saveBadge(CompoundTag compound, CallbackInfo ci){
        compound.putInt("AlphaBadge", caWitherstoria$getAlphaBadgeLevel());
    }
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readBadge(CompoundTag compound, CallbackInfo ci){
        caWitherstoria$setAlphaBadgeLevel(compound.getInt("AlphaBadge"));
    }
    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineBadge(CallbackInfo ci){
        ((TribunalHealerEntity)(Object)this).getEntityData().define(caerulaWitherstoria$BADGE, 0);
    }
    @Inject(method = "baseTick", at = @At("HEAD"))
    private void badgeTick(CallbackInfo ci){
        TribunalHealerEntity healer = ((TribunalHealerEntity)(Object)this);
        InquisitionAlphaBadgeUtil.badgeTick(healer, this);

    }
}
