package net.apocalypse.caerulawitherstoria.item;

import net.apocalypse.caerulawitherstoria.item.base.AlphaBadgeItemBase;
import net.mcreator.caerulaarbor.init.CaerulaArborModEntities;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class IreneBadgeItem extends AlphaBadgeItemBase {
    public IreneBadgeItem(int level) {
        super(CaerulaArborModEntities.IRENE::get, level);
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level pLevel, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, pLevel, list, flag);
        list.add(entityDesc(type.get(), level));
        fastPutDesc(this.level, "irene", list);
        if (Screen.hasShiftDown()) {
            if (level <= 1) list.add(desc(1, "irene", 0));
            else {
                list.add(desc(2, "irene", 1));
                list.add(desc(2, "irene", 2));
            }
        } else list.add(shiftDesc());
    }

    @Override
    public int shadowColor() {
        return 0xc0c8ff;
    }
}
