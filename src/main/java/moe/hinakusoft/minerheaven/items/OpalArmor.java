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
      this.setCreativeTab(MinersHeaven.modTab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
      return stack.getItem() != MinersArmor.OpalHead && stack.getItem() != MinersArmor.OpalPlate && stack.getItem() != MinersArmor.OpalBoots?(stack.getItem() == MinersArmor.OpalLegs?"miners:textures/models/armor/opal_2.png":null):"miners:textures/models/armor/opal_1.png";
   }

   public void onArmorTick(World world, EntityPlayer player, ItemStack armor) {
      if(armor.getItem().equals(MinersArmor.OpalHead)) {
         player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 100, 1));
      }

      if(armor.getItem().equals(MinersArmor.OpalPlate)) {
         player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 100, 2));
      }

      if(armor.getItem().equals(MinersArmor.OpalLegs)) {
         player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 100, 2));
      }

      if(armor.getItem().equals(MinersArmor.OpalBoots)) {
         player.addPotionEffect(new PotionEffect(Potion.jump.id, 100, 3));
      }

   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister reg) {
      if(this == MinersArmor.OpalHead || this == MinersArmor.OpalPlate || this == MinersArmor.OpalLegs || this == MinersArmor.OpalBoots) {
         this.itemIcon = reg.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
      }

   }

   public ArmorProperties getProperties(EntityLivingBase player, ItemStack armor, DamageSource source, double damage, int slot) {
      return new ArmorProperties(0, 0.0D, 0);
   }

   public int getArmorDisplay(EntityPlayer player, ItemStack armor, int slot) {
      return 20;
   }

   public void damageArmor(EntityLivingBase entity, ItemStack stack, DamageSource source, int damage, int slot) {
      stack.damageItem((int)((double)damage / 0.5D), entity);
   }
}
