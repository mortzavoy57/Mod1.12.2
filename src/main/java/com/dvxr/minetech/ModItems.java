package com.dvxr.minetech;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(modid = MineTech.MODID)
public class ModItems {
    public static final Item TEST_ITEM = new Item()
            .setRegistryName(MineTech.MODID, "test_item")
            .setUnlocalizedName("test_item")
            .setCreativeTab(CreativeTabs.MISC);

    @SubscribeEvent
    public static void items(RegistryEvent.Register<Item> e) {
        e.getRegistry().register(TEST_ITEM);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void models(ModelRegistryEvent e) {
        ModelLoader.setCustomModelResourceLocation(TEST_ITEM, 0,
                new ModelResourceLocation(TEST_ITEM.getRegistryName(), "inventory"));
    }
}