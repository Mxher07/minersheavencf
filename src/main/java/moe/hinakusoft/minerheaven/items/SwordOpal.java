package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Sword;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;

public class SwordOpal extends Sword {
   public SwordOpal(ToolMaterial p_i45356_1_, String name) {
      super(p_i45356_1_, name);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      super.func_94581_a(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity entity) {
      entity.func_70015_d(5);
      entity.field_70181_x = 2.0D;
      return true;
   }
}
