package net.apocalypse.caerulawitherstoria.datagen;

import net.apocalypse.caerulawitherstoria.init.CWModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.PartialNBTIngredient;

import java.util.function.Consumer;

public class CERecipeGen extends RecipeProvider {
    public CERecipeGen(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("glow", true);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CWModItems.ALPHA_BADGE_BLANK.get())
                .pattern("a")
                .unlockedBy(getHasName(CWModItems.ALPHA_BADGE_BLANK.get()), has(CWModItems.ALPHA_BADGE_BLANK.get()))
                .define('a', PartialNBTIngredient.of(CWModItems.ALPHA_BADGE_BLANK.get(), tag))
                .save(pWriter);
    }
}
