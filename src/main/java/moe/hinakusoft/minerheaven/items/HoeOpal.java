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
   public void func_94581_a(IIconRegister icon) {
      super.func_94581_a(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public boolean func_77648_a(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
      if(!par2EntityPlayer.func_82247_a(par4, par5, par6, par7, par1ItemStack)) {
         return false;
      } else {
         Block block = par3World.func_147439_a(par4, par5, par6);
         if(par7 == 0 || !par3World.func_147439_a(par4, par5 + 1, par6).isAir(par3World, par4, par5 + 1, par6) || block != Blocks.field_150349_c && block != Blocks.field_150346_d) {
            return false;
         } else {
            Block block1 = Blocks.field_150458_ak;
            par3World.func_72908_a((double)((float)par4 + 0.5F), (double)((float)par5 + 0.5F), (double)((float)par6 + 0.5F), block1.field_149762_H.func_150498_e(), (block1.field_149762_H.func_150497_c() + 1.0F) / 2.0F, block1.field_149762_H.func_150494_d() * 0.8F);
            if(par3World.field_72995_K) {
               return true;
            } else {
               par3World.func_147449_b(par4, par5, par6, block1);
               Block block2 = par3World.func_147439_a(par4 + 1, par5, par6);
               if(block2 == Blocks.field_150349_c || block2 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 + 1, par5, par6, block1);
               }

               Block block3 = par3World.func_147439_a(par4 - 1, par5, par6);
               if(block3 == Blocks.field_150349_c || block3 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 - 1, par5, par6, block1);
               }

               Block block4 = par3World.func_147439_a(par4, par5, par6 + 1);
               if(block4 == Blocks.field_150349_c || block4 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4, par5, par6 + 1, block1);
               }

               Block block5 = par3World.func_147439_a(par4, par5, par6 - 1);
               if(block5 == Blocks.field_150349_c || block5 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4, par5, par6 - 1, block1);
               }

               Block block6 = par3World.func_147439_a(par4 + 1, par5, par6 + 1);
               if(block6 == Blocks.field_150349_c || block6 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 + 1, par5, par6 + 1, block1);
               }

               Block block7 = par3World.func_147439_a(par4 - 1, par5, par6 - 1);
               if(block7 == Blocks.field_150349_c || block7 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 - 1, par5, par6 - 1, block1);
               }

               Block block8 = par3World.func_147439_a(par4 + 1, par5, par6 - 1);
               if(block8 == Blocks.field_150349_c || block8 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 + 1, par5, par6 - 1, block1);
               }

               Block block9 = par3World.func_147439_a(par4 - 1, par5, par6 + 1);
               if(block9 == Blocks.field_150349_c || block9 == Blocks.field_150346_d) {
                  par3World.func_147449_b(par4 - 1, par5, par6 + 1, block1);
               }

               par1ItemStack.func_77972_a(1, par2EntityPlayer);
               return true;
            }
         }
      }
   }
}
