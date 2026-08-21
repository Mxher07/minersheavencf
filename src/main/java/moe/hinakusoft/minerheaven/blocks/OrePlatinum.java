package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OrePlatinum extends Ore {
    public OrePlatinum() {
        super(Material.rock);
        this.setHarvestLevel("pickaxe", 3);
    }
}