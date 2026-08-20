package moe.hinakusoft.minerheaven.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.world.World;

public class BlockOpal extends Storage {
   public BlockOpal() {
      this.setHarvestLevel("PickPlatinum", 4);
   }

   @SideOnly(Side.CLIENT)
   public void randomDisplayTick(World world, int x, int y, int z, Random random) {
      for(int i = 0; i < 2; ++i) {
         double px = (double)((float)x + random.nextFloat());
         double py = (double)((float)y + random.nextFloat());
         double pz = (double)((float)z + random.nextFloat());
         int dirX = random.nextInt(2) * 2 - 1;
         int dirZ = random.nextInt(2) * 2 - 1;
         px = (double)x + 0.5D + 0.25D * (double)dirX;
         pz = (double)z + 0.5D + 0.25D * (double)dirZ;
         double vx = (double)(random.nextFloat() * (float)dirX) / 6.0D;
         double vy = ((double)random.nextFloat() - 0.5D) * 0.125D * 4.0D;
         double vz = (double)(random.nextFloat() * (float)dirZ) / 6.0D;
         world.spawnParticle("fireworksSpark", px, py, pz, vx, vy, vz);
      }
   }
}
