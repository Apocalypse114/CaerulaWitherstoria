package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.IshmaelEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IshmaelEntity.class)
public abstract class IshmaelMixin implements IAlphaInquisition {
    @Shadow public abstract boolean isFood(ItemStack stack);

    @Unique
    private static final EntityDataAccessor<Integer> caerulaWitherstoria$BADGE = SynchedEntityData.defineId(IshmaelEntity.class, EntityDataSerializers.INT);

    @Override
    public int caWitherstoria$getAlphaBadgeLevel() {
        return ((IshmaelEntity)(Object)this).getEntityData().get(caerulaWitherstoria$BADGE);
    }
    @Override
    public void caWitherstoria$setAlphaBadgeLevel(int l) {
        ((IshmaelEntity)(Object)this).getEntityData().set(caerulaWitherstoria$BADGE, l);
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
        ((IshmaelEntity)(Object)this).getEntityData().define(caerulaWitherstoria$BADGE, 0);
    }
    @Inject(method = "baseTick", at = @At("HEAD"))
    private void badgeTick(CallbackInfo ci){
        IshmaelEntity me = (IshmaelEntity)(Object)this;
        InquisitionAlphaBadgeUtil.badgeTick(me, this);
        int l = caWitherstoria$getAlphaBadgeLevel();
        if (l > 1) InquisitionAlphaBadgeUtil.handleIshmaelModifier(me);
    }
}
