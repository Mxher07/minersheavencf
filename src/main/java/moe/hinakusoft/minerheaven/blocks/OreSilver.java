package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;
import net.minecraftforge.oredict.OreDictionary;
/*
public class OreSilver extends Ore {
   public OreSilver() {
      super(Material.field_151576_e);
      this.setHarvestLevel("ItemPickaxe", 2);
   }
}
*/
public class OreSilver extends Ore {
    public OreSilver() {
        super(Material.ground);
        this.setHarvestLevel("pickaxe", 2);
        OreDictionary.registerOre("oreSilver", this);
    }
}