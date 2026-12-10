/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bi;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class aw
implements IMessage {
    boolean c;
    String a;
    int b;
    UUID d;

    public aw(String string, int n, UUID uUID) {
        this.a = string;
        this.b = n;
        this.d = uUID;
        this.c = true;
    }

    public aw() {
        this.c = false;
    }

    public void fromBytes(ByteBuf byteBuf) {
        try {
            int n = byteBuf.readInt();
            byte[] byArray = new byte[n];
            try {
                for (int j = 0; j < n; ++j) {
                    byArray[j] = byteBuf.readByte();
                }
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw aw.a(indexOutOfBoundsException);
            }
            this.a = new String(byArray);
            this.b = byteBuf.readInt();
            this.d = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
            this.c = true;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            this.c = false;
            System.out.println("couldn't read bytes @SendChatMessage :(");
            return;
        }
    }

    public void toBytes(ByteBuf byteBuf) {
        byteBuf.writeInt(this.a.getBytes().length);
        byteBuf.writeBytes(this.a.getBytes());
        byteBuf.writeInt(this.b);
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.d.toString());
    }

    private static IndexOutOfBoundsException a(IndexOutOfBoundsException indexOutOfBoundsException) {
        return indexOutOfBoundsException;
    }

    public static class a
    implements IMessageHandler<aw, IMessage> {
        public IMessage a(aw aw2, MessageContext messageContext) {
            block6: {
                block5: {
                    try {
                        if (!aw2.c) {
                            System.out.println("recieved an unvalid message @SendChatMessage :(");
                            return null;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.aw$a.a(runtimeException);
                    }
                    try {
                        if (!messageContext.side.isClient()) break block5;
                        Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString(aw2.a));
                        break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.aw$a.a(runtimeException);
                    }
                }
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    Vec3d vec3d = bi.i(aw2.d).get(0).p();
                    at_0.a.sendToAllAround((IMessage)new aw(aw2.a, aw2.b, aw2.d), new NetworkRegistry.TargetPoint(aw2.b, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 40.0));
                });
            }
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

