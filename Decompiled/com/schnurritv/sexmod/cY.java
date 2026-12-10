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
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.bi;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class cY
implements IMessage {
    boolean a;
    UUID b;
    UUID c;

    public cY() {
    }

    public cY(UUID uUID, UUID uUID2) {
        this.b = uUID;
        this.c = uUID2;
        this.a = true;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.b = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
    }

    public static class a
    implements IMessageHandler<cY, IMessage> {
        public IMessage a(cY cY2, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (cY2.a && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.cY$a.a(runtimeException);
                    }
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.cY$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                for (bi bi2 : bi.J()) {
                    try {
                        try {
                            if (bi2.field_70170_p.field_72995_K || !bi2.A().equals(cY2.b)) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.cY$a.a(runtimeException);
                        }
                        ((EntityPlayerMP)bi2.field_70170_p.func_152378_a(cY2.c)).openGui((Object)Main.instance, 0, bi2.field_70170_p, bi2.func_180425_c().func_177958_n(), bi2.func_180425_c().func_177956_o(), bi2.func_180425_c().func_177952_p());
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.cY$a.a(runtimeException);
                    }
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

