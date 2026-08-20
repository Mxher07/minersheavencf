package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.Item.ToolMaterial;

public class Shovel extends ItemSpade {
   public Shovel(ToolMaterial p_i45353_1_, String name) {
      super(p_i45353_1_);
      this.func_77637_a(MinersHeaven.modTab);
      this.func_77655_b(name);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      this.field_77791_bV = icon.func_94245_a("miners:" + this.func_77658_a().substring(5));
   }
}
