package net.apocalypse.caerulawitherstoria.item;

import net.apocalypse.caerulawitherstoria.item.base.AlphaBadgeItemBase;
import net.mcreator.caerulaarbor.init.CaerulaArborModEntities;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class LumenBadgeItem extends AlphaBadgeItemBase {
    public LumenBadgeItem(int level) {
        super(CaerulaArborModEntities.LUMEN::get, level);
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level pLevel, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, pLevel, list, flag);
        list.add(entityDesc(type.get(), level));
        fastPutDesc(this.level, "lumen", list);
        if (Screen.hasShiftDown()) {
            if (level <= 1) list.add(desc(1, "lumen", 0));
            else {
                list.add(desc(2, "lumen", 1));
                list.add(desc(2, "lumen", 2));
                list.add(desc(2, "lumen", 3));
            }
        } else list.add(shiftDesc());
    }

    @Override
    public int shadowColor() {
        return 0xb6e8ee;
    }
}
