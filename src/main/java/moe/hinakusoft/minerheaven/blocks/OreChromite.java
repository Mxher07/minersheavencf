package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreChromite extends Ore {
   public OreChromite() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 2);
   }
}
