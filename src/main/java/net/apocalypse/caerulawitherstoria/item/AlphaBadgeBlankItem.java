package net.apocalypse.caerulawitherstoria.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AlphaBadgeBlankItem extends Item {
    public AlphaBadgeBlankItem() {
        super(new Properties().stacksTo(1));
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
        setGlowing(stack, exp >= 300);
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
        int exp = glowing(stack)? 300: getGatheredExp(stack);
        int progress = Mth.clamp(Math.round(exp * 0.1f), 0, 30);
        String greenOnes = "|".repeat(progress);
        String grayOnes = "|".repeat(30 - progress);
        ChatFormatting color = exp >= 300 ? ChatFormatting.GREEN: ChatFormatting.RED;
        return Component.literal(greenOnes).withStyle(color)
                .append(Component.literal(grayOnes).withStyle(ChatFormatting.GRAY))
                .append(Component.literal(" "+exp+"/300").withStyle(color));
    }
}
