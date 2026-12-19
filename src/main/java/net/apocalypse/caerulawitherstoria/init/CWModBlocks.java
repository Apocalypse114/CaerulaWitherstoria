
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.apocalypse.caerulawitherstoria.init;

import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.block.DuplicatedRedstoniumBlock;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.apocalypse.caerulawitherstoria.block.ProtocalNetherseaBlock;

public class CWModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, CaerulaWitherstoriaMod.MODID);
	public static final RegistryObject<Block> PROTOCAL_NETHERSEA = REGISTRY.register("protocal_nethersea", ProtocalNetherseaBlock::new);
	public static final RegistryObject<Block> DUPLICATED_REDSTONIUM_BLOCK = REGISTRY.register("duplicated_redstonium_block", DuplicatedRedstoniumBlock::new);
}
