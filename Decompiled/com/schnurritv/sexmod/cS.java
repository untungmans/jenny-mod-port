/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class cS
implements IMessage {
    boolean b = false;
    UUID c;
    int d;
    bj_0 a;

    public cS() {
    }

    public cS(UUID uUID, int n, bj_0 bj_02) {
        this.c = uUID;
        this.d = n;
        this.a = bj_02;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.d = byteBuf.readInt();
        this.a = bj_0.valueOf(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
        byteBuf.writeInt(this.d);
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
    }

    public static class a
    implements IMessageHandler<cS, IMessage> {
        public IMessage a(cS cS2, MessageContext messageContext) {
            block7: {
                try {
                    try {
                        if (cS2.b && messageContext.side.equals((Object)Side.CLIENT)) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.cS$a.a(runtimeException);
                    }
                    System.out.println("received an invalid message @ForcePlayerGirlUpdate :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.cS$a.a(runtimeException);
                }
            }
            bg bg2 = bg.e(cS2.c);
            try {
                if (bg2 == null) {
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.cS$a.a(runtimeException);
            }
            bg2.func_184212_Q().func_187227_b(bi.k, (Object)cS2.a.toString());
            bg2.func_184212_Q().func_187227_b(bi.t, (Object)cS2.d);
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

