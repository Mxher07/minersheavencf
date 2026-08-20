package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Ore;
import net.minecraft.block.material.Material;
import net.minecraftforge.oredict.OreDictionary;
public class OreCopper extends Ore {
   public OreCopper() {
      super(Material.rock);
      this.setHarvestLevel("ItemPickaxe", 1);
      OreDictionary.registerOre("oreCopper", this);
   }
}
