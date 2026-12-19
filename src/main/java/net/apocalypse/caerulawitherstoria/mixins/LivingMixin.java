package net.apocalypse.caerulawitherstoria.mixins;

import net.apocalypse.caerulawitherstoria.entity.base.IVioletProtection;
import net.apocalypse.caerulawitherstoria.entity.base.ReinforcedMob;
import net.apocalypse.caerulawitherstoria.init.CWModEffects;
import net.mcreator.caerulaarbor.entity.IreneEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntity.class, priority = -65536)
public class LivingMixin implements IVioletProtection {
    @Inject(
            method = "getMaxHealth",
            at = @At("HEAD"),
            cancellable = true)
    private void getMaxHealth(CallbackInfoReturnable<Float> cir){
        LivingEntity me = (LivingEntity) (Object) this;
        if (me instanceof ReinforcedMob mob){
            cir.setReturnValue(mob.getMaxDura());
        }
    }

    @Unique
    private static final EntityDataAccessor<Integer> last_violet_prot_time = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.INT);

    @ModifyVariable(
            method = "actuallyHurt",
            at = @At("HEAD"),
            index = 2,
            argsOnly = true)
    private float violetProt(float value){
        LivingEntity me = (LivingEntity) (Object) this;
        if (me.hasEffect(CWModEffects.VIOLET_PROTECTION.get())){
            MobEffectInstance instance = me.getEffect(CWModEffects.VIOLET_PROTECTION.get());
            if (instance != null){
                int l = instance.getAmplifier();
                int len = (l + 1) * 10;
                int last_t = me.getEntityData().get(last_violet_prot_time);
                if (last_t > me.tickCount) last_t = -999;
                if (last_t + len <= me.tickCount){
                    me.getEntityData().set(last_violet_prot_time, me.tickCount);
                } else {
                    return value * 0.05f;
                }
            }
        }
        return value;
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineViolet(CallbackInfo ci){
        ((LivingEntity)(Object)this).getEntityData().define(last_violet_prot_time, -999);
    }

    @Override
    public float caWitherstoria$protProgress(float partialTick) {
        LivingEntity me = (LivingEntity) (Object) this;
        float curTime = Mth.clamp(me.tickCount + partialTick - me.getEntityData().get(last_violet_prot_time), 0, 10);
        float fullTime = 10;
        curTime /= fullTime;
        return 1 - curTime * curTime;
    }
}
