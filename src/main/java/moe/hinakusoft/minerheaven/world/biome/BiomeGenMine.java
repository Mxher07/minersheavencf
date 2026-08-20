package moe.hinakusoft.minerheaven.world.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenMine extends BiomeGenBase {
   public BiomeGenMine(int par1) {
      super(par1);
      this.rootHeight = height_Default.rootHeight;
      this.setHeight(height_ShallowWaters);
      this.spawnableWaterCreatureList.clear();
      this.spawnableCreatureList.clear();
      this.spawnableMonsterList.clear();
      this.topBlock = Blocks.stone;
      this.fillerBlock = Blocks.stone;
      this.setColor(0);
      this.setDisableRain();
      this.setBiomeName("Miner\'s Heaven");
   }

   public static class Old extends BiomeGenBase {
      public Old(int par1) {
         super(par1);
         this.rootHeight = height_Default.rootHeight;
         this.setHeight(height_ShallowWaters);
         this.spawnableWaterCreatureList.clear();
         this.spawnableCreatureList.clear();
         this.spawnableMonsterList.clear();
         this.topBlock = Blocks.stone;
         this.fillerBlock = Blocks.stone;
         this.setColor(0);
         this.setDisableRain();
         this.setBiomeName("Miner\'s Heaven (Old)");
      }
   }
}
