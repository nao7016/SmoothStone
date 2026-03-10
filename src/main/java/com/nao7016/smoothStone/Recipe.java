package com.nao7016.smoothStone;

import com.nao7016.smoothStone.Block.InitBlock;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

public class Recipe {
    public void init() {
        GameRegistry.addShapelessRecipe(new ItemStack(InitBlock.smoothStone),
            Blocks.stone_slab,
            Blocks.stone_slab
        );
    }
}
