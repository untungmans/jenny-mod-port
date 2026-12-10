/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

/*
 * Renamed from com.schnurritv.sexmod.af
 */
public class af_0
implements IMessage {
    boolean d = false;
    UUID b;
    String a;
    int c;

    public af_0() {
    }

    public af_0(UUID uUID, String string) {
        this.b = uUID;
        this.a = string;
        this.c = 1;
    }

    public af_0(UUID uUID, String string, int n) {
        this.b = uUID;
        this.a = string;
        this.c = n;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.b = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.a = ByteBufUtils.readUTF8String((ByteBuf)byteBuf);
        this.c = byteBuf.readInt();
        this.d = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a);
        byteBuf.writeInt(this.c);
    }
}

