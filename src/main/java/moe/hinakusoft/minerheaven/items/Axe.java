package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.Item.ToolMaterial;

public class Axe extends ItemAxe {
   public Axe(ToolMaterial material, String name) {
      super(material);
      this.setCreativeTab(MinersHeaven.modTab);
      this.setUnlocalizedName(name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      this.itemIcon = icon.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
   }
}