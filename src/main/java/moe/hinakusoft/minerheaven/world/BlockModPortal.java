package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.world.MinersTeleporter;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPortal;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
/*
public class BlockModPortal extends BlockPortal {

   public BlockModPortal() {
      this.func_149722_s();
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister par1IconRegister) {
      this.field_149761_L = par1IconRegister.func_94245_a("miners:modPortal");
   }

   public boolean func_149686_d() {
      return true;
   }

   public void func_149670_a(World par1World, int par2, int par3, int par4, Entity par5Entity) {
      if(par5Entity.field_70154_o == null && par5Entity.field_70153_n == null && par5Entity instanceof EntityPlayerMP) {
         EntityPlayerMP player = (EntityPlayerMP)par5Entity;
         MinecraftServer mServer = MinecraftServer.func_71276_C();
         if(player.field_71088_bW > 0) {
            player.field_71088_bW = 10;
         } else if(player.field_71093_bK != 10) {
            player.field_71088_bW = 10;
            player.field_71133_b.func_71203_ab().transferPlayerToDimension(player, 10, new MinersTeleporter(mServer.func_71218_a(10)));
         } else {
            player.field_71088_bW = 10;
            player.field_71133_b.func_71203_ab().transferPlayerToDimension(player, 0, new MinersTeleporter(mServer.func_71218_a(1)));
         }
      }

   }

   public void func_149695_a(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_) {
   }

   public void func_149719_a(IBlockAccess p_149719_1_, int p_149719_2_, int p_149719_3_, int p_149719_4_) {
      this.func_149676_a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @SideOnly(Side.CLIENT)
   public void func_149734_b(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_) {
      for(int l = 0; l < 4; ++l) {
         double var10000 = (double)((float)p_149734_2_ + p_149734_5_.nextFloat());
         double d1 = (double)((float)p_149734_3_ + p_149734_5_.nextFloat());
         var10000 = (double)((float)p_149734_4_ + p_149734_5_.nextFloat());
         double d3 = 0.0D;
         double d4 = 0.0D;
         double d5 = 0.0D;
         int i1 = p_149734_5_.nextInt(2) * 2 - 1;
         int j1 = p_149734_5_.nextInt(2) * 2 - 1;
         d3 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D;
         d4 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D * 4.0D;
         d5 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D;
         double d2 = (double)p_149734_4_ + 0.5D + 0.25D * (double)j1;
         d5 = (double)(p_149734_5_.nextFloat() * 1.0F * (float)j1) / 6.0D;
         double d0 = (double)p_149734_2_ + 0.5D + 0.25D * (double)i1;
         d3 = (double)(p_149734_5_.nextFloat() * 1.0F * (float)i1) / 6.0D;
         p_149734_1_.func_72869_a("fireworksSpark", d0, d1, d2, d3, d4, d5);
      }

   }
   }
*/

    public class BlockModPortal extends BlockPortal {
   public BlockModPortal() {
      this.setLightLevel(1.0F);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister par1IconRegister) {
      this.blockIcon = par1IconRegister.registerIcon("miners:modPortal");
   }

   public boolean isOpaqueCube() {
      return true;
   }

   public void onEntityCollidedWithBlock(World par1World, int par2, int par3, int par4, Entity par5Entity) {
      if(par5Entity.riddenByEntity == null && par5Entity.ridingEntity == null && par5Entity instanceof EntityPlayerMP) {
         EntityPlayerMP player = (EntityPlayerMP)par5Entity;
         MinecraftServer mServer = MinecraftServer.getServer();
         if(player.timeUntilPortal > 0) {
            player.timeUntilPortal = 10;
         } else if(player.dimension != 10) {
            player.timeUntilPortal = 10;
            player.mcServer.getConfigurationManager().transferPlayerToDimension(player, 10, new MinersTeleporter(mServer.worldServerForDimension(10)));
         } else {
            player.timeUntilPortal = 10;
            player.mcServer.getConfigurationManager().transferPlayerToDimension(player, 0, new MinersTeleporter(mServer.worldServerForDimension(1)));
         }
      }
   }

   public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_) {
   }

   public void setBlockBoundsBasedOnState(IBlockAccess p_149719_1_, int p_149719_2_, int p_149719_3_, int p_149719_4_) {
      this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @SideOnly(Side.CLIENT)
   public void dropBlockAsItemWithChance(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_) {
      for(int l = 0; l < 4; ++l) {
         double var10000 = (double)((float)p_149734_2_ + p_149734_5_.nextFloat());
         double d1 = (double)((float)p_149734_3_ + p_149734_5_.nextFloat());
         var10000 = (double)((float)p_149734_4_ + p_149734_5_.nextFloat());
         double d3 = 0.0D;
         double d4 = 0.0D;
         double d5 = 0.0D;
         int i1 = p_149734_5_.nextInt(2) * 2 - 1;
         int j1 = p_149734_5_.nextInt(2) * 2 - 1;
         d3 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D;
         d4 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D * 4.0D;
         d5 = ((double)p_149734_5_.nextFloat() - 0.5D) * 0.125D;
         double d2 = (double)p_149734_4_ + 0.5D + 0.25D * (double)j1;
         d5 = (double)(p_149734_5_.nextFloat() * 1.0F * (float)j1) / 6.0D;
         double d0 = (double)p_149734_2_ + 0.5D + 0.25D * (double)i1;
         d3 = (double)(p_149734_5_.nextFloat() * 1.0F * (float)i1) / 6.0D;
         p_149734_1_.spawnParticle("fireworksSpark", d0, d1, d2, d3, d4, d5);
      }
   }
}
