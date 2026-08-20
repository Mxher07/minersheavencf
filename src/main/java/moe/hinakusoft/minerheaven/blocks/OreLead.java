package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;
import net.minecraftforge.oredict.OreDictionary;
public class OreLead extends Ore {
   public OreLead() {
      super(Material.rock);
      this.setHarvestLevel("ItemPickaxe", 0);
      OreDictionary.registerOre("oreLead", this);
   }
}
