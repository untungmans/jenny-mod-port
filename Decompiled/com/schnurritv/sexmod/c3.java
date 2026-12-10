/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bs;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class c3
implements IMessage {
    boolean b;
    UUID a;
    NBTTagCompound c;

    public c3() {
    }

    public c3(UUID uUID, NBTTagCompound nBTTagCompound) {
        this.a = uUID;
        this.c = nBTTagCompound;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.c = ByteBufUtils.readTag((ByteBuf)byteBuf);
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
        ByteBufUtils.writeTag((ByteBuf)byteBuf, (NBTTagCompound)this.c);
    }

    public static class a
    implements IMessageHandler<c3, IMessage> {
        public IMessage a(c3 c32, MessageContext messageContext) {
            try {
                if (!c32.b) {
                    System.out.println("received an invalid message @UpdateEquipment :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.c3$a.a(runtimeException);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(c32.a);
                for (bi bi2 : arrayList) {
                    try {
                        if (!(bi2 instanceof bs)) continue;
                        ((bs)bi2).H.deserializeNBT(c32.c);
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.c3$a.a(runtimeException);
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

