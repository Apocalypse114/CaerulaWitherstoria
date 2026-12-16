package net.apocalypse.caerulawitherstoria.mixins.item;

import net.apocalypse.caerulawitherstoria.compat.CuriosCompatUtil;
import net.mcreator.caerulaarbor.item.MoistStarItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MoistStarItem.class)
public class MoistStarMixin {
    @Inject(method = "appendHoverText", at = @At("TAIL"))
    private void appendDesc(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag, CallbackInfo ci){
        CuriosCompatUtil.putCuriosDesc(list, "item.caerula_witherstoria.moist_star.desc");
    }
}
