package com.nao7016.smoothStone.Block;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class BlockSmoothStone extends Block {

    public BlockSmoothStone() {
        super(Material.rock);
        setCreativeTab(CreativeTabs.tabBlock);
        setBlockName("smooth_stone");
        setBlockTextureName("smoothstone:smooth_stone");
        setHardness(1.5f);
        setResistance(10.0f);
    }

    @Override
    public Item getItemDropped(int meta, Random random, int fortune) {
        return super.getItemDropped(meta, random, fortune);
    }
}
