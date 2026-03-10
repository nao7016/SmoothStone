package com.nao7016.smoothStone;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

import com.nao7016.smoothStone.Block.InitBlock;

import cpw.mods.fml.common.registry.GameRegistry;

public class Recipe {

    public void init() {
        GameRegistry.addShapelessRecipe(new ItemStack(InitBlock.smoothStone), Blocks.stone_slab, Blocks.stone_slab);
    }
}
