package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Ingot;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;

public class IngotAmethyst extends Ingot {
   public IngotAmethyst(String name) {
      super(name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      super.registerIcons(icon);
   }
}
