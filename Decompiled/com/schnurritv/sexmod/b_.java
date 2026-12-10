/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.c4;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class b_
implements IMessage {
    boolean a = false;
    UUID c;
    UUID b;

    public b_() {
    }

    public b_(UUID uUID, UUID uUID2) {
        this.c = uUID;
        this.b = uUID2;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.b = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
    }

    public static class a
    implements IMessageHandler<b_, IMessage> {
        public IMessage a(b_ b_2, MessageContext messageContext) {
            try {
                if (!b_2.a) {
                    System.out.println("received an invalid message @BeeOpenChest :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b_$a.a(runtimeException);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(b_2.c);
                for (bi bi2 : arrayList) {
                    try {
                        if (bi2.field_70170_p.field_72995_K) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b_$a.a(runtimeException);
                    }
                    try {
                        if (!(bi2 instanceof c4)) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b_$a.a(runtimeException);
                    }
                    c4 c42 = (c4)bi2;
                    try {
                        if (!((Boolean)c42.func_184212_Q().func_187225_a(c4.K)).booleanValue()) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b_$a.a(runtimeException);
                    }
                    EntityPlayerMP entityPlayerMP = (EntityPlayerMP)c42.field_70170_p.func_152378_a(b_2.b);
                    try {
                        if (entityPlayerMP == null) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b_$a.a(runtimeException);
                    }
                    entityPlayerMP.openGui((Object)Main.instance, 1, bi2.field_70170_p, bi2.func_180425_c().func_177958_n(), bi2.func_180425_c().func_177956_o(), bi2.func_180425_c().func_177952_p());
                    return;
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

