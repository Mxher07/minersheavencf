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
   public void func_76572_b() {
      this.field_76578_c = new WorldChunkManagerHell(MinersHeaven.MineBiomeOld, 0.0F);
      this.field_76576_e = true;
      this.field_76574_g = 11;
   }

   @SideOnly(Side.CLIENT)
   public Vec3 func_76562_b(float par1, float par2) {
      int i = 10518688;
      float f2 = MathHelper.func_76134_b(par1 * 3.1415927F * 2.0F) * 2.0F + 0.5F;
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
      return Vec3.func_72443_a((double)f3, (double)f4, (double)f5);
   }

   protected void func_76556_a() {
      float f = 0.45F;

      for(int i = 0; i <= 15; ++i) {
         float f1 = 1.0F - (float)i / 15.0F;
         this.field_76573_f[i] = (1.0F - f1) / (f1 * 3.0F + 1.0F) * (1.0F - f) + f;
      }

   }

   public IChunkProvider func_76555_c() {
      return new ChunkProviderMinersOld(this.field_76579_a, this.field_76579_a.func_72905_C());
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
      return "Miner\'s Heaven (Old)";
   }
}
