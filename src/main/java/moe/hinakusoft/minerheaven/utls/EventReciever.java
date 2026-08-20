package moe.hinakusoft.minerheaven.utls;

import moe.hinakusoft.minerheaven.MinersArmor;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class EventReciever {
   @SubscribeEvent
   public void onPlayerTick(PlayerTickEvent event) {
      this.handleArmor(event.player);
   }

   private void handleArmor(EntityPlayer player) {
      ItemStack helmet = player.getCurrentArmor(3);
      if(helmet != null && helmet.getItem() == MinersArmor.OpalHead) {
         player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 5, 1));
      }

      ItemStack chestplate = player.getCurrentArmor(2);
      if(chestplate != null && chestplate.getItem() == MinersArmor.OpalPlate) {
         player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 5, 2));
      }

      ItemStack leggings = player.getCurrentArmor(1);
      if(leggings != null && leggings.getItem() == MinersArmor.OpalLegs) {
         player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 5, 2));
      }

      ItemStack boots = player.getCurrentArmor(0);
      if(boots != null && boots.getItem() == MinersArmor.OpalBoots) {
         player.addPotionEffect(new PotionEffect(Potion.jump.id, 5, 3));
      }
   }
}
