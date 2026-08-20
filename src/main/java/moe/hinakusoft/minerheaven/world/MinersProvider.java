package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersHeaven;
import moe.hinakusoft.minerheaven.world.ChunkProviderMiners;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;

public class MinersProvider extends WorldProvider {
   public void registerWorldChunkManager() {
      this.worldChunkMgr = new WorldChunkManagerHell(MinersHeaven.MineBiome, 0.0F);
      this.hasNoSky = true;
      this.dimensionId = 10;
   }

   @SideOnly(Side.CLIENT)
   public Vec3 getFogColor(float celestialAngle, float partialTicks) {
      return Vec3.createVectorHelper(0.20000000298023224D, 0.029999999329447746D, 0.029999999329447746D);
   }

   public IChunkProvider createChunkGenerator() {
      return new ChunkProviderMiners(this.worldObj, this.worldObj.getSeed());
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
      return "Miner\'s Heaven";
   }
}
