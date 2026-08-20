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
   public void func_76572_b() {
      this.field_76578_c = new WorldChunkManagerHell(MinersHeaven.MineBiome, 0.0F);
      this.field_76576_e = true;
      this.field_76574_g = 10;
   }

   @SideOnly(Side.CLIENT)
   public Vec3 func_76562_b(float p_76562_1_, float p_76562_2_) {
      return Vec3.func_72443_a(0.20000000298023224D, 0.029999999329447746D, 0.029999999329447746D);
   }

   public IChunkProvider func_76555_c() {
      return new ChunkProviderMiners(this.field_76579_a, this.field_76579_a.func_72905_C());
   }

   public boolean func_76569_d() {
      return false;
   }

   public boolean func_76567_e() {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public boolean func_76568_b(int par1, int par2) {
      return false;
   }

   public String func_80007_l() {
      return "Miner\'s Heaven";
   }
}
