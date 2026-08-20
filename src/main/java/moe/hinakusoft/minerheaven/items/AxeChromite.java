package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Axe;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item.ToolMaterial;

public class AxeChromite extends Axe {
   public AxeChromite(ToolMaterial p_i45327_1_, String name) {
      super(p_i45327_1_, name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      super.registerIcons(icon);
   }
}
