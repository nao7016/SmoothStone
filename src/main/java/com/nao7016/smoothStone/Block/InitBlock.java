package com.nao7016.smoothStone.Block;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;

public class InitBlock {
    public static Block smoothStone = new BlockSmoothStone();

    public static void init() {
        GameRegistry.registerBlock(smoothStone, "smooth_stone");
        OreDictionary.registerOre("stone", smoothStone);
    }
}
