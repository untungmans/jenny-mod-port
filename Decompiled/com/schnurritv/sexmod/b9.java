/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class b9
implements IMessage {
    boolean a;
    UUID c;
    Vec3d b;

    public b9() {
    }

    public b9(UUID uUID, Vec3d vec3d) {
        this.c = uUID;
        this.b = vec3d;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.b = new Vec3d(byteBuf.readDouble(), byteBuf.readDouble(), byteBuf.readDouble());
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
        byteBuf.writeDouble(this.b.field_72450_a);
        byteBuf.writeDouble(this.b.field_72448_b);
        byteBuf.writeDouble(this.b.field_72449_c);
    }

    public static class a
    implements IMessageHandler<b9, IMessage> {
        public IMessage a(b9 b92, MessageContext messageContext) {
            try {
                if (!b92.a) {
                    System.out.println("received an invalid message @SetNewHome :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b9$a.a(runtimeException);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(b92.c);
                try {
                    if (arrayList.isEmpty()) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.b9$a.a(runtimeException);
                }
                for (bi bi2 : arrayList) {
                    bi2.d = new Vec3d(b92.b.field_72450_a, Math.floor(b92.b.field_72448_b), b92.b.field_72449_c);
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

