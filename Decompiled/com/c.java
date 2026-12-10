/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.network.EnumPacketDirection
 *  net.minecraft.network.NetworkManager
 */
package com;

import com.a;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;

public class c
extends NetHandlerPlayClient {
    public c(Minecraft minecraft) {
        super(minecraft, minecraft.field_71462_r, (NetworkManager)new a(EnumPacketDirection.CLIENTBOUND), minecraft.func_110432_I().func_148256_e());
    }
}

