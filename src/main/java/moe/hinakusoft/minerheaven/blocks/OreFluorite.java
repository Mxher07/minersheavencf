package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreFluorite extends Ore {
   public OreFluorite() {
      super(Material.rock);
      this.setHarvestLevel("ItemPickaxe", 3);
   }
}
