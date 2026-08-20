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
/*
public class AmethystArmor extends ItemArmor {
   public AmethystArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.func_77637_a(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.func_77973_b() != MinersArmor.AmethystHead && stack.func_77973_b() != MinersArmor.AmethystPlate && stack.func_77973_b() != MinersArmor.AmethystBoots?(stack.func_77973_b() == MinersArmor.AmethystLegs?"miners:textures/models/armor/amethyst_2.png":null):"miners:textures/models/armor/amethyst_1.png";
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister reg) {
      if(this == MinersArmor.AmethystHead || this == MinersArmor.AmethystPlate || this == MinersArmor.AmethystLegs || this == MinersArmor.AmethystBoots) {
         this.field_77791_bV = reg.func_94245_a("miners:" + this.func_77658_a().substring(5));
      }

   }
}
*/

public class AmethystArmor extends ItemArmor {
   public AmethystArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.setCreativeTab(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.getItem() != MinersArmor.AmethystHead && stack.getItem() != MinersArmor.AmethystPlate && stack.getItem() != MinersArmor.AmethystBoots?(stack.getItem() == MinersArmor.AmethystLegs?"miners:textures/models/armor/amethyst_2.png":null):"miners:textures/models/armor/amethyst_1.png";
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister reg) {
      if(this == MinersArmor.AmethystHead || this == MinersArmor.AmethystPlate || this == MinersArmor.AmethystLegs || this == MinersArmor.AmethystBoots) {
         this.itemIcon = reg.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
      }
   }
}