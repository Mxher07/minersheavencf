package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreSilver extends Ore {
    public OreSilver() {
        super(Material.rock);
        this.setHarvestLevel("pickaxe", 2);
    }
}