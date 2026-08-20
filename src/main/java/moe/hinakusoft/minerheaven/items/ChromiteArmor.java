package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersArmor;
import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;

public class ChromiteArmor extends ItemArmor {
   public ChromiteArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.setCreativeTab(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.getItem() != MinersArmor.ChromiteHead && stack.getItem() != MinersArmor.ChromitePlate && stack.getItem() != MinersArmor.ChromiteBoots?(stack.getItem() == MinersArmor.ChromiteLegs?"miners:textures/models/armor/chromite_2.png":null):"miners:textures/models/armor/chromite_1.png";
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister reg) {
      if(this == MinersArmor.ChromiteHead || this == MinersArmor.ChromitePlate || this == MinersArmor.ChromiteLegs || this == MinersArmor.ChromiteBoots) {
         this.itemIcon = reg.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
      }

   }
}
