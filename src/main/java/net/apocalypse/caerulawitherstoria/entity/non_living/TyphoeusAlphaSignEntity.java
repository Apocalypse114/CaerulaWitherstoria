package net.apocalypse.caerulawitherstoria.entity.non_living;

import net.apocalypse.caerulawitherstoria.compat.CATags;
import net.apocalypse.caerulawitherstoria.init.CWModEntities;
import net.mcreator.caerulaarbor.entity.LargeArrowEntity;
import net.mcreator.caerulaarbor.init.CaerulaArborModEntities;
import net.mcreator.caerulaarbor.init.CaerulaArborModMobEffects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class TyphoeusAlphaSignEntity extends SimpleEntity implements OwnableEntity {
    public TyphoeusAlphaSignEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public UUID ownerUUID = null;
    public UUID lockedUUID = null;
    public int cooldown = 0;
    public int descendingTick = 0;

    public static void createSign(Entity owner, Entity target){
        TyphoeusAlphaSignEntity entity = CWModEntities.TYPHOEUS_ALPHA_SIGN.get().create(owner.level());
        if (entity != null) {
            entity.setOwner(owner);
            entity.lockTo(target);
            owner.level().addFreshEntity(entity);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (lockedUUID == null && this.tickCount > 40) this.discard();
        if (lockedUUID != null && this.level() instanceof ServerLevel serverLevel){
            Entity locked = serverLevel.getEntity(lockedUUID);
            if (locked == null || locked.isRemoved()){
                this.discard();
                return;
            }
            this.moveTo(locked.position());
            if (cooldown>0) cooldown--;
            if (cooldown <= 0 && locked instanceof LivingEntity living && mayDescend(living)){
                descendingTick = 20;
                cooldown = 40;
            }
            if (descendingTick > 0){
                descendingTick --;
                if (descendingTick % 2 == 1) descendArrows(serverLevel, locked);
            }
        }
    }

    private boolean mayDescend(LivingEntity living){
        LivingEntity lastAttacker = living.getLastHurtByMob();
        return living.hurtTime > 0 && lastAttacker != null && lastAttacker.getType().is(CATags.INQUISITION)
                && (living.hasEffect(CaerulaArborModMobEffects.MUTE.get())
                || living.hasEffect(CaerulaArborModMobEffects.TRAPPED.get())
                || living.hasEffect(MobEffects.SLOW_FALLING)
                || living.hasEffect(MobEffects.MOVEMENT_SLOWDOWN)
        );
    }

    private void descendArrows(ServerLevel serverLevel, @Nullable Entity locked){
        double dy = locked == null? 2: locked.getBbHeight();
        LargeArrowEntity arrowEntity = new LargeArrowEntity(CaerulaArborModEntities.LARGE_ARROW.get(), this.level());
        Entity owner = null;
        if (ownerUUID != null){
            owner = serverLevel.getEntity(ownerUUID);
        }
        if (owner != null) arrowEntity.setOwner(owner);
        double damage = owner instanceof LivingEntity living? living.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.6: 11;
        arrowEntity.setBaseDamage(damage);
        arrowEntity.setPos(this.position().add(0,
                dy + this.level().getRandom().nextDouble() * 2 + 4,
                0));
        arrowEntity.shoot(this.level().getRandom().nextDouble() - 0.5,
                -2,
                this.level().getRandom().nextDouble() - 0.5,
                1, 5);
        serverLevel.addFreshEntity(arrowEntity);
    }

    @Override
    public @Nullable UUID getOwnerUUID() {
        return ownerUUID;
    }

    public void setOwner(Entity owner){
        ownerUUID = owner.getUUID();
    }
    public void lockTo(Entity target){
        lockedUUID = target.getUUID();
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        if (pCompound.contains("owner")) ownerUUID = pCompound.getUUID("owner");
        if (pCompound.contains("target")) lockedUUID = pCompound.getUUID("target");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putUUID("owner", ownerUUID);
        pCompound.putUUID("target", lockedUUID);
    }
}
