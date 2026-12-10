/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

/*
 * Renamed from com.schnurritv.sexmod.ar
 */
public class ar_0
implements IMessage {
    boolean b = false;
    ItemStack[] d;
    UUID c;
    UUID a;

    public ar_0() {
    }

    public ar_0(UUID uUID, UUID uUID2, ItemStack[] itemStackArray) {
        this.c = uUID;
        this.d = itemStackArray;
        this.a = uUID2;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        int n = byteBuf.readInt();
        this.d = new ItemStack[n];
        try {
            for (int j = 0; j < n; ++j) {
                this.d[j] = ByteBufUtils.readItemStack((ByteBuf)byteBuf);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ar_0.a(runtimeException);
        }
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
        byteBuf.writeInt(this.d.length);
        for (ItemStack itemStack : this.d) {
            ByteBufUtils.writeItemStack((ByteBuf)byteBuf, (ItemStack)itemStack);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

