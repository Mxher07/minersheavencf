package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemIgniter extends Item {
   public ItemIgniter() {
      this.field_77777_bU = 1;
      this.func_77656_e(64);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister reg) {
      this.field_77791_bV = reg.func_94245_a("miners:Igniter");
   }

   public boolean func_77648_a(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
      if(par7 == 0) {
         --par5;
      }

      if(par7 == 1) {
         ++par5;
      }

      if(par7 == 2) {
         --par6;
      }

      if(par7 == 3) {
         ++par6;
      }

      if(par7 == 4) {
         --par4;
      }

      if(par7 == 5) {
         ++par4;
      }

      if(!par2EntityPlayer.func_82247_a(par4, par5, par6, par7, par1ItemStack)) {
         return false;
      } else {
         if(par3World.func_147437_c(par4, par5, par6)) {
            par3World.func_72908_a((double)par4 + 0.5D, (double)par5 + 0.5D, (double)par6 + 0.5D, "fire.ignite", 1.0F, field_77697_d.nextFloat() * 0.4F + 0.8F);
            par3World.func_147449_b(par4, par5, par6, MinersDimension.portalFire);
         }

         if(par3World.func_147439_a(par4, par5 - 1, par6) == Blocks.field_150484_ah) {
            par3World.func_72908_a((double)par4 + 0.5D, (double)par5 + 0.5D, (double)par6 + 0.5D, "fire.ignite", 1.0F, field_77697_d.nextFloat() * 0.4F + 0.8F);
            par3World.func_72908_a((double)par4 + 0.5D, (double)par5 + 0.5D, (double)par6 + 0.5D, "ambient.cave.cave", 1.0F, field_77697_d.nextFloat() * 0.4F + 0.8F);
            par3World.func_147468_f(par4, par5, par6 + 1);
            par3World.func_147468_f(par4, par5, par6 + 2);
            par3World.func_147468_f(par4 + 1, par5, par6 + 1);
            par3World.func_147468_f(par4 + 1, par5, par6 + 2);
            par3World.func_147468_f(par4 + 1, par5, par6);
            par3World.func_147468_f(par4 + 2, par5, par6);
            par3World.func_147468_f(par4 + 2, par5, par6 + 1);
            par3World.func_147468_f(par4, par5, par6 - 1);
            par3World.func_147468_f(par4, par5, par6 - 2);
            par3World.func_147468_f(par4 - 1, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 - 2);
            par3World.func_147468_f(par4 - 1, par5, par6);
            par3World.func_147468_f(par4 - 2, par5, par6);
            par3World.func_147468_f(par4 - 2, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 + 1);
            par3World.func_147468_f(par4 + 1, par5, par6 - 1);
            par3World.func_147468_f(par4 + 1, par5, par6 - 2);
            par3World.func_147468_f(par4 - 2, par5, par6 + 1);
            par3World.func_147468_f(par4 + 2, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 + 2);
            par3World.func_147468_f(par4, par5 - 1, par6);
            par3World.func_147468_f(par4, par5, par6);
            par3World.func_147449_b(par4, par5 - 1, par6, Blocks.field_150371_ca);
            par3World.func_147449_b(par4, par5 + 2, par6, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 2, par5, par6 + 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 - 2, par5, par6 + 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 2, par5, par6 - 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 - 2, par5, par6 - 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 2, par5 + 1, par6 + 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 - 2, par5 + 1, par6 + 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 2, par5 + 1, par6 - 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 - 2, par5 + 1, par6 - 2, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 2, par5 + 2, par6 + 2, Blocks.field_150426_aN);
            par3World.func_147449_b(par4 - 2, par5 + 2, par6 + 2, Blocks.field_150426_aN);
            par3World.func_147449_b(par4 + 2, par5 + 2, par6 - 2, Blocks.field_150426_aN);
            par3World.func_147449_b(par4 - 2, par5 + 2, par6 - 2, Blocks.field_150426_aN);
            par3World.func_147465_d(par4, par5, par6, MinersDimension.modPortal, 0, 2);
            par3World.func_147465_d(par4, par5 + 1, par6, MinersDimension.modPortal, 0, 2);
            par3World.func_147449_b(par4, par5 + 2, par6 + 1, Blocks.field_150426_aN);
            par3World.func_147449_b(par4 + 1, par5 + 2, par6, Blocks.field_150426_aN);
            par3World.func_147449_b(par4 - 1, par5 + 2, par6, Blocks.field_150426_aN);
            par3World.func_147449_b(par4, par5 + 2, par6 - 1, Blocks.field_150426_aN);
         }

         if(par3World.func_147439_a(par4, par5 - 1, par6) == Blocks.field_150371_ca && par3World.func_147439_a(par4 + 1, par5 - 1, par6) == Blocks.field_150371_ca && par3World.func_147439_a(par4 - 1, par5 - 1, par6) == Blocks.field_150371_ca && par3World.func_147439_a(par4, par5 - 1, par6 + 1) == Blocks.field_150371_ca && par3World.func_147439_a(par4, par5 - 1, par6 - 1) == Blocks.field_150371_ca) {
            par3World.func_72908_a((double)par4 + 0.5D, (double)par5 + 0.5D, (double)par6 + 0.5D, "fire.ignite", 1.0F, field_77697_d.nextFloat() * 0.4F + 0.8F);
            par3World.func_72908_a((double)par4 + 0.5D, (double)par5 + 0.5D, (double)par6 + 0.5D, "ambient.cave.cave", 1.0F, field_77697_d.nextFloat() * 0.4F + 0.8F);
            par3World.func_147468_f(par4, par5, par6 + 1);
            par3World.func_147468_f(par4, par5, par6 + 2);
            par3World.func_147468_f(par4 + 1, par5, par6 + 1);
            par3World.func_147468_f(par4 + 1, par5, par6 + 2);
            par3World.func_147468_f(par4 + 1, par5, par6);
            par3World.func_147468_f(par4 + 2, par5, par6);
            par3World.func_147468_f(par4 + 2, par5, par6 + 1);
            par3World.func_147468_f(par4, par5, par6 - 1);
            par3World.func_147468_f(par4, par5, par6 - 2);
            par3World.func_147468_f(par4 - 1, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 - 2);
            par3World.func_147468_f(par4 - 1, par5, par6);
            par3World.func_147468_f(par4 - 2, par5, par6);
            par3World.func_147468_f(par4 - 2, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 + 1);
            par3World.func_147468_f(par4 + 1, par5, par6 - 1);
            par3World.func_147468_f(par4 + 1, par5, par6 - 2);
            par3World.func_147468_f(par4 - 2, par5, par6 + 1);
            par3World.func_147468_f(par4 + 2, par5, par6 - 1);
            par3World.func_147468_f(par4 - 1, par5, par6 + 2);
            par3World.func_147468_f(par4, par5 - 1, par6);
            par3World.func_147468_f(par4, par5, par6);
            par3World.func_147449_b(par4, par5 - 1, par6, Blocks.field_150371_ca);
            par3World.func_147449_b(par4, par5 + 2, par6, Blocks.field_150371_ca);
            par3World.func_147465_d(par4, par5, par6, MinersDimension.oldPortal, 0, 2);
            par3World.func_147465_d(par4, par5 + 1, par6, MinersDimension.oldPortal, 0, 2);
            par3World.func_147449_b(par4, par5 + 2, par6 + 1, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 + 1, par5 + 2, par6, Blocks.field_150371_ca);
            par3World.func_147449_b(par4 - 1, par5 + 2, par6, Blocks.field_150371_ca);
            par3World.func_147449_b(par4, par5 + 2, par6 - 1, Blocks.field_150371_ca);
         }

         par1ItemStack.func_77972_a(1, par2EntityPlayer);
         return true;
      }
   }
}
