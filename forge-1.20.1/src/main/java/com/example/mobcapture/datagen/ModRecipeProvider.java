package com.example.mobcapture.datagen;

import com.example.mobcapture.MobCaptureMod;
import com.example.mobcapture.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        // Mob Capture Orb Recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MOB_CAPTURE_ORB.get(), 4)
                .pattern(" G ")
                .pattern("GEG")
                .pattern(" G ")
                .define('G', Items.GLASS)
                .define('E', Items.ENDER_PEARL)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(consumer);
    }
}
