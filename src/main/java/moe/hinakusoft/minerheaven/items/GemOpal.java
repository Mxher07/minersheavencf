package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class GemOpal extends Item {
   public GemOpal(String name) {
      this.setUnlocalizedName(name);
      this.setCreativeTab(MinersHeaven.modTab);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      this.itemIcon = icon.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }
}
