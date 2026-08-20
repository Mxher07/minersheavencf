package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.Item.ToolMaterial;
/*
public class Axe extends ItemAxe {
   public Axe(ToolMaterial p_i45327_1_, String name) {
      super(p_i45327_1_);
      this.func_77637_a(MinersHeaven.modTab);
      this.func_77655_b(name);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      this.field_77791_bV = icon.func_94245_a("miners:" + this.func_77658_a().substring(5));
   }
}
*/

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