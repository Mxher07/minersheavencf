package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.blocks.Storage;
import java.util.Random;
import net.minecraft.world.World;

public class BlockOpal extends Storage {
   public BlockOpal() {
      this.setHarvestLevel("PickPlatinum", 4);
   }
/*
   public void func_149734_b(World world, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random rnd) {
      for(int l = 0; l < 2; ++l) {
         double var10000 = (double)((float)p_149734_2_ + rnd.nextFloat());
         double d1 = (double)((float)p_149734_3_ + rnd.nextFloat());
         var10000 = (double)((float)p_149734_4_ + rnd.nextFloat());
         double d3 = 0.0D;
         double d4 = 0.0D;
         double d5 = 0.0D;
         int i1 = rnd.nextInt(2) * 2 - 1;
         int j1 = rnd.nextInt(2) * 2 - 1;
         d3 = ((double)rnd.nextFloat() - 0.5D) * 0.125D;
         d4 = ((double)rnd.nextFloat() - 0.5D) * 0.125D * 4.0D;
         d5 = ((double)rnd.nextFloat() - 0.5D) * 0.125D;
         double d2 = (double)p_149734_4_ + 0.5D + 0.25D * (double)j1;
         d5 = (double)(rnd.nextFloat() * 1.0F * (float)j1) / 6.0D;
         double d0 = (double)p_149734_2_ + 0.5D + 0.25D * (double)i1;
         d3 = (double)(rnd.nextFloat() * 1.0F * (float)i1) / 6.0D;
         world.func_72869_a("fireworksSpark", d0, d1, d2, d3, d4, d5);
      }

   }
*/

public void dropBlockAsItemWithChance(World world, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random rnd) {
   for(int l = 0; l < 2; ++l) {
      double var10000 = (double)((float)p_149734_2_ + rnd.nextFloat());
      double d1 = (double)((float)p_149734_3_ + rnd.nextFloat());
      var10000 = (double)((float)p_149734_4_ + rnd.nextFloat());
      double d3 = 0.0D;
      double d4 = 0.0D;
      double d5 = 0.0D;
      int i1 = rnd.nextInt(2) * 2 - 1;
      int j1 = rnd.nextInt(2) * 2 - 1;
      d3 = ((double)rnd.nextFloat() - 0.5D) * 0.125D;
      d4 = ((double)rnd.nextFloat() - 0.5D) * 0.125D * 4.0D;
      d5 = ((double)rnd.nextFloat() - 0.5D) * 0.125D;
      double d2 = (double)p_149734_4_ + 0.5D + 0.25D * (double)j1;
      d5 = (double)(rnd.nextFloat() * 1.0F * (float)j1) / 6.0D;
      double d0 = (double)p_149734_2_ + 0.5D + 0.25D * (double)i1;
      d3 = (double)(rnd.nextFloat() * 1.0F * (float)i1) / 6.0D;
      world.spawnParticle("fireworksSpark", d0, d1, d2, d3, d4, d5);
   }
}

}
