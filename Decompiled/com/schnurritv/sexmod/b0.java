/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class b0
implements IMessage {
    boolean d;
    String a;
    Vec3d e;
    float c;
    float b;

    public b0() {
        this.d = false;
    }

    public b0(String string, Vec3d vec3d) {
        this.a = string;
        this.e = vec3d;
        this.c = 0.0f;
        this.b = 0.0f;
        this.d = true;
    }

    public b0(String string, Vec3d vec3d, float f2, float f3) {
        this.a = string;
        this.e = vec3d;
        this.c = f2;
        this.b = f3;
        this.d = true;
    }

    public b0(String string, double d2, double d3, double d4, float f2, float f3) {
        this.a = string;
        this.e = new Vec3d(d2, d3, d4);
        this.c = f2;
        this.b = f3;
        this.d = true;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = ByteBufUtils.readUTF8String((ByteBuf)byteBuf);
        this.e = new Vec3d(byteBuf.readDouble(), byteBuf.readDouble(), byteBuf.readDouble());
        this.c = byteBuf.readFloat();
        this.b = byteBuf.readFloat();
        this.d = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a);
        byteBuf.writeDouble(this.e.field_72450_a);
        byteBuf.writeDouble(this.e.field_72448_b);
        byteBuf.writeDouble(this.e.field_72449_c);
        byteBuf.writeFloat(this.c);
        byteBuf.writeFloat(this.b);
        this.d = true;
    }

    public static class a
    implements IMessageHandler<b0, IMessage> {
        public IMessage a(b0 b02, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (b02.d && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b0$a.a(runtimeException);
                    }
                    System.out.println("received an invalid message @TeleportPlayer :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.b0$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                try {
                    System.out.println("teleporting player " + b02.a + " to " + b02.e);
                    EntityPlayerMP entityPlayerMP = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(UUID.fromString(b02.a));
                    entityPlayerMP.func_70080_a(b02.e.field_72450_a, b02.e.field_72448_b, b02.e.field_72449_c, b02.c, b02.b);
                    entityPlayerMP.func_70634_a(b02.e.field_72450_a, b02.e.field_72448_b, b02.e.field_72449_c);
                    entityPlayerMP.field_70159_w = 0.0;
                    entityPlayerMP.field_70181_x = 0.0;
                    entityPlayerMP.field_70179_y = 0.0;
                }
                catch (Exception exception) {
                    System.out.println("couldn't find player with UUID: " + b02.a);
                    System.out.println("could only find the following players:");
                    System.out.println(FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181058_b(true));
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

