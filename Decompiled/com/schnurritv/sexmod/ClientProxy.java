/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.command.ICommand
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.World
 *  net.minecraftforge.client.ClientCommandHandler
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLPostInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 *  net.minecraftforge.fml.common.network.IGuiHandler
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.CommonProxy;
import com.schnurritv.sexmod.M;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.aa;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b3;
import com.schnurritv.sexmod.bH;
import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bc_0;
import com.schnurritv.sexmod.bz_0;
import com.schnurritv.sexmod.c4;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cZ;
import com.schnurritv.sexmod.ca;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.ck_0;
import com.schnurritv.sexmod.cl;
import com.schnurritv.sexmod.ct;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.command.ICommand;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public class ClientProxy
extends CommonProxy {
    public static KeyBinding[] keyBindings;

    @Override
    public void postInit(FMLPostInitializationEvent fMLPostInitializationEvent) throws IOException {
    }

    @Override
    public void preInitRegistries(FMLPreInitializationEvent fMLPreInitializationEvent) {
        super.preInitRegistries(fMLPreInitializationEvent);
        bc_0.a();
    }

    @Override
    public void initRegistries(FMLInitializationEvent fMLInitializationEvent) throws IOException {
        keyBindings = new KeyBinding[2];
        ClientProxy.keyBindings[0] = new KeyBinding("Interact with your goblin", 34, "Sex mod");
        ClientProxy.keyBindings[1] = new KeyBinding("open character customisation menu", 76, "Sex mod");
        for (KeyBinding keyBinding : keyBindings) {
            ClientRegistry.registerKeyBinding((KeyBinding)keyBinding);
        }
        Main.setConfigs();
        az_0.a();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)Main.instance, (IGuiHandler)new bz_0());
        cl.a(true);
        at_0.b();
        Minecraft minecraft = Minecraft.func_71410_x();
        RenderManager renderManager = minecraft.func_175598_ae();
        b b10 = new b();
        renderManager.func_188391_a((Entity)new ck_0((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new ca((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new cZ((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new bH((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new bO((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new bH((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new c4((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new c9((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new ca_0((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        renderManager.func_188391_a((Entity)new ct((World)b10), 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        b3.b = new b3();
        ClientCommandHandler.instance.func_71560_a((ICommand)aa.a);
        ClientCommandHandler.instance.func_71560_a((ICommand)M.a);
    }
}

