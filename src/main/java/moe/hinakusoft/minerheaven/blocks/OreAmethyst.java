package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreAmethyst extends Ore {
   public OreAmethyst() {
      super(Material.rock);
      this.setHarvestLevel("ItemPickaxe", 2);
   }
}
