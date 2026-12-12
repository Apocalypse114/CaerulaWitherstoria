package net.apocalypse.caerulawitherstoria.compat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;

import java.util.List;
import java.util.Optional;

public class CuriosCompatUtil {
    public static final String CW_SLOT = "ca_witherstoria_slot";

    public static @NotNull Optional<ICuriosItemHandler> getCuriosHandlerOptional(LivingEntity entity){
        LazyOptional<ICuriosItemHandler> handler = CuriosApi.getCuriosInventory(entity);
        return handler.isPresent()? handler.resolve(): Optional.empty();
    }
    public static @Nullable ICuriosItemHandler getCuriosHandler(LivingEntity living){
        return getCuriosHandlerOptional(living).orElse(null);
    }
    public static List<ItemStack> getModCurios(LivingEntity living){
        ICuriosItemHandler handler = getCuriosHandler(living);
        if (handler == null) return List.of(ItemStack.EMPTY);
        return handler.findCurios(CW_SLOT).stream().map(SlotResult::stack).toList();
    }
    public static boolean hasCurio(LivingEntity living, Item item){
        List<ItemStack> stacks = getModCurios(living);
        for (ItemStack stack: stacks){
            if (stack.getItem() == item) return true;
        }
        return false;
    }
}
