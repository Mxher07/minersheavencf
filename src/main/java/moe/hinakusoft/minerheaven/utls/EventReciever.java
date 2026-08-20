package moe.hinakusoft.minerheaven.utls;

import moe.hinakusoft.minerheaven.MinersArmor;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class EventReciever {
   boolean isMeshDone;
   MinersArmor armor = new MinersArmor();

   @SubscribeEvent
   public void onGameStart(PlayerTickEvent event) {
      this.handleHelmets(event.player);
      this.handleChestplates(event.player);
      this.handleLeggings(event.player);
      this.handleBoots(event.player);
   }
/*
   private void handleHelmets(EntityPlayer player) {
      if(player.func_82169_q(3) != null) {
         ItemStack helmets = player.func_82169_q(3);
         Item var10000 = helmets.func_77973_b();
         MinersArmor var10001 = this.armor;
         if(var10000 == MinersArmor.OpalHead) {
            player.func_70690_d(new PotionEffect(Potion.field_76422_e.field_76415_H, 5, 1));
         }
      }

   }

   private void handleChestplates(EntityPlayer player) {
      if(player.func_82169_q(2) != null) {
         ItemStack helmets = player.func_82169_q(2);
         Item var10000 = helmets.func_77973_b();
         MinersArmor var10001 = this.armor;
         if(var10000 == MinersArmor.OpalHead) {
            player.func_70690_d(new PotionEffect(Potion.field_76428_l.field_76415_H, 5, 2));
         }
      }

   }

   private void handleLeggings(EntityPlayer player) {
      if(player.func_82169_q(1) != null) {
         ItemStack helmets = player.func_82169_q(1);
         Item var10000 = helmets.func_77973_b();
         MinersArmor var10001 = this.armor;
         if(var10000 == MinersArmor.OpalHead) {
            player.func_70690_d(new PotionEffect(Potion.field_76424_c.field_76415_H, 5, 2));
         }
      }

   }

   private void handleBoots(EntityPlayer player) {
      if(player.func_82169_q(0) != null) {
         ItemStack helmets = player.func_82169_q(0);
         Item var10000 = helmets.func_77973_b();
         MinersArmor var10001 = this.armor;
         if(var10000 == MinersArmor.OpalHead) {
            player.func_70690_d(new PotionEffect(Potion.field_76430_j.field_76415_H, 5, 3));
         }
      }

   }
   */
   
   private void handleHelmets(EntityPlayer player) {
   if(player.getCurrentArmor(3) != null) {
      ItemStack helmets = player.getCurrentArmor(3);
      Item var10000 = helmets.getItem();
      MinersArmor var10001 = this.armor;
      if(var10000 == MinersArmor.OpalHead) {
         player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 5, 1));
      }
   }
}

private void handleChestplates(EntityPlayer player) {
   if(player.getCurrentArmor(2) != null) {
      ItemStack helmets = player.getCurrentArmor(2);
      Item var10000 = helmets.getItem();
      MinersArmor var10001 = this.armor;
      if(var10000 == MinersArmor.OpalHead) {
         player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 5, 2));
      }
   }
}

private void handleLeggings(EntityPlayer player) {
   if(player.getCurrentArmor(1) != null) {
      ItemStack helmets = player.getCurrentArmor(1);
      Item var10000 = helmets.getItem();
      MinersArmor var10001 = this.armor;
      if(var10000 == MinersArmor.OpalHead) {
         player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 5, 2));
      }
   }
}

private void handleBoots(EntityPlayer player) {
   if(player.getCurrentArmor(0) != null) {
      ItemStack helmets = player.getCurrentArmor(0);
      Item var10000 = helmets.getItem();
      MinersArmor var10001 = this.armor;
      if(var10000 == MinersArmor.OpalHead) {
         player.addPotionEffect(new PotionEffect(Potion.jump.id, 5, 3));
      }
   }
}
}
