package moe.hinakusoft.minerheaven.world.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenMine extends BiomeGenBase {
   public BiomeGenMine(int par1) {
      super(par1);
      this.field_76748_D = field_150596_a.field_150777_a;
      this.func_150570_a(field_150594_b);
      this.field_76755_L.clear();
      this.field_76762_K.clear();
      this.field_76761_J.clear();
      this.field_76752_A = Blocks.field_150348_b;
      this.field_76753_B = Blocks.field_150348_b;
      this.func_76739_b(0);
      this.func_76745_m();
      this.func_76735_a("Miner\'s Heaven");
   }

   public static class Old extends BiomeGenBase {
      public Old(int par1) {
         super(par1);
         this.field_76748_D = field_150596_a.field_150777_a;
         this.func_150570_a(field_150594_b);
         this.field_76755_L.clear();
         this.field_76762_K.clear();
         this.field_76761_J.clear();
         this.field_76752_A = Blocks.field_150348_b;
         this.field_76753_B = Blocks.field_150348_b;
         this.func_76739_b(0);
         this.func_76745_m();
         this.func_76735_a("Miner\'s Heaven (Old)");
      }
   }
}
