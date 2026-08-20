package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;

public class OrePlatinum extends Ore {
   public OrePlatinum() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 3);
   }
}
