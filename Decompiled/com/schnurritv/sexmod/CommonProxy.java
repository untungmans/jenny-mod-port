/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.IWorldGenerator
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLPostInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 *  net.minecraftforge.fml.common.network.IGuiHandler
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 *  net.minecraftforge.fml.common.registry.GameRegistry
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.K;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.ag;
import com.schnurritv.sexmod.ai_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.bb_0;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bz_0;
import com.schnurritv.sexmod.c0;
import com.schnurritv.sexmod.cl;
import com.schnurritv.sexmod.e_0;
import com.schnurritv.sexmod.g_0;
import com.schnurritv.sexmod.m_0;
import com.schnurritv.sexmod.r_0;
import com.schnurritv.sexmod.s_0;
import com.schnurritv.sexmod.t_0;
import java.io.IOException;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class CommonProxy {
    public void preInitRegistries(FMLPreInitializationEvent fMLPreInitializationEvent) {
        GameRegistry.registerWorldGenerator((IWorldGenerator)new t_0(), (int)0);
        r_0.a();
        c0.a();
        e_0.a();
        K.a();
        m_0.a();
        ai_0.a();
        ag.a();
        g_0.a();
        s_0.a();
        bb_0.a();
    }

    public void initRegistries(FMLInitializationEvent fMLInitializationEvent) throws IOException {
        Main.setConfigs();
        az_0.a();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)Main.instance, (IGuiHandler)new bz_0());
        cl.a(false);
        at_0.b();
    }

    public void postInit(FMLPostInitializationEvent fMLPostInitializationEvent) throws IOException {
        this.setUpCustomModelsOnServer();
    }

    void setUpCustomModelsOnServer() {
        try {
            if (!FMLCommonHandler.instance().getMinecraftServerInstance().func_71262_S()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw CommonProxy.a(runtimeException);
        }
        bk.b(false);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

