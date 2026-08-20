package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OreCopper extends Ore {
   public OreCopper() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 1);
   }
}
