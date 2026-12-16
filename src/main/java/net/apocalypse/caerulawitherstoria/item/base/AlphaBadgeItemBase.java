package net.apocalypse.caerulawitherstoria.item.base;

import com.mojang.blaze3d.vertex.PoseStack;
import net.apocalypse.caerulawitherstoria.CaerulaWitherstoriaMod;
import net.apocalypse.caerulawitherstoria.client.CWRenderUtil;
import net.apocalypse.caerulawitherstoria.client.GlitchNoise;
import net.apocalypse.caerulawitherstoria.entity.base.IAlphaInquisition;
import net.apocalypse.caerulawitherstoria.util.Tools;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;
import java.util.function.Supplier;

public abstract class AlphaBadgeItemBase extends Item {
    public final Supplier<EntityType<? extends TamableAnimal>> type;
    public final int level;
    public AlphaBadgeItemBase(Supplier<EntityType<? extends TamableAnimal>> target, int level) {
        super(new Properties().rarity(level <= 1? Rarity.UNCOMMON: Rarity.RARE));
        this.type = target;
        this.level = level;
    }
    public boolean canEquipOn(LivingEntity living){
        return living.getType() == type.get();
    }
    public int getLevel(){return level;}

    @Override
    public InteractionResult interactLivingEntity(ItemStack pStack,
                                                  Player pPlayer, LivingEntity target,
                                                  InteractionHand pUsedHand) {
        ItemStack stack = pPlayer.getItemInHand(pUsedHand);
        if (target instanceof IAlphaInquisition alphaInquisition && canEquipOn(target)){
            int l = alphaInquisition.caerulaWitherstoria$getAlphaBadgeLevel();
            if (l < getLevel()){
                if (l < getLevel() - 1){
                    pPlayer.displayClientMessage(Component.translatable("item.caerula_witherstoria.badge_need_1"), true);
                    return super.interactLivingEntity(pStack, pPlayer, target, pUsedHand);
                }
                alphaInquisition.caerulaWitherstoria$setAlphaBadgeLevel(getLevel());
                stack.shrink(1);
                Tools.playSound(pPlayer, SoundEvents.ARMOR_EQUIP_NETHERITE, SoundSource.PLAYERS, 1, 1, 0.1f);
                return InteractionResult.sidedSuccess(pPlayer.level().isClientSide);
            }
        }
        return super.interactLivingEntity(pStack, pPlayer, target, pUsedHand);
    }

    public static void fastPutDesc(int level, String id, List<Component> list){
        list.add(Component.translatable("item.caerula_witherstoria."+id+"_alpha_badge.say")
                .withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
        list.add(Component.translatable("item.caerula_witherstoria.badge_effect")
                .withStyle(ChatFormatting.BLUE));
        if (level <= 1){
            list.add(Component.translatable("item.caerula_witherstoria.badge_general.1").withStyle(ChatFormatting.GRAY));
        } else {
            list.add(Component.translatable("item.caerula_witherstoria.badge_general.2").withStyle(ChatFormatting.GRAY));
        }
    }

    public static Component desc(int level, String id, int count){
        String key = "item.caerula_witherstoria."+id+"_alpha_badge.desc"+level;
        if (count > 0) key += "."+count;
        return Component.translatable(key).withStyle(ChatFormatting.GRAY);
    }

    public static Component shiftDesc(){
        return Component.translatable("item.caerula_witherstoria.badge_hidden").withStyle(ChatFormatting.GRAY);
    }

    public static Component entityDesc(EntityType<?> type, int level){
        if (level <= 1) return Component.translatable("item.caerula_witherstoria.badge_util", type.getDescription())
                .withStyle(ChatFormatting.GREEN);
        return Component.translatable("item.caerula_witherstoria.badge_upgrade", type.getDescription())
                .withStyle(ChatFormatting.GREEN);
    }

    public abstract int shadowColor();

    public static final ResourceLocation loc = CaerulaWitherstoriaMod.modGuiTexture("alpha_badge_shadow");
    public static final double r = 0.5;

    @OnlyIn(Dist.CLIENT)
    public static void renderShadow(PoseStack poseStack, MultiBufferSource bufferSource, int level, int color, float deg){
        int[] colors = CWRenderUtil.hexToRgb(color);
        float rad = deg * Mth.DEG_TO_RAD;
        GlitchNoise.updateGlitchTexture(GlitchNoise.BADGE, 255, 255, 255, GlitchNoise.random.nextLong());
        CWRenderUtil.renderForwardQuad(poseStack, bufferSource, loc, (float) r, (float) r,
                colors[0], colors[1], colors[2], 253,
                r * Mth.sin(rad) - 0,r * Mth.cos(rad) - 0.5*r, -0.625 * Mth.sin(rad));
        if (level > 1){
            rad -= 45 * Mth.DEG_TO_RAD;
            CWRenderUtil.renderForwardQuad(poseStack, bufferSource, loc, (float) r*0.8f, (float) r*0.8f,
                    colors[0], colors[1], colors[2], 192,
                    r * Mth.sin(rad),r * Mth.cos(rad)- 0.5*r, -0.625 * Mth.sin(rad));
            rad -= 45 * Mth.DEG_TO_RAD;
            CWRenderUtil.renderForwardQuad(poseStack, bufferSource, loc, (float) r*0.5f, (float) r*0.5f,
                    colors[0], colors[1], colors[2], 127,
                    r * Mth.sin(rad),r * Mth.cos(rad)- 0.5*r, -0.625 * Mth.sin(rad));
        }
    }
}
