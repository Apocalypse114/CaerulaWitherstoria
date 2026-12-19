package net.apocalypse.caerulawitherstoria.mixins.inquisition;

import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.mcreator.caerulaarbor.entity.SaintCarmenEntity;
import net.mcreator.caerulaarbor.init.CaerulaArborModAttributes;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.mcreator.caerulaarbor.procedures.AddLivingBarrierProcedure;
import net.mcreator.caerulaarbor.procedures.CarmenShootProcedure;
import net.mcreator.caerulaarbor.procedures.CarmenTeleportProcedure;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CarmenShootProcedure.class)
public class CarmenShootMixin {
    @Inject(method = "execute", at = @At("HEAD"), remap = false)
    private static void carmenShoot(LevelAccessor world, double x, double y, double z, Entity entity, double rate, CallbackInfo ci){
        if (entity instanceof SaintCarmenEntity animal && animal instanceof IAlphaInquisition alphaInquisition){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 1) {
                LivingEntity target = animal.getTarget();
                if (target != null && target.isAlive()){
                    AttributeInstance instance = target.getAttribute(CaerulaArborModAttributes.NUMB.get());
                    if (instance != null){
                        instance.setBaseValue(instance.getBaseValue() + 1);
                    }
                }
            }
        }
    }
}
