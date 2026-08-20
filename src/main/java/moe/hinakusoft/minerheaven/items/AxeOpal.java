package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Axe;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.world.World;

public class AxeOpal extends Axe {
   public AxeOpal(ToolMaterial p_i45327_1_, String name) {
      super(p_i45327_1_, name);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      super.func_94581_a(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public boolean func_150894_a(ItemStack p_150894_1_, World p_150894_2_, Block p_150894_3_, int p_150894_4_, int p_150894_5_, int p_150894_6_, EntityLivingBase p_150894_7_) {
      super.func_150894_a(p_150894_1_, p_150894_2_, p_150894_3_, p_150894_4_, p_150894_5_, p_150894_6_, p_150894_7_);
      if(p_150894_3_ == Blocks.field_150364_r || p_150894_3_ == Blocks.field_150363_s) {
         int rndInt = p_150894_2_.field_73012_v.nextInt(100) + 1;
         if(rndInt <= 35) {
            p_150894_3_.func_149697_b(p_150894_2_, p_150894_4_, p_150894_5_, p_150894_6_, 0, 0);
         }
      }

      return true;
   }
}
