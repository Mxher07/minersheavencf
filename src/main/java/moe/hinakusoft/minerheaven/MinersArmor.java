package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.items.AmethystArmor;
import moe.hinakusoft.minerheaven.items.BauxiteArmor;
import moe.hinakusoft.minerheaven.items.BronzeArmor;
import moe.hinakusoft.minerheaven.items.ChromiteArmor;
import moe.hinakusoft.minerheaven.items.FluoriteArmor;
import moe.hinakusoft.minerheaven.items.JadeArmor;
import moe.hinakusoft.minerheaven.items.LeadArmor;
import moe.hinakusoft.minerheaven.items.OpalArmor;
import moe.hinakusoft.minerheaven.items.PlatinumArmor;
import moe.hinakusoft.minerheaven.items.SilverArmor;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;

public class MinersArmor {
   private static int renderBauxite;
   private static int renderChromite;
   private static int renderBronze;
   private static int renderFluorite;
   private static int renderLead;
   private static int renderPlatinum;
   private static int renderSilver;
   private static int renderAmethyst;
   private static int renderJade;
   private static int renderOpal;

   public static Item BauxiteHead;
   public static Item BauxitePlate;
   public static Item BauxiteLegs;
   public static Item BauxiteBoots;
   public static Item ChromiteHead;
   public static Item ChromitePlate;
   public static Item ChromiteLegs;
   public static Item ChromiteBoots;
   public static Item FluoriteHead;
   public static Item FluoritePlate;
   public static Item FluoriteLegs;
   public static Item FluoriteBoots;
   public static Item LeadHead;
   public static Item LeadPlate;
   public static Item LeadLegs;
   public static Item LeadBoots;
   public static Item SilverHead;
   public static Item SilverPlate;
   public static Item SilverLegs;
   public static Item SilverBoots;
   public static Item BronzeHead;
   public static Item BronzePlate;
   public static Item BronzeLegs;
   public static Item BronzeBoots;
   public static Item PlatinumHead;
   public static Item PlatinumPlate;
   public static Item PlatinumLegs;
   public static Item PlatinumBoots;
   public static Item AmethystHead;
   public static Item AmethystPlate;
   public static Item AmethystLegs;
   public static Item AmethystBoots;
   public static Item JadeHead;
   public static Item JadePlate;
   public static Item JadeLegs;
   public static Item JadeBoots;
   public static Item OpalHead;
   public static Item OpalPlate;
   public static Item OpalLegs;
   public static Item OpalBoots;

