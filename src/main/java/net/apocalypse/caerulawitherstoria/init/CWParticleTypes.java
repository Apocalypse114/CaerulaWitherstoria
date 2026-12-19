package net.apocalypse.caerulawitherstoria.init;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.particles.MagicalFragilityParticle;
import net.apocalypse.caerulawitherstoria.particles.PhysicalFragilityParticle;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CWParticleTypes {
    public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, CaerulaWitherstoriaMod.MODID);
    public static final RegistryObject<SimpleParticleType> PHYSICAL_FRAGILITY = simple("physical_fragility");
    public static final RegistryObject<SimpleParticleType> MAGICAL_FRAGILITY = simple("magical_fragility");

    private static RegistryObject<SimpleParticleType> simple(String name){
        return REGISTRY.register(name, ()->new SimpleParticleType(false));
    }

    @Mod.EventBusSubscriber(
            bus = Mod.EventBusSubscriber.Bus.MOD,
            value = {Dist.CLIENT}
    )
    public static class Particles{
        @SubscribeEvent
        public static void registerParticles(RegisterParticleProvidersEvent event){
            event.registerSpriteSet(PHYSICAL_FRAGILITY.get(), PhysicalFragilityParticle::provide);
            event.registerSpriteSet(MAGICAL_FRAGILITY.get(), MagicalFragilityParticle::provide);
        }
    }
}
