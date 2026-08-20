package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersItem;
import moe.hinakusoft.minerheaven.blocks.Ore;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class OreOpal extends Ore {
   @SideOnly(Side.CLIENT)
   public IIcon iconSpin;
   @SideOnly(Side.CLIENT)
   public IIcon iconOverlay;
/*
   public OreOpal() {
      super(Material.field_151576_e);
      this.setHarvestLevel("PickPlatinum", 3);
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister icon) {
      this.iconSpin = icon.func_94245_a("miners:oreOpal");
   }

   @SideOnly(Side.CLIENT)
   public IIcon func_149691_a(int p_149691_1_, int p_149691_2_) {
      return this.iconSpin;
   }

   public Item func_149650_a(int p_149650_1_, Random random, int p_149650_3_) {
      return MinersItem.opal;
   }

   public int func_149745_a(Random rnd) {
      return rnd.nextInt(3) + 1;
   }

   public void func_149734_b(World world, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random rnd) {
      for(int l = 0; l < 1; ++l) {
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
   
   public OreOpal() {
   super(Material.rock);
   this.setHarvestLevel("PickPlatinum", 3);
}

@SideOnly(Side.CLIENT)
public void registerIcons(IIconRegister icon) {
   this.iconSpin = icon.registerIcon("miners:oreOpal");
}

@SideOnly(Side.CLIENT)
public IIcon getIcon(int side, int meta) {
   return this.iconSpin;
}

public Item getItemDropped(int meta, Random random, int fortune) {
   return MinersItem.opal;
}

public int quantityDropped(Random random) {
   return random.nextInt(3) + 1;
}

public void dropBlockAsItemWithChance(World world, int x, int y, int z, Random random) {
   for(int l = 0; l < 1; ++l) {
      double var10000 = (double)((float)x + random.nextFloat());
      double d1 = (double)((float)y + random.nextFloat());
      var10000 = (double)((float)z + random.nextFloat());
      double d3 = 0.0D;
      double d4 = 0.0D;
      double d5 = 0.0D;
      int i1 = random.nextInt(2) * 2 - 1;
      int j1 = random.nextInt(2) * 2 - 1;
      d3 = ((double)random.nextFloat() - 0.5D) * 0.125D;
      d4 = ((double)random.nextFloat() - 0.5D) * 0.125D * 4.0D;
      d5 = ((double)random.nextFloat() - 0.5D) * 0.125D;
      double d2 = (double)z + 0.5D + 0.25D * (double)j1;
      d5 = (double)(random.nextFloat() * 1.0F * (float)j1) / 6.0D;
      double d0 = (double)x + 0.5D + 0.25D * (double)i1;
      d3 = (double)(random.nextFloat() * 1.0F * (float)i1) / 6.0D;
      world.spawnParticle("fireworksSpark", d0, d1, d2, d3, d4, d5);
   }
}

}
