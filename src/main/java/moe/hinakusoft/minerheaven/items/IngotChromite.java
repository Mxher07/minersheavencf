package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Ingot;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;

public class IngotChromite extends Ingot {
   public IngotChromite(String name) {
      super(name);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      super.func_94581_a(icon);
   }
}
