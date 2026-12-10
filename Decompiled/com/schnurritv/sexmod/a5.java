/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.bE;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class a5
implements IMessage {
    boolean b;
    boolean a;

    public a5(boolean bl2) {
        this.a = bl2;
        this.b = true;
    }

    public a5() {
        this.b = false;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = byteBuf.readBoolean();
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        byteBuf.writeBoolean(this.a);
        this.b = true;
    }

    public static class a
    implements IMessageHandler<a5, IMessage> {
        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public IMessage a(a5 a52, MessageContext messageContext) {
            block6: {
                try {
                    if (!a52.b || messageContext.side != Side.CLIENT) break block6;
                }
                catch (Exception exception) {
                    throw com.schnurritv.sexmod.a5$a.a(exception);
                }
                bE.a(a52.a);
                try {
                    Minecraft.func_71410_x().field_71439_g.func_70016_h(0.0, 0.0, 0.0);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    if (!a52.a) return null;
                    aT.d();
                    return null;
                }
                catch (Exception exception) {
                    throw com.schnurritv.sexmod.a5$a.a(exception);
                }
            }
            System.out.println("received an invalid message @SetPlayerMovement :(");
            return null;
        }

        private static Exception a(Exception exception) {
            return exception;
        }
    }
}

