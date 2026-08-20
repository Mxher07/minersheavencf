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

public class PlatinumArmor extends ItemArmor {
   public PlatinumArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.setCreativeTab(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.getItem() != MinersArmor.PlatinumHead && stack.getItem() != MinersArmor.PlatinumPlate && stack.getItem() != MinersArmor.PlatinumBoots?(stack.getItem() == MinersArmor.PlatinumLegs?"miners:textures/models/armor/platinum_2.png":null):"miners:textures/models/armor/platinum_1.png";
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister reg) {
      if(this == MinersArmor.PlatinumHead || this == MinersArmor.PlatinumPlate || this == MinersArmor.PlatinumLegs || this == MinersArmor.PlatinumBoots) {
         this.itemIcon = reg.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
      }

   }
}
