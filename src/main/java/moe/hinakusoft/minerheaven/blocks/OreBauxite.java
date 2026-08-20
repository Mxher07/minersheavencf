package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreBauxite extends Ore {
   public OreBauxite() {
      super(Material.rock);
      this.setHarvestLevel("ItemPickaxe", 1);
   }
}
