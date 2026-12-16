package net.apocalypse.caerulawitherstoria.item;

import net.apocalypse.caerulawitherstoria.util.DamageUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AlphaBadgeUpgradeItem extends Item {
    public AlphaBadgeUpgradeItem() {
        super(new Properties().stacksTo(1).rarity(Rarity.UNCOMMON).fireResistant());
    }

    public static final String TAG_GLOW = "glow";
    public static final String TAG_EXP = "gathered_exp";

    public static boolean glowing(ItemStack stack){
        return stack.getOrCreateTag().getBoolean(TAG_GLOW);
    }
    public static void setGlowing(ItemStack stack, boolean glowing){
        stack.getOrCreateTag().putBoolean(TAG_GLOW, glowing);
    }
    public static int getGatheredExp(ItemStack stack){
        return stack.getOrCreateTag().getInt(TAG_EXP);
    }
    public static void setGatheredExp(ItemStack stack, int exp){
        stack.getOrCreateTag().putInt(TAG_EXP, exp);
        setGlowing(stack, exp >= 1500);
    }

    @Override
    public boolean canBeHurtBy(DamageSource pDamageSource) {
        return DamageUtil.isCAReal(pDamageSource) && super.canBeHurtBy(pDamageSource);
    }

    @Override
    public boolean isFoil(ItemStack pStack) {
        return glowing(pStack) || super.isFoil(pStack);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
        if (!glowing(pStack))
            pTooltipComponents.add(Component.translatable("item.caerula_witherstoria.alpha_badge_blank.desc")
                    .withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(makeExpBar(pStack));
    }

    public Component makeExpBar(ItemStack stack){
        int exp = glowing(stack)? 1500: getGatheredExp(stack);
        int progress = Mth.clamp(Math.round((float)exp / 30f), 0, 50);
        String greenOnes = "|".repeat(progress);
        String grayOnes = "|".repeat(50 - progress);
        ChatFormatting color = exp >= 1500 ? ChatFormatting.GREEN: ChatFormatting.RED;
        return Component.literal(greenOnes).withStyle(color)
                .append(Component.literal(grayOnes).withStyle(ChatFormatting.GRAY))
                .append(Component.literal(" "+exp+"/1500").withStyle(color));
    }
}
