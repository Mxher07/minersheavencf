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

public class BlockModPortal extends BlockPortal {
   public BlockModPortal() {
      this.setLightLevel(1.0F);
   }

   @SideOnly(Side.CLIENT)
   public void registerBlockIcons(IIconRegister register) {
      this.blockIcon = register.registerIcon("miners:modPortal");
   }

   public boolean isOpaqueCube() {
      return true;
   }

   public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
      if(entity.riddenByEntity == null && entity.ridingEntity == null && entity instanceof EntityPlayerMP) {
         EntityPlayerMP player = (EntityPlayerMP)entity;
         if(player.timeUntilPortal > 0) {
            player.timeUntilPortal = 10;
         } else {
            player.timeUntilPortal = 10;
            MinecraftServer server = MinecraftServer.getServer();
            if(player.dimension != 10) {
               server.getConfigurationManager().transferPlayerToDimension(player, 10,
                     new MinersTeleporter(server.worldServerForDimension(10)));
            } else {
               server.getConfigurationManager().transferPlayerToDimension(player, 0,
                     new MinersTeleporter(server.worldServerForDimension(0)));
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
      for(int i = 0; i < 4; ++i) {
         double px = (double)x + random.nextFloat();
         double py = (double)y + random.nextFloat();
         double pz = (double)z + random.nextFloat();
         double vx = 0.0D;
         double vy = 0.0D;
         double vz = 0.0D;
         int dirX = random.nextInt(2) * 2 - 1;
         int dirZ = random.nextInt(2) * 2 - 1;
         px = (double)x + 0.5D + 0.25D * (double)dirX;
         vx = (double)(random.nextFloat() * (float)dirX) / 6.0D;
         pz = (double)z + 0.5D + 0.25D * (double)dirZ;
         vz = (double)(random.nextFloat() * (float)dirZ) / 6.0D;
         vy = ((double)random.nextFloat() - 0.5D) * 0.125D * 4.0D;
         world.spawnParticle("fireworksSpark", px, py, pz, vx, vy, vz);
      }
   }
}
