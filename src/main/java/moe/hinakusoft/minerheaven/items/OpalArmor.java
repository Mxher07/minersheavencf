package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersArmor;
import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraftforge.common.ISpecialArmor.ArmorProperties;

public class OpalArmor extends ItemArmor implements ISpecialArmor {
   public OpalArmor(ArmorMaterial material, int render, int type) {
      super(material, render, type);
      this.func_77637_a(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.func_77973_b() != MinersArmor.OpalHead && stack.func_77973_b() != MinersArmor.OpalPlate && stack.func_77973_b() != MinersArmor.OpalBoots?(stack.func_77973_b() == MinersArmor.OpalLegs?"miners:textures/models/armor/opal_2.png":null):"miners:textures/models/armor/opal_1.png";
   }

   public void onArmorTick(World world, EntityPlayer player, ItemStack armor) {
      if(armor.func_77973_b().equals(MinersArmor.OpalHead)) {
         player.func_70690_d(new PotionEffect(Potion.field_76439_r.field_76415_H, 100, 1));
      }

      if(armor.func_77973_b().equals(MinersArmor.OpalPlate)) {
         player.func_70690_d(new PotionEffect(Potion.field_76428_l.field_76415_H, 100, 2));
      }

      if(armor.func_77973_b().equals(MinersArmor.OpalLegs)) {
         player.func_70690_d(new PotionEffect(Potion.field_76424_c.field_76415_H, 100, 2));
      }

      if(armor.func_77973_b().equals(MinersArmor.OpalBoots)) {
         player.func_70690_d(new PotionEffect(Potion.field_76430_j.field_76415_H, 100, 3));
      }

   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister reg) {
      if(this == MinersArmor.OpalHead || this == MinersArmor.OpalPlate || this == MinersArmor.OpalLegs || this == MinersArmor.OpalBoots) {
         this.field_77791_bV = reg.func_94245_a("miners:" + this.func_77658_a().substring(5));
      }

   }

   public ArmorProperties getProperties(EntityLivingBase player, ItemStack armor, DamageSource source, double damage, int slot) {
      return new ArmorProperties(0, 0.0D, 0);
   }

   public int getArmorDisplay(EntityPlayer player, ItemStack armor, int slot) {
      return 20;
   }

   public void damageArmor(EntityLivingBase entity, ItemStack stack, DamageSource source, int damage, int slot) {
      stack.func_77972_a((int)((double)damage / 0.5D), entity);
   }
}
