package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;
import net.minecraftforge.oredict.OreDictionary;
/*
public class OreTin extends Ore {
   public OreTin() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 1);
   }
}
*/

public class OreTin extends Ore {
    public OreTin() {
        super(Material.ground);
        this.setHarvestLevel("pickaxe", 1);
        OreDictionary.registerOre("oreTin", this);
        //support for industrial mods ---wurozaye
    }
}