   public static void registerArmor() {
      // Registration order matches the original release so numeric item IDs stay stable.
      // NOTE: lead uses the bronze material and jade the vanilla iron material,
      // exactly like the original mod.
      registerSet("Bauxite",
            new Item[]{new BauxiteArmor(ArmorMaterial.BAUXITEA, renderBauxite, 0),
                  new BauxiteArmor(ArmorMaterial.BAUXITEA, renderBauxite, 1),
                  new BauxiteArmor(ArmorMaterial.BAUXITEA, renderBauxite, 2),
                  new BauxiteArmor(ArmorMaterial.BAUXITEA, renderBauxite, 3)});
      registerSet("Chromite",
            new Item[]{new ChromiteArmor(ArmorMaterial.CHROMITEA, renderChromite, 0),
                  new ChromiteArmor(ArmorMaterial.CHROMITEA, renderChromite, 1),
                  new ChromiteArmor(ArmorMaterial.CHROMITEA, renderChromite, 2),
                  new ChromiteArmor(ArmorMaterial.CHROMITEA, renderChromite, 3)});
      registerSet("Fluorite",
            new Item[]{new FluoriteArmor(ArmorMaterial.FLUORITEA, renderFluorite, 0),
                  new FluoriteArmor(ArmorMaterial.FLUORITEA, renderFluorite, 1),
                  new FluoriteArmor(ArmorMaterial.FLUORITEA, renderFluorite, 2),
                  new FluoriteArmor(ArmorMaterial.FLUORITEA, renderFluorite, 3)});
      registerSet("Lead",
            new Item[]{new LeadArmor(ArmorMaterial.BRONZEA, renderLead, 0),
                  new LeadArmor(ArmorMaterial.BRONZEA, renderLead, 1),
                  new LeadArmor(ArmorMaterial.BRONZEA, renderLead, 2),
                  new LeadArmor(ArmorMaterial.BRONZEA, renderLead, 3)});
      registerSet("Silver",
            new Item[]{new SilverArmor(ArmorMaterial.SILVERA, renderSilver, 0),
                  new SilverArmor(ArmorMaterial.SILVERA, renderSilver, 1),
                  new SilverArmor(ArmorMaterial.SILVERA, renderSilver, 2),
                  new SilverArmor(ArmorMaterial.SILVERA, renderSilver, 3)});
      registerSet("Bronze",
            new Item[]{new BronzeArmor(ArmorMaterial.BRONZEA, renderBronze, 0),
                  new BronzeArmor(ArmorMaterial.BRONZEA, renderBronze, 1),
                  new BronzeArmor(ArmorMaterial.BRONZEA, renderBronze, 2),
                  new BronzeArmor(ArmorMaterial.BRONZEA, renderBronze, 3)});
      registerSet("Platinum",
            new Item[]{new PlatinumArmor(ArmorMaterial.PLATINUMA, renderPlatinum, 0),
                  new PlatinumArmor(ArmorMaterial.PLATINUMA, renderPlatinum, 1),
                  new PlatinumArmor(ArmorMaterial.PLATINUMA, renderPlatinum, 2),
                  new PlatinumArmor(ArmorMaterial.PLATINUMA, renderPlatinum, 3)});
      registerSet("Amethyst",
            new Item[]{new AmethystArmor(ArmorMaterial.AMETHYSTA, renderAmethyst, 0),
                  new AmethystArmor(ArmorMaterial.AMETHYSTA, renderAmethyst, 1),
                  new AmethystArmor(ArmorMaterial.AMETHYSTA, renderAmethyst, 2),
                  new AmethystArmor(ArmorMaterial.AMETHYSTA, renderAmethyst, 3)});
      registerSet("Jade",
            new Item[]{new JadeArmor(ItemArmor.ArmorMaterial.IRON, renderJade, 0),
                  new JadeArmor(ItemArmor.ArmorMaterial.IRON, renderJade, 1),
                  new JadeArmor(ItemArmor.ArmorMaterial.IRON, renderJade, 2),
                  new JadeArmor(ItemArmor.ArmorMaterial.IRON, renderJade, 3)});
      registerSet("Opal",
            new Item[]{new OpalArmor(ArmorMaterial.OPALA, renderOpal, 0),
                  new OpalArmor(ArmorMaterial.OPALA, renderOpal, 1),
                  new OpalArmor(ArmorMaterial.OPALA, renderOpal, 2),
                  new OpalArmor(ArmorMaterial.OPALA, renderOpal, 3)});
   }

   /** Names, registers and exposes one armor set (helmet, chestplate, leggings, boots). */
   private static void registerSet(String name, Item[] pieces) {
      String[] piecePrefixes = {"head", "body", "legs", "boots"};
      String[] fieldNames = {name + "Head", name + "Plate", name + "Legs", name + "Boots"};
      for (int i = 0; i < pieces.length; i++) {
         pieces[i].setUnlocalizedName(piecePrefixes[i] + name);
         GameRegistry.registerItem(pieces[i], pieces[i].getUnlocalizedName());
         try {
            MinersArmor.class.getField(fieldNames[i]).set(null, pieces[i]);
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Missing field MinersArmor." + fieldNames[i], e);
         }
      }
   }

   static {
      renderBauxite = MinersHeaven.proxy.addArmor("bauxite");
      renderChromite = MinersHeaven.proxy.addArmor("chromite");
      renderBronze = MinersHeaven.proxy.addArmor("bronze");
      renderFluorite = MinersHeaven.proxy.addArmor("fluorite");
      renderLead = MinersHeaven.proxy.addArmor("lead");
      renderPlatinum = MinersHeaven.proxy.addArmor("platinum");
      renderSilver = MinersHeaven.proxy.addArmor("silver");
      renderAmethyst = MinersHeaven.proxy.addArmor("amethyst");
      renderJade = MinersHeaven.proxy.addArmor("jade");
      renderOpal = MinersHeaven.proxy.addArmor("opal");
   }
}
