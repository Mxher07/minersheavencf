package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;

public class Sword extends ItemSword {
   public Sword(ToolMaterial p_i45356_1_, String name) {
      super(p_i45356_1_);
      this.setCreativeTab(MinersHeaven.modTab);
      this.setUnlocalizedName(name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      this.itemIcon = icon.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
   }
}
