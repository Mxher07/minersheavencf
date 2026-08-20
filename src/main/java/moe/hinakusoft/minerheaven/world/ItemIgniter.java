package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraft.world.World;

public class ItemIgniter extends Item {

   /** Offsets (relative to the ignited position) cleared before a portal frame is built. */
   private static final int[][] PORTAL_CLEAR_OFFSETS = {
      {0, 0, 1}, {0, 0, 2}, {1, 0, 1}, {1, 0, 2}, {1, 0, 0}, {2, 0, 0}, {2, 0, 1},
      {0, 0, -1}, {0, 0, -2}, {-1, 0, -1}, {-1, 0, -2}, {-1, 0, 0}, {-2, 0, 0}, {-2, 0, -1},
      {-1, 0, 1}, {1, 0, -1}, {1, 0, -2}, {-2, 0, 1}, {2, 0, -1}, {-1, 0, 2},
      {0, -1, 0}, {0, 0, 0}
   };

   public ItemIgniter() {
      this.maxStackSize = 1;
      this.setMaxDamage(64);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister reg) {
      this.itemIcon = reg.registerIcon("miners:Igniter");
   }

   public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ) {
      ForgeDirection facing = ForgeDirection.getOrientation(side);
      int targetX = x + facing.offsetX;
      int targetY = y + facing.offsetY;
      int targetZ = z + facing.offsetZ;

      if(!player.canPlayerEdit(targetX, targetY, targetZ, side, stack)) {
         return false;
      }

      if(world.isAirBlock(targetX, targetY, targetZ)) {
         this.playIgniteSound(world, targetX, targetY, targetZ);
         world.setBlock(targetX, targetY, targetZ, MinersDimension.portalFire);
      }

      Block below = world.getBlock(targetX, targetY - 1, targetZ);
      if(below == Blocks.diamond_block) {
         this.buildModPortalFrame(world, targetX, targetY, targetZ);
      } else if(this.isQuartzPad(world, targetX, targetY, targetZ)) {
         this.buildOldPortalFrame(world, targetX, targetY, targetZ);
      }

      stack.damageItem(1, player);
      return true;
   }

   /** Lights the Miner's Heaven portal on a diamond block. */
   private void buildModPortalFrame(World world, int x, int y, int z) {
      this.playPortalSounds(world, x, y, z);
      this.clearPortalArea(world, x, y, z);

      // Corner pillars and floor marker
      world.setBlock(x, y - 1, z, Blocks.quartz_block);
      world.setBlock(x, y + 2, z, Blocks.quartz_block);
      world.setBlock(x + 2, y, z + 2, Blocks.quartz_block);
      world.setBlock(x - 2, y, z + 2, Blocks.quartz_block);
      world.setBlock(x + 2, y, z - 2, Blocks.quartz_block);
      world.setBlock(x - 2, y, z - 2, Blocks.quartz_block);
      world.setBlock(x + 2, y + 1, z + 2, Blocks.quartz_block);
      world.setBlock(x - 2, y + 1, z + 2, Blocks.quartz_block);
      world.setBlock(x + 2, y + 1, z - 2, Blocks.quartz_block);
      world.setBlock(x - 2, y + 1, z - 2, Blocks.quartz_block);
      world.setBlock(x + 2, y + 2, z + 2, Blocks.glowstone);
      world.setBlock(x - 2, y + 2, z + 2, Blocks.glowstone);
      world.setBlock(x + 2, y + 2, z - 2, Blocks.glowstone);
      world.setBlock(x - 2, y + 2, z - 2, Blocks.glowstone);

      // Portal column
      world.setBlock(x, y, z, MinersDimension.modPortal, 0, 2);
      world.setBlock(x, y + 1, z, MinersDimension.modPortal, 0, 2);

      // Portal crown
      world.setBlock(x, y + 2, z + 1, Blocks.glowstone);
      world.setBlock(x + 1, y + 2, z, Blocks.glowstone);
      world.setBlock(x - 1, y + 2, z, Blocks.glowstone);
      world.setBlock(x, y + 2, z - 1, Blocks.glowstone);
   }

   /** Relights the legacy Miner's Heaven portal on a quartz pad. */
   private void buildOldPortalFrame(World world, int x, int y, int z) {
      this.playPortalSounds(world, x, y, z);
      this.clearPortalArea(world, x, y, z);

      world.setBlock(x, y - 1, z, Blocks.quartz_block);
      world.setBlock(x, y + 2, z, Blocks.quartz_block);

      // Portal column
      world.setBlock(x, y, z, MinersDimension.oldPortal, 0, 2);
      world.setBlock(x, y + 1, z, MinersDimension.oldPortal, 0, 2);

      // Portal crown
      world.setBlock(x, y + 2, z + 1, Blocks.quartz_block);
      world.setBlock(x + 1, y + 2, z, Blocks.quartz_block);
      world.setBlock(x - 1, y + 2, z, Blocks.quartz_block);
      world.setBlock(x, y + 2, z - 1, Blocks.quartz_block);
   }

   private boolean isQuartzPad(World world, int x, int y, int z) {
      return world.getBlock(x, y - 1, z) == Blocks.quartz_block
          && world.getBlock(x + 1, y - 1, z) == Blocks.quartz_block
          && world.getBlock(x - 1, y - 1, z) == Blocks.quartz_block
          && world.getBlock(x, y - 1, z + 1) == Blocks.quartz_block
          && world.getBlock(x, y - 1, z - 1) == Blocks.quartz_block;
   }

   private void clearPortalArea(World world, int x, int y, int z) {
      for(int i = 0; i < PORTAL_CLEAR_OFFSETS.length; ++i) {
         int[] offset = PORTAL_CLEAR_OFFSETS[i];
         world.setBlockToAir(x + offset[0], y + offset[1], z + offset[2]);
      }
   }

   private void playIgniteSound(World world, int x, int y, int z) {
      world.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D,
         "fire.ignite", 1.0F, itemRand.nextFloat() * 0.4F + 0.8F);
   }

   private void playPortalSounds(World world, int x, int y, int z) {
      this.playIgniteSound(world, x, y, z);
      world.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D,
         "ambient.cave.cave", 1.0F, itemRand.nextFloat() * 0.4F + 0.8F);
   }
}
