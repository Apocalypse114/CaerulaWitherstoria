package net.apocalypse.caerulawitherstoria.events;

import net.apocalypse.caerulawitherstoria.compat.CATags;
import net.apocalypse.caerulawitherstoria.compat.CuriosCompatUtil;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaCarmen;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.init.CWModEffects;
import net.apocalypse.caerulawitherstoria.init.CWModItems;
import net.apocalypse.caerulawitherstoria.item.SuperRedstoniumSetItem;
import net.apocalypse.caerulawitherstoria.util.DamageUtil;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.CaerulaUtil;
import net.mcreator.caerulaarbor.entity.*;
import net.mcreator.caerulaarbor.init.CaerulaArborModItems;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.mcreator.caerulaarbor.init.CaerulaArborModParticleTypes;
import net.mcreator.caerulaarbor.item.PersonnelTransporterItem;
import net.mcreator.caerulaarbor.procedures.IsValidEnemyForIreneProcedure;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber
public class LivingEvents {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onAttack(LivingAttackEvent event){
        if (event.getAmount() < 1 && SuperRedstoniumSetItem.isFullSuit(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void initialHurt(LivingHurtEvent event){
        DamageSource source = event.getSource();
        LivingEntity living = event.getEntity();
        if (source.getEntity() instanceof IAlphaInquisition alphaInquisition) {
            if (source.getEntity() instanceof IreneEntity) {
                handleIreneAttack(alphaInquisition, living);
            } else if (source.getEntity() instanceof TyphoeusEntity) {
                handleTypheousAttack(alphaInquisition, living, event);
            } else if (source.getEntity() instanceof IshmaelEntity ishmaelEntity){
                handleIshmaelAttack(ishmaelEntity, alphaInquisition, living, event.getSource(), event.getAmount());
            }
        }
        handleFragility(living, source, event);
    }

    @SubscribeEvent
    public static void finalHurt(LivingDamageEvent event){
        DamageSource source = event.getSource();
        LivingEntity living = event.getEntity();
        if (source.getEntity() instanceof Player player){
            handleFinalHurtByPlayer(source, player, event, living);
        } else if (source.getEntity() instanceof SaintCarmenEntity saintCarmenEntity){
            handleCarmenHurt(saintCarmenEntity);
        }
        if (SuperRedstoniumSetItem.isFullSuit(living)){
            event.setAmount(Math.min(event.getAmount(), living.hurtTime > 0? 0.01f: 1));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event){
        if (event.isCanceled()) return;;
        DamageSource source = event.getSource();
        LivingEntity living = event.getEntity();
        if (living instanceof Animal tamableAnimal && living.getType().is(CATags.INQUISITION)){
            handleInquisitionDeath(tamableAnimal);
        }
    }

    private static void handleFinalHurtByPlayer(DamageSource source, Player player, LivingDamageEvent event, LivingEntity living){
        if (DamageUtil.isCAMagic(source) && CuriosCompatUtil.hasCurio(player, CaerulaArborModItems.MOIST_DRAGON_HEART.get())){
            event.setAmount(event.getAmount() * 1.2f);
        }
        if (CuriosCompatUtil.hasCurio(player, CaerulaArborModItems.MOIST_STAR.get())){
            CaerulaUtil.dealSanityInjury(living, event.getAmount() * 10);
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1));
        }
    }
    private static void handleInquisitionDeath(Animal entity){
        if (!entity.level().getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) return;
        if (entity instanceof IAlphaInquisition alphaInquisition){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0){
                entity.spawnAtLocation(CWModItems.ALPHA_BADGE_BLANK.get());
                if (l > 1) entity.spawnAtLocation(CWModItems.ALPHA_BADGE_UPGRADE.get());
                if (entity.level() instanceof ServerLevel serverLevel)
                    serverLevel.sendParticles(ParticleTypes.CLOUD, entity.getX(), entity.getY() + 0.75, entity.getZ(),
                            32, 0.75, 0.75, 0.75, 0.1);
                if (entity instanceof TamableAnimal tamableAnimal)
                    SkadiEntity.generateTransporter(tamableAnimal, l == 1 ? 65*20: 50*20);
                else generateTransporterNonOwner(entity,  l == 1 ? 75*20: 68*20);
            }
        }
    }
    private static void handleFragility(LivingEntity living, DamageSource source, LivingHurtEvent event){
        if (living.hasEffect(CWModEffects.PHYSICAL_FRAGILITY.get()) && DamageUtil.isCAPhysical(source)){
            MobEffectInstance instance = living.getEffect(CWModEffects.PHYSICAL_FRAGILITY.get());
            if (instance != null){
                int amplifier = instance.getAmplifier() + 1;
                event.setAmount(event.getAmount() * (1 + amplifier * 0.1f));
            }
        }
        if (living.hasEffect(CWModEffects.MAGICAL_FRAGILITY.get()) && DamageUtil.isCAMagic(source)){
            MobEffectInstance instance = living.getEffect(CWModEffects.MAGICAL_FRAGILITY.get());
            if (instance != null){
                int amplifier = instance.getAmplifier() + 1;
                event.setAmount(event.getAmount() * (1 + amplifier * 0.08f));
            }
        }
    }

