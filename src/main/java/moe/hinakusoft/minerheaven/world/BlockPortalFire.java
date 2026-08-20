package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.block.material.MapColor;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
/*

public class BlockPortalFire extends BlockFire {
   @SideOnly(Side.CLIENT)
   private IIcon[] iconArray;

   public BlockPortalFire() {
      this.func_149675_a(true);
   }

   public AxisAlignedBB func_149668_a(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_) {
      return null;
   }

   public boolean func_149662_c() {
      return false;
   }

   public boolean func_149686_d() {
      return false;
   }

   public int func_149645_b() {
      return 3;
   }

   public int func_149745_a(Random p_149745_1_) {
      return 0;
   }

   public int func_149738_a(World p_149738_1_) {
      return 30;
   }

   public boolean func_149698_L() {
      return false;
   }

   public boolean func_149703_v() {
      return false;
   }

   private boolean canNeighborBurn(World p_149847_1_, int p_149847_2_, int p_149847_3_, int p_149847_4_) {
      return this.canCatchFire(p_149847_1_, p_149847_2_ + 1, p_149847_3_, p_149847_4_, ForgeDirection.WEST) || this.canCatchFire(p_149847_1_, p_149847_2_ - 1, p_149847_3_, p_149847_4_, ForgeDirection.EAST) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_ - 1, p_149847_4_, ForgeDirection.UP) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_ + 1, p_149847_4_, ForgeDirection.DOWN) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ - 1, ForgeDirection.SOUTH) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ + 1, ForgeDirection.NORTH);
   }

   public boolean func_149742_c(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_) {
      return World.func_147466_a(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_) || this.canNeighborBurn(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_);
   }

   public void func_149695_a(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_) {
      if(!World.func_147466_a(p_149695_1_, p_149695_2_, p_149695_3_ - 1, p_149695_4_) && !this.canNeighborBurn(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_)) {
         p_149695_1_.func_147468_f(p_149695_2_, p_149695_3_, p_149695_4_);
      }

   }

   public void func_149726_b(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_) {
      if(p_149726_1_.field_73011_w.field_76574_g > 0 || !MinersDimension.modPortal.func_150000_e(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) {
         if(!World.func_147466_a(p_149726_1_, p_149726_2_, p_149726_3_ - 1, p_149726_4_) && !this.canNeighborBurn(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) {
            p_149726_1_.func_147468_f(p_149726_2_, p_149726_3_, p_149726_4_);
         } else {
            p_149726_1_.func_147464_a(p_149726_2_, p_149726_3_, p_149726_4_, this, this.func_149738_a(p_149726_1_) + p_149726_1_.field_73012_v.nextInt(10));
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_149734_b(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_) {
      if(p_149734_5_.nextInt(24) == 0) {
         p_149734_1_.func_72980_b((double)((float)p_149734_2_ + 0.5F), (double)((float)p_149734_3_ + 0.5F), (double)((float)p_149734_4_ + 0.5F), "fire.fire", 1.0F + p_149734_5_.nextFloat(), p_149734_5_.nextFloat() * 0.7F + 0.3F, false);
      }

      int l;
      float f;
      float f1;
      float f2;
      if(!World.func_147466_a(p_149734_1_, p_149734_2_, p_149734_3_ - 1, p_149734_4_) && !MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_ - 1, p_149734_4_, ForgeDirection.UP)) {
         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_ - 1, p_149734_3_, p_149734_4_, ForgeDirection.EAST)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat() * 0.1F;
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_ + 1, p_149734_3_, p_149734_4_, ForgeDirection.WEST)) {
            for(l = 0; l < 2; ++l) {
               f = (float)(p_149734_2_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ - 1, ForgeDirection.SOUTH)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat() * 0.1F;
               p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ + 1, ForgeDirection.NORTH)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)(p_149734_4_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_ + 1, p_149734_4_, ForgeDirection.DOWN)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)(p_149734_3_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }
      } else {
         for(l = 0; l < 3; ++l) {
            f = (float)p_149734_2_ + p_149734_5_.nextFloat();
            f1 = (float)p_149734_3_ + p_149734_5_.nextFloat() * 0.5F + 0.5F;
            f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
            p_149734_1_.func_72869_a("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
         }
      }

   }

   public MapColor func_149728_f(int p_149728_1_) {
      return MapColor.field_151656_f;
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister par1IconRegister) {
      this.iconArray = new IIcon[]{par1IconRegister.func_94245_a("miners:fire_layer_0"), par1IconRegister.func_94245_a("miners:fire_layer_1")};
   }

   @SideOnly(Side.CLIENT)
   public IIcon func_149840_c(int par1) {
      return this.iconArray[par1];
   }
   //Holy Shit, FernFlower are you crazy?
   }
*/

    public class BlockPortalFire extends BlockFire {
   @SideOnly(Side.CLIENT)
   private IIcon[] iconArray;

   public BlockPortalFire() {
      this.setTickRandomly(true);
   }

   public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_) {
      return null;
   }

   public boolean isCollidable() {
      return false;
   }

   public boolean isOpaqueCube() {
      return false;
   }

   public int getRenderType() {
      return 3;
   }

   public int quantityDropped(Random p_149745_1_) {
      return 0;
   }

   public int tickRate(World p_149738_1_) {
      return 30;
   }

   public boolean renderAsNormalBlock() {
      return false;
   }

   public boolean canPlaceBlockAt(World p_149703_1_, int p_149703_2_, int p_149703_3_, int p_149703_4_) {
      return false;
   }

   private boolean canNeighborBurn(World p_149847_1_, int p_149847_2_, int p_149847_3_, int p_149847_4_) {
      return this.canCatchFire(p_149847_1_, p_149847_2_ + 1, p_149847_3_, p_149847_4_, ForgeDirection.WEST) || this.canCatchFire(p_149847_1_, p_149847_2_ - 1, p_149847_3_, p_149847_4_, ForgeDirection.EAST) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_ - 1, p_149847_4_, ForgeDirection.UP) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_ + 1, p_149847_4_, ForgeDirection.DOWN) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ - 1, ForgeDirection.SOUTH) || this.canCatchFire(p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ + 1, ForgeDirection.NORTH);
   }

   public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_) {
      return World.doesBlockHaveSolidTopSurface(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_) || this.canNeighborBurn(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_);
   }

   public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_) {
      if(!World.doesBlockHaveSolidTopSurface(p_149695_1_, p_149695_2_, p_149695_3_ - 1, p_149695_4_) && !this.canNeighborBurn(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_)) {
         p_149695_1_.setBlockToAir(p_149695_2_, p_149695_3_, p_149695_4_);
      }
   }

   public void updateTick(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_, Random p_149726_5_) {
      if(p_149726_1_.provider.dimensionId > 0 || !MinersDimension.modPortal.isValidPortal(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) {
         if(!World.doesBlockHaveSolidTopSurface(p_149726_1_, p_149726_2_, p_149726_3_ - 1, p_149726_4_) && !this.canNeighborBurn(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) {
            p_149726_1_.setBlockToAir(p_149726_2_, p_149726_3_, p_149726_4_);
         } else {
            p_149726_1_.scheduleBlockUpdate(p_149726_2_, p_149726_3_, p_149726_4_, this, this.tickRate(p_149726_1_) + p_149726_1_.rand.nextInt(10));
         }
      }
   }

   @SideOnly(Side.CLIENT)
   public void randomDisplayTick(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_) {
      if(p_149734_5_.nextInt(24) == 0) {
         p_149734_1_.playSound((double)((float)p_149734_2_ + 0.5F), (double)((float)p_149734_3_ + 0.5F), (double)((float)p_149734_4_ + 0.5F), "fire.fire", 1.0F + p_149734_5_.nextFloat(), p_149734_5_.nextFloat() * 0.7F + 0.3F, false);
      }

      int l;
      float f;
      float f1;
      float f2;
      if(!World.doesBlockHaveSolidTopSurface(p_149734_1_, p_149734_2_, p_149734_3_ - 1, p_149734_4_) && !MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_ - 1, p_149734_4_, ForgeDirection.UP)) {
         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_ - 1, p_149734_3_, p_149734_4_, ForgeDirection.EAST)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat() * 0.1F;
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_ + 1, p_149734_3_, p_149734_4_, ForgeDirection.WEST)) {
            for(l = 0; l < 2; ++l) {
               f = (float)(p_149734_2_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ - 1, ForgeDirection.SOUTH)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat() * 0.1F;
               p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ + 1, ForgeDirection.NORTH)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
               f2 = (float)(p_149734_4_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(p_149734_1_, p_149734_2_, p_149734_3_ + 1, p_149734_4_, ForgeDirection.DOWN)) {
            for(l = 0; l < 2; ++l) {
               f = (float)p_149734_2_ + p_149734_5_.nextFloat();
               f1 = (float)(p_149734_3_ + 1) - p_149734_5_.nextFloat() * 0.1F;
               f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
               p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
            }
         }
      } else {
         for(l = 0; l < 3; ++l) {
            f = (float)p_149734_2_ + p_149734_5_.nextFloat();
            f1 = (float)p_149734_3_ + p_149734_5_.nextFloat() * 0.5F + 0.5F;
            f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
            p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
         }
      }
   }

   public MapColor getMapColor(int p_149728_1_) {
      return MapColor.fireColor;
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister par1IconRegister) {
      this.iconArray = new IIcon[]{par1IconRegister.registerIcon("miners:fire_layer_0"), par1IconRegister.registerIcon("miners:fire_layer_1")};
   }

   @SideOnly(Side.CLIENT)
   public IIcon getFireIcon(int par1) {
      return this.iconArray[par1];
   }
}
