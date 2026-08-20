package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.ServerProxy;
import cpw.mods.fml.client.registry.RenderingRegistry;

public class ClientProxy extends ServerProxy {
   public int addArmor(String armor) {
      return RenderingRegistry.addNewArmourRendererPrefix(armor);
   }
}
