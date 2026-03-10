package com.nao7016.smoothStone.Block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class BlockSmoothStone extends Block {
    public BlockSmoothStone() {
        super(Material.rock);
        setCreativeTab(CreativeTabs.tabBlock);
        setBlockName("smooth_stone");
        setBlockTextureName("smoothstone:smooth_stone");
    }
}
