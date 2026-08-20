package moe.hinakusoft.minerheaven.world;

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

public class OldModPortal extends BlockPortal {
   public OldModPortal() {
      this.setBlockUnbreakable();
   }

   @SideOnly(Side.CLIENT)
   public void registerBlockIcons(IIconRegister register) {
      this.blockIcon = register.registerIcon("miners:modPortal");
   }

   public boolean renderAsNormalBlock() {
      return false;
   }

   public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
      if(entity.ridingEntity == null && entity.riddenByEntity == null && entity instanceof EntityPlayerMP) {
         EntityPlayerMP player = (EntityPlayerMP)entity;
         MinecraftServer server = MinecraftServer.getServer();
         if(player.timeUntilPortal > 0) {
            player.timeUntilPortal = 10;
         } else {
            player.timeUntilPortal = 10;
            if(player.dimension != 11) {
               server.getConfigurationManager().transferPlayerToDimension(player, 11,
                     new MinersOldTeleporter(server.worldServerForDimension(11)));
            } else {
               server.getConfigurationManager().transferPlayerToDimension(player, 0,
                     new MinersOldTeleporter(server.worldServerForDimension(0)));
            }
         }
      }
   }

   public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbor) {
   }

   public void setBlockBoundsBasedOnState(IBlockAccess world, int x, int y, int z) {
      this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @SideOnly(Side.CLIENT)
   public void randomDisplayTick(World world, int x, int y, int z, Random random) {
      for(int i = 0; i < 2; ++i) {
         double px = (double)((float)x + random.nextFloat());
         double py = (double)((float)y + random.nextFloat());
         double pz = (double)((float)z + random.nextFloat());
         double vx = ((double)random.nextFloat() - 0.5D) * 0.5D;
         double vy = ((double)random.nextFloat() - 0.5D) * 0.5D;
         double vz = ((double)random.nextFloat() - 0.5D) * 0.5D;
         int dir = random.nextInt(2) * 2 - 1;
         if(world.getBlock(x - 1, y, z) != this && world.getBlock(x + 1, y, z) != this) {
            px = (double)x + 0.5D + 0.25D * (double)dir;
            vx = (double)(random.nextFloat() * 2.0F * (float)dir);
         } else {
            pz = (double)z + 0.5D + 0.25D * (double)dir;
            vz = (double)(random.nextFloat() * 2.0F * (float)dir);
         }

         world.spawnParticle("enchantmenttable", px, py, pz, vx, vy, vz);
      }
   }
}
