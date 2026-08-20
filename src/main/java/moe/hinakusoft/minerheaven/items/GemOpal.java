package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class GemOpal extends Item {
   public GemOpal(String name) {
      this.func_77655_b(name);
      this.func_77637_a(MinersHeaven.modTab);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      this.field_77791_bV = icon.func_94245_a("miners:" + this.func_77658_a().substring(5));
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }
}
