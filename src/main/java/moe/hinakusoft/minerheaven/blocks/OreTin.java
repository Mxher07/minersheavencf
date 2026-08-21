package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreTin extends Ore {
    public OreTin() {
        super(Material.rock);
        this.setHarvestLevel("pickaxe", 1);

    }
}
