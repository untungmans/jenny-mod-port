/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.j_0;
import com.schnurritv.sexmod.k_0;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class i
implements IMessage {
    boolean b = false;
    EntityPlayer a;
    HashMap<k_0, String> c = new HashMap();

    public i() {
    }

    public i(EntityPlayer entityPlayer) {
        this.a = entityPlayer;
    }

    public void fromBytes(ByteBuf byteBuf) {
        int n = byteBuf.readInt();
        try {
            for (int j = 0; j < n; ++j) {
                this.c.put(k_0.valueOf(ByteBufUtils.readUTF8String((ByteBuf)byteBuf)), ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
            }
        }
        catch (RuntimeException runtimeException) {
            throw i.a(runtimeException);
        }
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        for (k_0 k_02 : k_0.values()) {
            try {
                if (!k_02.hasSpecifics) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw i.a(runtimeException);
            }
            String string = this.a.getEntityData().func_74779_i("sexmod:GirlSpecific" + (Object)((Object)k_02));
            try {
                if ("".equals(string)) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw i.a(runtimeException);
            }
            this.c.put(k_02, string);
        }
        byteBuf.writeInt(this.c.size());
        for (Map.Entry entry : this.c.entrySet()) {
            ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)((k_0)((Object)entry.getKey())).toString());
            ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)((String)entry.getValue()));
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static class a
    implements IMessageHandler<i, IMessage> {
        public IMessage a(i i2, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (i2.b && messageContext.side == Side.CLIENT) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.i$a.a(runtimeException);
                    }
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.i$a.a(runtimeException);
                }
            }
            this.a(i2.c);
            return null;
        }

        @SideOnly(value=Side.CLIENT)
        public void a(HashMap<k_0, String> hashMap) {
            Minecraft minecraft = Minecraft.func_71410_x();
            minecraft.func_152344_a(() -> minecraft.func_147108_a((GuiScreen)new j_0(hashMap)));
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

