package net.apocalypse.caerulawitherstoria.util;

import com.mojang.blaze3d.vertex.PoseStack;
import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.compat.CATags;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.init.CWModEffects;
import net.mcreator.caerulaarbor.CARenderUtil;
import net.mcreator.caerulaarbor.entity.IreneEntity;
import net.mcreator.caerulaarbor.entity.IshmaelEntity;
import net.mcreator.caerulaarbor.entity.TyphoeusEntity;
import net.mcreator.caerulaarbor.init.CaerulaArborModAttributes;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.mcreator.caerulaarbor.init.CaerulaArborModParticleTypes;
import net.mcreator.caerulaarbor.procedures.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class InquisitionAlphaBadgeUtil {
    public static final ResourceLocation badge_1 = CaerulaWitherstoriaMod.modGuiTexture("alpha_badge");
    public static final ResourceLocation badge_2 = CaerulaWitherstoriaMod.modGuiTexture("alpha_badge_2");

    private static final float delta = 30f * Mth.DEG_TO_RAD;

    public static void renderBadge(PoseStack poseStack, MultiBufferSource bufferSource, LivingEntity living, int level, float partialTick){
        float r = (living.tickCount+partialTick) * 6 * Mth.DEG_TO_RAD;
        float halfW = living.getBbWidth() * 0.9f;
        ResourceLocation location = level == 1? badge_1: badge_2;
        CARenderUtil.renderBillboard(poseStack, bufferSource, location, 7, 7,
              halfW * Mth.sin(r)  , 1.33f, halfW * Mth.cos(r), 1, 0, 0, 7, 7,
                0, LightTexture.FULL_BRIGHT, -0.22f, 0);
        r -= delta;
        CARenderUtil.renderBillboard(poseStack, bufferSource, location, 5, 5,
                halfW * Mth.sin(r)  , 1.27f, halfW * Mth.cos(r), 0.67f, 0, 0, 5, 5,
                0, LightTexture.FULL_BRIGHT, -0.16f, 0);
        r -= delta;
        CARenderUtil.renderBillboard(poseStack, bufferSource, location, 3, 3,
                halfW * Mth.sin(r)  , 1.2f, halfW * Mth.cos(r), 0.33f, 0, 0, 3, 3,
                0, LightTexture.FULL_BRIGHT, -0.1f, 0);
    }

    public static void badgeTick(Animal inquisition, IAlphaInquisition alphaInquisition){
        if (inquisition.tickCount % 5 == 0) {
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l <= 0) {
                handleModifiers1(inquisition, true);
                handleModifiers2(inquisition, true);
            } else if (l == 1) {
                handleModifiers1(inquisition, false);
            } else {
                handleModifiers1(inquisition, true);
                handleModifiers2(inquisition, false);
            }
        }
    }

    @Nullable
    public static TamableAnimal getIreneFellowInDanger(IreneEntity irene){
        if (irene.level() instanceof ServerLevel serverLevel) {
            List<TamableAnimal> list = serverLevel.getEntitiesOfClass(TamableAnimal.class,
                    new AABB(irene.position(), irene.position()).inflate(24),
                    tamableAnimal -> !tamableAnimal.is(irene)
                            && tamableAnimal.getType().is(CATags.INQUISITION)
                            && !IsValidEnemyForIreneProcedure.execute(tamableAnimal, irene))
                    .stream().sorted(Comparator.comparingDouble((tamable)->tamable.distanceToSqr(irene))).toList();
            for (TamableAnimal fellow: list){
                if (fellow.getHealth() < fellow.getMaxHealth() * 0.5f
                        && (IsValidEnemyForIreneProcedure.execute(fellow.getTarget(), irene)
                || IsValidEnemyForIreneProcedure.execute(fellow.getLastHurtByMob(), irene)))
                    return fellow;
            }
        }
        return null;
    }

    @Nullable
    public static LivingEntity getTyphoeusLockTarget(TyphoeusEntity typhoeus){
        if (typhoeus.level() instanceof ServerLevel serverLevel){
            List<LivingEntity> list = serverLevel.getEntitiesOfClass(LivingEntity.class,
                            new AABB(typhoeus.position(), typhoeus.position()).inflate(32),
                            living -> IsValidEnemyForIreneProcedure.execute(living, typhoeus))
                    .stream().sorted(
                            Comparator.comparingDouble(InquisitionAlphaBadgeUtil::getKnockbackResis).reversed()
                                    .thenComparing(living -> living.distanceToSqr(typhoeus))).toList();
            return list.isEmpty()? null: list.get(0);
        }
        return null;
    }

    public static void handleHealerHeal(TamableAnimal healer, LivingEntity obj, float rate){
        obj.addEffect(new MobEffectInstance(CWModEffects.VIOLET_PROTECTION.get(), 80, 0, false, false));
        if (healer.getRandom().nextFloat() < rate){
            AttributeInstance instance = obj.getAttribute(CaerulaArborModAttributes.LAYERED_BARRIER.get());
            if (instance == null) return;
            int max = rate < 0.6f? 2: 3;
            if (instance.getBaseValue() < max) AddLayeredBarrierProcedure.execute(obj, max - 1);
        }
    }
    public static void healerAttack(TamableAnimal healer, LivingEntity obj, float amount){
        if (healer.level() instanceof ServerLevel serverLevel){
            List<LivingEntity> list = serverLevel.getEntitiesOfClass(LivingEntity.class,
                    new AABB(obj.position(), obj.position()).inflate(2),
                    living -> IsValidEnemyForIreneProcedure.execute(living, healer));
            list.forEach(living -> {
                living.invulnerableTime = 0;
                living.hurt(serverLevel.damageSources().indirectMagic(healer, obj), amount);
            });
            double x = obj.getX(), y = obj.getY(), z = obj.getZ();
            for (int i=0; i< 90; i++){
                serverLevel.sendParticles(CaerulaArborModParticleTypes.PURPLE_FLAME.get(),
                        x + 2 * Mth.sin(i * 4 * Mth.DEG_TO_RAD), y,
                        z + 2 * Mth.cos(i * 4 * Mth.DEG_TO_RAD),
                        1, 0, 0, 0, 0.1);
            }
        }
    }

    public static void handleLumenCommonHeal(IAlphaInquisition alphaInquisition, LivingEntity obj, float amount){
        double bar = GetLivingBarrierBarProcedure.execute(obj);
        int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
        if (bar <= 25) AddLivingBarrierProcedure.execute(obj, amount * (l == 1? 0.8: 1.6));
        if (l > 1) obj.addEffect(new MobEffectInstance(CaerulaArborModMobEffects.SANITY_COMPENSORY.get(),
                200, 0, false, false));
    }
    public static void handleLumenSkillHeal(IAlphaInquisition alphaInquisition, LivingEntity obj, float amount){
       handleLumenCommonHeal(alphaInquisition, obj, amount);
       AttributeInstance instance = obj .getAttribute(CaerulaArborModAttributes.SANITY_RATE.get());
       if (instance != null){
           if (instance.getBaseValue() < 1) instance.setBaseValue(1);
       }
    }

    public static double getKnockbackResis(LivingEntity entity){
        AttributeInstance instance = entity.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        return instance == null? -1: instance.getValue();
    }

    public static void handleIshmaelModifier(IshmaelEntity entity){
        handleAttributeModifier(entity, CaerulaArborModAttributes.SANITY_RATE.get(), ishmaelSanityRateModifier, false);
    }

    public static final UUID badge_uuid_1 = UUID.fromString("3b009f60-e661-3e22-bb74-48e815ae0e8e");
    public static final UUID badge_uuid_2 = UUID.fromString("3b009f60-e661-3e22-bb75-48e815ae0e8e");
    public static final UUID ishmael_uuid = UUID.fromString("3b009f60-e661-3e22-bb75-48e815ae0e8c");

    public static final AttributeModifier healthModifier1 = new AttributeModifier(badge_uuid_1, "Badge Modifier",
            0.2, AttributeModifier.Operation.MULTIPLY_BASE);
    public static final AttributeModifier attackModifier1 = new AttributeModifier(badge_uuid_1, "Badge Modifier",
            0.1, AttributeModifier.Operation.MULTIPLY_BASE);
    public static final AttributeModifier defModifier1 = new AttributeModifier(badge_uuid_1, "Badge Modifier",
            2, AttributeModifier.Operation.ADDITION);
    public static final AttributeModifier healthModifier2 = new AttributeModifier(badge_uuid_2, "Badge Modifier",
            0.3, AttributeModifier.Operation.MULTIPLY_BASE);
    public static final AttributeModifier attackModifier2 = new AttributeModifier(badge_uuid_2, "Badge Modifier",
            0.25, AttributeModifier.Operation.MULTIPLY_BASE);
    public static final AttributeModifier defModifier2 = new AttributeModifier(badge_uuid_2, "Badge Modifier",
            4, AttributeModifier.Operation.ADDITION);
    public static final AttributeModifier magicModifier = new AttributeModifier(badge_uuid_2, "Badge Modifier",
            20, AttributeModifier.Operation.ADDITION);
    public static final AttributeModifier sanityResisModifier = new AttributeModifier(badge_uuid_2, "Badge Modifier",
            30, AttributeModifier.Operation.ADDITION);

    public static final AttributeModifier ishmaelSanityRateModifier = new AttributeModifier(ishmael_uuid, "Sanity Rate Modifier",
            10, AttributeModifier.Operation.ADDITION);

    private static void handleAttributeModifier(LivingEntity living, Attribute attribute, AttributeModifier modifier, boolean remove){
        AttributeInstance instance = living.getAttribute(attribute);
        if (instance != null){
            if (remove) instance.removeModifier(modifier);
            else if (!instance.hasModifier(modifier)){
                float perc = 1;
                if (attribute == Attributes.MAX_HEALTH) perc = living.getHealth() / living.getMaxHealth();
                instance.addPermanentModifier(modifier);
                if (attribute == Attributes.MAX_HEALTH) living.setHealth(living.getMaxHealth() * perc);
            }
        }
    }

    private static void handleModifiers1(LivingEntity inquisition, boolean remove){
        handleAttributeModifier(inquisition, Attributes.MAX_HEALTH, healthModifier1, remove);
        handleAttributeModifier(inquisition, Attributes.ATTACK_DAMAGE, attackModifier1, remove);
        handleAttributeModifier(inquisition, Attributes.MAX_HEALTH, healthModifier1, remove);
        handleAttributeModifier(inquisition, CaerulaArborModAttributes.GENERAL_DEFENSE.get(), defModifier1, remove);
    }
    private static void handleModifiers2(LivingEntity inquisition, boolean remove){
        handleAttributeModifier(inquisition, Attributes.MAX_HEALTH, healthModifier2, remove);
        handleAttributeModifier(inquisition, Attributes.ATTACK_DAMAGE, attackModifier2, remove);
        handleAttributeModifier(inquisition, Attributes.MAX_HEALTH, healthModifier2, remove);
        handleAttributeModifier(inquisition, CaerulaArborModAttributes.GENERAL_DEFENSE.get(), defModifier2, remove);
        handleAttributeModifier(inquisition, CaerulaArborModAttributes.MAGIC_RESISTANCE.get(), magicModifier, remove);
        handleAttributeModifier(inquisition, CaerulaArborModAttributes.SANITY_RESISTANCE.get(), sanityResisModifier, remove);
    }
}
