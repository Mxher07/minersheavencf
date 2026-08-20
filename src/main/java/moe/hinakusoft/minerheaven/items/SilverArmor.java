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

public class SilverArmor extends ItemArmor {
   public SilverArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.func_77637_a(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.func_77973_b() != MinersArmor.SilverHead && stack.func_77973_b() != MinersArmor.SilverPlate && stack.func_77973_b() != MinersArmor.SilverBoots?(stack.func_77973_b() == MinersArmor.SilverLegs?"miners:textures/models/armor/silver_2.png":null):"miners:textures/models/armor/silver_1.png";
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister reg) {
      if(this == MinersArmor.SilverHead || this == MinersArmor.SilverPlate || this == MinersArmor.SilverLegs || this == MinersArmor.SilverBoots) {
         this.field_77791_bV = reg.func_94245_a("miners:" + this.func_77658_a().substring(5));
      }

   }
}
