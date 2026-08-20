package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersHeaven;
import moe.hinakusoft.minerheaven.world.ChunkProviderMinersOld;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;

public class MinersOldProvider extends WorldProvider {
   public void registerWorldChunkManager() {
      this.worldChunkMgr = new WorldChunkManagerHell(MinersHeaven.MineBiomeOld, 0.0F);
      this.hasNoSky = true;
      this.dimensionId = 11;
   }

   @SideOnly(Side.CLIENT)
   public Vec3 getFogColor(float par1, float par2) {
      int i = 10518688;
      float f2 = MathHelper.cos(par1 * 3.1415927F * 2.0F) * 2.0F + 0.5F;
      if(f2 < 0.0F) {
         f2 = 0.0F;
      }

      if(f2 > 1.0F) {
         f2 = 1.0F;
      }

      float f3 = (float)(i >> 16 & 255) / 255.0F;
      float f4 = (float)(i >> 8 & 255) / 255.0F;
      float f5 = (float)(i & 255) / 255.0F;
      f3 *= f2 * 0.0F + 0.15F;
      f4 *= f2 * 0.0F + 0.15F;
      f5 *= f2 * 0.0F + 0.15F;
      return Vec3.createVectorHelper((double)f3, (double)f4, (double)f5);
   }

   protected void generateLightBrightnessTable() {
      float f = 0.45F;

      for(int i = 0; i <= 15; ++i) {
         float f1 = 1.0F - (float)i / 15.0F;
         this.lightBrightnessTable[i] = (1.0F - f1) / (f1 * 3.0F + 1.0F) * (1.0F - f) + f;
      }

   }

   public IChunkProvider createChunkGenerator() {
      return new ChunkProviderMinersOld(this.worldObj, this.worldObj.getSeed());
   }

   public boolean isSurfaceWorld() {
      return false;
   }

   public boolean canRespawnHere() {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public boolean doesXZShowFog(int par1, int par2) {
      return false;
   }

   public String getDimensionName() {
      return "Miner\'s Heaven (Old)";
   }
}
