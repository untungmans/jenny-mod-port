/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapData$MapInfo
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package com.schnurritv.sexmod;

import java.io.InputStream;
import java.util.List;
import java.util.Scanner;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;

/*
 * Renamed from com.schnurritv.sexmod.e
 */
public class e_0
extends ItemMap {
    public static final e_0 a = new e_0();

    public static ItemStack a(World world, double d2, double d3, byte by, boolean bl2, boolean bl3) {
        ItemStack itemStack = new ItemStack((Item)a, 1, world.func_72841_b("map"));
        String string = "map_" + itemStack.func_77960_j();
        MapData mapData = new MapData(string);
        world.func_72823_a(string, (WorldSavedData)mapData);
        mapData.field_76197_d = by;
        mapData.func_176054_a(d2, d3, (int)mapData.field_76197_d);
        mapData.field_76200_c = world.field_73011_w.getDimension();
        mapData.field_186210_e = bl2;
        mapData.field_191096_f = bl3;
        mapData.func_76185_a();
        e_0 e_02 = (e_0)itemStack.func_77973_b();
        List list = world.func_73046_m().func_184103_al().func_181057_v();
        try {
            if (list.size() == 0) {
                return itemStack;
            }
        }
        catch (RuntimeException runtimeException) {
            throw e_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = (EntityPlayer)list.get(0);
        try {
            if (entityPlayer != null) {
                e_02.func_77872_a(world, (Entity)entityPlayer, mapData);
            }
        }
        catch (RuntimeException runtimeException) {
            throw e_0.a(runtimeException);
        }
        return itemStack;
    }

    @SideOnly(value=Side.CLIENT)
    InputStream b() throws Exception {
        return Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("sexmod", "textures/colors.txt")).func_110527_b();
    }

    public void func_77872_a(World world, Entity entity, MapData mapData) {
        int n2 = 128;
        MapData.MapInfo mapInfo = mapData.func_82568_a((EntityPlayer)entity);
        InputStream inputStream = null;
        if (world.field_72995_K) {
            try {
                inputStream = this.b();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        try {
            if (inputStream == null) {
                return;
            }
        }
        catch (Exception exception) {
            throw e_0.a(exception);
        }
        try {
            int n3;
            Scanner scanner = new Scanner(inputStream);
            int[] nArray = new int[16385];
            int n4 = 0;
            while (scanner.hasNextInt()) {
                n3 = scanner.nextInt();
                try {
                    nArray[n4++] = n3;
                    if (n4 < nArray.length) continue;
                    break;
                }
                catch (Exception exception) {
                    throw e_0.a(exception);
                }
            }
            for (n3 = 0; n3 < n2; ++n3) {
                try {
                    for (int j = 0; j < n2; ++j) {
                        mapData.field_76198_e[n3 + j * n2] = (byte)nArray[n3 + j * n2];
                        mapInfo.func_176102_a(n3, j);
                    }
                    continue;
                }
                catch (Exception exception) {
                    throw e_0.a(exception);
                }
            }
            scanner.close();
            inputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a() {
        a.setRegistryName("sexmod", "item_map_secret");
        a.func_77655_b("item_map_secret");
        MinecraftForge.EVENT_BUS.register(e_0.class);
    }

    @SubscribeEvent
    public static void a(RegistryEvent.Register<Item> register) {
        register.getRegistry().register((IForgeRegistryEntry)a);
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public static void a(ModelRegistryEvent modelRegistryEvent) {
        ModelLoader.setCustomModelResourceLocation((Item)a, (int)0, (ModelResourceLocation)new ModelResourceLocation("sexmod:item_map_secret"));
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

