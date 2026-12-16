package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.entity.IreneEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.TamableAnimal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IreneEntity.class)
public class IreneMixin implements IAlphaInquisition {
    @Unique
    private static final EntityDataAccessor<Integer> caerulaWitherstoria$BADGE = SynchedEntityData.defineId(IreneEntity.class, EntityDataSerializers.INT);
    @Unique
    private int caerulaWitherstoria$jumpLock = 0;

    @Override
    public int caerulaWitherstoria$getAlphaBadgeLevel() {
        return ((IreneEntity)(Object)this).getEntityData().get(caerulaWitherstoria$BADGE);
    }
    @Override
    public void caerulaWitherstoria$setAlphaBadgeLevel(int l) {
        ((IreneEntity)(Object)this).getEntityData().set(caerulaWitherstoria$BADGE, l);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void saveBadge(CompoundTag compound, CallbackInfo ci){
        compound.putInt("AlphaBadge",caerulaWitherstoria$getAlphaBadgeLevel());
        compound.putInt("JumpLock", caerulaWitherstoria$jumpLock);
    }
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readBadge(CompoundTag compound, CallbackInfo ci){
        caerulaWitherstoria$setAlphaBadgeLevel(compound.getInt("AlphaBadge"));
        caerulaWitherstoria$jumpLock = compound.getInt("JumpLock");
    }
    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineBadge(CallbackInfo ci){
        ((IreneEntity)(Object)this).getEntityData().define(caerulaWitherstoria$BADGE, 0);
    }
    @Inject(method = "baseTick", at = @At("HEAD"))
    private void badgeTick(CallbackInfo ci){
        IreneEntity irene = ((IreneEntity)(Object)this);
        InquisitionAlphaBadgeUtil.badgeTick(irene, this);
        if (caerulaWitherstoria$getAlphaBadgeLevel() > 1) {
            int skillP2 = irene.getEntityData().get(IreneEntity.DATA_skillp2);
            if (skillP2 <= 1 && caerulaWitherstoria$jumpLock == 2) caerulaWitherstoria$jumpLock = 1;
            if (skillP2 >= 16 && caerulaWitherstoria$jumpLock == 1) caerulaWitherstoria$jumpLock = 0;
            if (irene.tickCount % 5 == 0 && caerulaWitherstoria$jumpLock <= 0) {
                TamableAnimal fellowInDanger = InquisitionAlphaBadgeUtil.getIreneFellowInDanger(irene);
                if (fellowInDanger != null) {
                    irene.teleportTo(fellowInDanger.getX(), fellowInDanger.getY(), fellowInDanger.getZ());
                    irene.getEntityData().set(IreneEntity.DATA_skillp2, 99);
                    caerulaWitherstoria$jumpLock = 2;
                }
            }
        }
    }
}
