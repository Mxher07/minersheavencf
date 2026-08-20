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

/**
 * The fire block used to light the Miner's Heaven portal.
 * Behaves like vanilla fire but never spreads/burns the portal frame:
 * it only survives on top of a solid surface or next to flammable blocks.
 */
public class BlockPortalFire extends BlockFire {
   @SideOnly(Side.CLIENT)
   private IIcon[] iconArray;

   public BlockPortalFire() {
      this.setTickRandomly(true);
   }

   public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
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

   public int quantityDropped(Random random) {
      return 0;
   }

   public int tickRate(World world) {
      return 30;
   }

   public boolean renderAsNormalBlock() {
      return false;
   }

   private boolean canNeighborBurn(World world, int x, int y, int z) {
      return this.canCatchFire(world, x + 1, y, z, ForgeDirection.WEST)
            || this.canCatchFire(world, x - 1, y, z, ForgeDirection.EAST)
            || this.canCatchFire(world, x, y - 1, z, ForgeDirection.UP)
            || this.canCatchFire(world, x, y + 1, z, ForgeDirection.DOWN)
            || this.canCatchFire(world, x, y, z - 1, ForgeDirection.SOUTH)
            || this.canCatchFire(world, x, y, z + 1, ForgeDirection.NORTH);
   }

   public boolean canPlaceBlockAt(World world, int x, int y, int z) {
      return World.doesBlockHaveSolidTopSurface(world, x, y - 1, z) || this.canNeighborBurn(world, x, y, z);
   }

   public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbor) {
      if(!World.doesBlockHaveSolidTopSurface(world, x, y - 1, z) && !this.canNeighborBurn(world, x, y, z)) {
         world.setBlockToAir(x, y, z);
      }
   }

   public void updateTick(World world, int x, int y, int z, Random random) {
      if(world.provider.dimensionId > 0 || !MinersDimension.modPortal.func_150000_e(world, x, y, z)) {
         if(!World.doesBlockHaveSolidTopSurface(world, x, y - 1, z) && !this.canNeighborBurn(world, x, y, z)) {
            world.setBlockToAir(x, y, z);
         } else {
            world.scheduleBlockUpdate(x, y, z, this, this.tickRate(world) + world.rand.nextInt(10));
         }
      }
   }

   @SideOnly(Side.CLIENT)
   public void randomDisplayTick(World world, int x, int y, int z, Random random) {
      if(random.nextInt(24) == 0) {
         world.playSound((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), "fire.fire", 1.0F + random.nextFloat(), random.nextFloat() * 0.7F + 0.3F, false);
      }

      int count;
      float px;
      float py;
      float pz;
      if(World.doesBlockHaveSolidTopSurface(world, x, y - 1, z) || MinersDimension.portalFire.canCatchFire(world, x, y - 1, z, ForgeDirection.UP)) {
         for(count = 0; count < 3; ++count) {
            px = (float)x + random.nextFloat();
            py = (float)y + random.nextFloat() * 0.5F + 0.5F;
            pz = (float)z + random.nextFloat();
            world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
         }
      } else {
         if(MinersDimension.portalFire.canCatchFire(world, x - 1, y, z, ForgeDirection.EAST)) {
            for(count = 0; count < 2; ++count) {
               px = (float)x + random.nextFloat() * 0.1F;
               py = (float)y + random.nextFloat();
               pz = (float)z + random.nextFloat();
               world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(world, x + 1, y, z, ForgeDirection.WEST)) {
            for(count = 0; count < 2; ++count) {
               px = (float)(x + 1) - random.nextFloat() * 0.1F;
               py = (float)y + random.nextFloat();
               pz = (float)z + random.nextFloat();
               world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(world, x, y, z - 1, ForgeDirection.SOUTH)) {
            for(count = 0; count < 2; ++count) {
               px = (float)x + random.nextFloat();
               py = (float)y + random.nextFloat();
               pz = (float)z + random.nextFloat() * 0.1F;
               world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(world, x, y, z + 1, ForgeDirection.NORTH)) {
            for(count = 0; count < 2; ++count) {
               px = (float)x + random.nextFloat();
               py = (float)y + random.nextFloat();
               pz = (float)(z + 1) - random.nextFloat() * 0.1F;
               world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
            }
         }

         if(MinersDimension.portalFire.canCatchFire(world, x, y + 1, z, ForgeDirection.DOWN)) {
            for(count = 0; count < 2; ++count) {
               px = (float)x + random.nextFloat();
               py = (float)(y + 1) - random.nextFloat() * 0.1F;
               pz = (float)z + random.nextFloat();
               world.spawnParticle("largesmoke", (double)px, (double)py, (double)pz, 0.0D, 0.0D, 0.0D);
            }
         }
      }
   }

   public MapColor getMapColor(int metadata) {
      return MapColor.tntColor;
   }

   @SideOnly(Side.CLIENT)
   public void registerBlockIcons(IIconRegister register) {
      this.iconArray = new IIcon[]{register.registerIcon("miners:fire_layer_0"), register.registerIcon("miners:fire_layer_1")};
   }

   @SideOnly(Side.CLIENT)
   public IIcon getFireIcon(int layer) {
      return this.iconArray[layer];
   }
}
