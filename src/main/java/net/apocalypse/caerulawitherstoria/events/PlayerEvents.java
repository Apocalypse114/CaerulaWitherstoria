package net.apocalypse.caerulawitherstoria.events;

import net.apocalypse.caerulawitherstoria.init.CWModItems;
import net.apocalypse.caerulawitherstoria.item.AlphaBadgeBlankItem;
import net.apocalypse.caerulawitherstoria.item.AlphaBadgeUpgradeItem;
import net.apocalypse.caerulawitherstoria.util.Tools;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerXpEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.items.ItemHandlerHelper;

@Mod.EventBusSubscriber
public class PlayerEvents {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void gainExp(PlayerXpEvent.XpChange event){
        if (!event.isCanceled()){
            int amount = event.getAmount();
            Player player = event.getEntity();
            event.setAmount(handleAlphaBadge(player, amount));
        }
    }

    private static int handleAlphaBadge(Player player, int amount){
        if (amount > 0){
            int amountUsed = amount / 2;
            int amountLeft = amount - amountUsed;
            ItemStack badge = Tools.findInPlayerInventory(player,
                    stack -> stack.is(CWModItems.ALPHA_BADGE_BLANK.get()) && !AlphaBadgeBlankItem.glowing(stack));
            if (!badge.isEmpty()){
                AlphaBadgeBlankItem.setGatheredExp(badge, AlphaBadgeBlankItem.getGatheredExp(badge) + amountUsed);
                amountUsed = Math.max(amountUsed - 300, 0);
            }
            if (amountUsed > 0) {
                badge = Tools.findInPlayerInventory(player,
                        stack -> stack.is(CWModItems.ALPHA_BADGE_UPGRADE.get()) && !AlphaBadgeUpgradeItem.glowing(stack));
                if (!badge.isEmpty()) {
                    AlphaBadgeUpgradeItem.setGatheredExp(badge, AlphaBadgeUpgradeItem.getGatheredExp(badge) + amountUsed);
                    amountUsed = Math.max(amountUsed - 1500, 0);
                }
            }
            return amountLeft + amountUsed;
        }
        return amount;
    }
}
