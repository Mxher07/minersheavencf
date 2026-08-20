package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersItem;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class TabMinersHeaven extends CreativeTabs {
   public TabMinersHeaven(String lable) {
      super(lable);
   }

   @SideOnly(Side.CLIENT)
   public Item getTabIconItem() {
      return MinersItem.Pplatinum;
   }
}
