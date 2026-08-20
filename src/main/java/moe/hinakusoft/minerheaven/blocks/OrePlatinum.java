package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;
import net.minecraftforge.oredict.OreDictionary;
/*
public class OrePlatinum extends Ore {
   public OrePlatinum() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 3);
   }
}
*/

public class OrePlatinum extends Ore {
    public OrePlatinum() {
        super(Material.ground);
        this.setHarvestLevel("pickaxe", 3);
        OreDictionary.registerOre("orePlatinum", this);
    }
}