    private static void handleIreneAttack(IAlphaInquisition alphaInquisition, LivingEntity victim){
        int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
        if (l > 0 && (victim.hasEffect(CaerulaArborModMobEffects.MUTE.get()) || victim.hasEffect(MobEffects.SLOW_FALLING))){
            int dura = l == 1? 5: 8;
            int amplifier = l == 1? 7: 14;
            victim.addEffect(new MobEffectInstance(CWModEffects.PHYSICAL_FRAGILITY.get(), dura * 20, amplifier - 1, false, false));
        }
    }
    private static void handleTypheousAttack(IAlphaInquisition alphaInquisition, LivingEntity victim, LivingHurtEvent event){
        int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
        double resis = InquisitionAlphaBadgeUtil.getKnockbackResis(victim);
        if (l > 0 && resis > 0){
            float maxAddition = l == 1? 0.6f: 1f;
            maxAddition *= (float) Mth.clamp(resis, 0, 1);
            event.setAmount(event.getAmount() * (1 + maxAddition));
        }
    }

    private static void handleIshmaelAttack(TamableAnimal animal, IAlphaInquisition alphaInquisition, LivingEntity victim,
                                            DamageSource source,  float amount){
        int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
        if (source.is(CATags.ISHMAEL_MAGIC) && l > 1 && animal.level() instanceof ServerLevel serverLevel){
            List<LivingEntity> list = serverLevel.getEntitiesOfClass(LivingEntity.class,
                    new AABB(victim.position(), victim.position()).inflate(2.8),
                    living -> !living.is(victim) && IsValidEnemyForIreneProcedure.execute(living, animal));
            final float reducedAmount = amount * 0.9f;
            list.forEach(living -> {
                living.invulnerableTime = 0;
                living.hurt(animal.level().damageSources().indirectMagic(animal, victim), reducedAmount);
            });
            double x = victim.getX(), y = victim.getY(), z = victim.getZ();
            for (int i=0; i< 90; i++) {
                serverLevel.sendParticles(CaerulaArborModParticleTypes.PURPLE_FLAME.get(),
                        x + 2.8 * Mth.sin(i * 4 * Mth.DEG_TO_RAD), y + 0.1,
                        z + 2.8 * Mth.cos(i * 4 * Mth.DEG_TO_RAD),
                        1, 0, 0, 0, 0.1);
            }
        }
    }
    private static void handleCarmenHurt(SaintCarmenEntity carmen){
        if (carmen instanceof IAlphaCarmen alphaInquisition){
            int l = alphaInquisition.caWitherstoria$getAlphaBadgeLevel();
            if (l > 0){
                int c = alphaInquisition.caWitherstoria$getAmmoCooldown();
                if (c > 0) alphaInquisition.caWitherstoria$setAmmoCooldown(c - (l == 1? 2: 10));
            }
        }
    }
    private static void generateTransporterNonOwner(Animal hunter, int t) {
        Level var3 = hunter.level();
        ItemStack transporter = PersonnelTransporterItem.initTransient(hunter, t);
        if (!transporter.isEmpty()) {
            hunter.spawnAtLocation(transporter);
        }
    }
}
