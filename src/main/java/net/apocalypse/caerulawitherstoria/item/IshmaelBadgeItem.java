package net.apocalypse.caerulawitherstoria.item;

import net.apocalypse.caerulawitherstoria.item.base.AlphaBadgeItemBase;
import net.mcreator.caerulaarbor.init.CaerulaArborModEntities;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class IshmaelBadgeItem extends AlphaBadgeItemBase {
    public IshmaelBadgeItem(int level) {
        super(CaerulaArborModEntities.ISHMAEL::get, level);
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level pLevel, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, pLevel, list, flag);
        list.add(entityDesc(type.get(), level));
        fastPutDesc(this.level, "ishmael", list);
        if (Screen.hasShiftDown()) {
            if (level <= 1) list.add(desc(1, "ishmael", 0));
            else {
                list.add(desc(2, "ishmael", 1));
                list.add(desc(2, "ishmael", 2));
            }
        } else list.add(shiftDesc());
    }

    @Override
    public int shadowColor() {
        return 0xc69be4;
    }
}
