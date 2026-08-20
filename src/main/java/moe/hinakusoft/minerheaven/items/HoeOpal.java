package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Hoe;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.world.World;

public class HoeOpal extends Hoe {
   public HoeOpal(ToolMaterial p_i45343_1_, String name) {
      super(p_i45343_1_, name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      super.registerIcons(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public boolean onItemUse(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
      if(!par2EntityPlayer.canPlayerEdit(par4, par5, par6, par7, par1ItemStack)) {
         return false;
      } else {
         Block block = par3World.getBlock(par4, par5, par6);
         if(par7 == 0 || !par3World.getBlock(par4, par5 + 1, par6).isAir(par3World, par4, par5 + 1, par6) || block != Blocks.grass && block != Blocks.dirt) {
            return false;
         } else {
            Block block1 = Blocks.farmland;
            par3World.playSoundEffect((double)((float)par4 + 0.5F), (double)((float)par5 + 0.5F), (double)((float)par6 + 0.5F), block1.stepSound.getStepResourcePath(), (block1.stepSound.getVolume() + 1.0F) / 2.0F, block1.stepSound.getPitch() * 0.8F);
            if(par3World.isRemote) {
               return true;
            } else {
               par3World.setBlock(par4, par5, par6, block1);
               Block block2 = par3World.getBlock(par4 + 1, par5, par6);
               if(block2 == Blocks.grass || block2 == Blocks.dirt) {
                  par3World.setBlock(par4 + 1, par5, par6, block1);
               }

               Block block3 = par3World.getBlock(par4 - 1, par5, par6);
               if(block3 == Blocks.grass || block3 == Blocks.dirt) {
                  par3World.setBlock(par4 - 1, par5, par6, block1);
               }

               Block block4 = par3World.getBlock(par4, par5, par6 + 1);
               if(block4 == Blocks.grass || block4 == Blocks.dirt) {
                  par3World.setBlock(par4, par5, par6 + 1, block1);
               }

               Block block5 = par3World.getBlock(par4, par5, par6 - 1);
               if(block5 == Blocks.grass || block5 == Blocks.dirt) {
                  par3World.setBlock(par4, par5, par6 - 1, block1);
               }

               Block block6 = par3World.getBlock(par4 + 1, par5, par6 + 1);
               if(block6 == Blocks.grass || block6 == Blocks.dirt) {
                  par3World.setBlock(par4 + 1, par5, par6 + 1, block1);
               }

               Block block7 = par3World.getBlock(par4 - 1, par5, par6 - 1);
               if(block7 == Blocks.grass || block7 == Blocks.dirt) {
                  par3World.setBlock(par4 - 1, par5, par6 - 1, block1);
               }

               Block block8 = par3World.getBlock(par4 + 1, par5, par6 - 1);
               if(block8 == Blocks.grass || block8 == Blocks.dirt) {
                  par3World.setBlock(par4 + 1, par5, par6 - 1, block1);
               }

               Block block9 = par3World.getBlock(par4 - 1, par5, par6 + 1);
               if(block9 == Blocks.grass || block9 == Blocks.dirt) {
                  par3World.setBlock(par4 - 1, par5, par6 + 1, block1);
               }

               par1ItemStack.damageItem(1, par2EntityPlayer);
               return true;
            }
         }
      }
   }
}
