package net.apocalypse.caerulawitherstoria.events;

import net.apocalypse.caerulawitherstoria.compat.CATags;
import net.apocalypse.caerulawitherstoria.compat.CuriosCompatUtil;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.init.CWModEffects;
import net.apocalypse.caerulawitherstoria.init.CWModItems;
import net.apocalypse.caerulawitherstoria.item.SuperRedstoniumSetItem;
import net.apocalypse.caerulawitherstoria.util.DamageUtil;
import net.apocalypse.caerulawitherstoria.util.InquisitionAlphaBadgeUtil;
import net.mcreator.caerulaarbor.CaerulaUtil;
import net.mcreator.caerulaarbor.entity.IreneEntity;
import net.mcreator.caerulaarbor.entity.SkadiEntity;
import net.mcreator.caerulaarbor.entity.TyphoeusEntity;
import net.mcreator.caerulaarbor.init.CaerulaArborModItems;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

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
            }
        }
        handlePhysicalFragility(living, source, event);
    }

    @SubscribeEvent
    public static void finalHurt(LivingDamageEvent event){
        DamageSource source = event.getSource();
        LivingEntity living = event.getEntity();
        if (source.getEntity() instanceof Player player){
            handleFinalHurtByPlayer(source, player, event, living);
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
        if (living instanceof TamableAnimal tamableAnimal && living.getType().is(CATags.INQUISITION)){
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
    private static void handleInquisitionDeath(TamableAnimal entity){
        if (entity instanceof IAlphaInquisition alphaInquisition){
            int l = alphaInquisition.caerulaWitherstoria$getAlphaBadgeLevel();
            if (l > 0){
                SkadiEntity.generateTransporter(entity, l == 1 ? 65*20: 50*20);
                entity.spawnAtLocation(CWModItems.ALPHA_BADGE_BLANK.get());
                if (l > 1) entity.spawnAtLocation(CWModItems.ALPHA_BADGE_UPGRADE.get());
            }
        }
    }
    private static void handlePhysicalFragility(LivingEntity living, DamageSource source, LivingHurtEvent event){
        if (living.hasEffect(CWModEffects.PHYSICAL_FRAGILITY.get()) && DamageUtil.isCAPhysical(source)){
            MobEffectInstance instance = living.getEffect(CWModEffects.PHYSICAL_FRAGILITY.get());
            if (instance != null){
                int amplifier = instance.getAmplifier() + 1;
                event.setAmount(event.getAmount() * (1 + amplifier * 0.1f));
            }
        }
    }

    private static void handleIreneAttack(IAlphaInquisition alphaInquisition, LivingEntity victim){
        int l = alphaInquisition.caerulaWitherstoria$getAlphaBadgeLevel();
        if (l > 0 && (victim.hasEffect(CaerulaArborModMobEffects.MUTE.get()) || victim.hasEffect(MobEffects.SLOW_FALLING))){
            int dura = l == 1? 5: 8;
            int amplifier = l == 1? 7: 14;
            victim.addEffect(new MobEffectInstance(CWModEffects.PHYSICAL_FRAGILITY.get(), dura * 20, amplifier - 1, false, false));
        }
    }
    private static void handleTypheousAttack(IAlphaInquisition alphaInquisition, LivingEntity victim, LivingHurtEvent event){
        int l = alphaInquisition.caerulaWitherstoria$getAlphaBadgeLevel();
        double resis = InquisitionAlphaBadgeUtil.getKnockbackResis(victim);
        if (l > 0 && resis > 0){
            float maxAddition = l == 1? 0.6f: 1f;
            maxAddition *= (float) Mth.clamp(resis, 0, 1);
            event.setAmount(event.getAmount() * (1 + maxAddition));
        }
    }
}
