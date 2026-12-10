/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bD;
import com.schnurritv.sexmod.bk;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class as
implements IMessage {
    boolean a = false;
    HashMap<String, Float> b = new HashMap();

    public as() {
    }

    public as(HashMap<String, Float> hashMap) {
        this.b = hashMap;
    }

    public void fromBytes(ByteBuf byteBuf) {
        try {
            if (!(Main.proxy instanceof ClientProxy)) {
                this.a = true;
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw as.a(runtimeException);
        }
        try {
            if (!bk.h()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw as.a(runtimeException);
        }
        int n = byteBuf.readInt();
        try {
            for (int j = 0; j < n; ++j) {
                this.b.put(ByteBufUtils.readUTF8String((ByteBuf)byteBuf), Float.valueOf(byteBuf.readFloat()));
            }
        }
        catch (RuntimeException runtimeException) {
            throw as.a(runtimeException);
        }
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        try {
            if (Main.proxy instanceof ClientProxy) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw as.a(runtimeException);
        }
        byteBuf.writeInt(this.b.size());
        for (Map.Entry<String, Float> entry : this.b.entrySet()) {
            ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)entry.getKey());
            byteBuf.writeFloat(entry.getValue().floatValue());
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static class a
    implements IMessageHandler<as, IMessage> {
        public IMessage a(as as2, MessageContext messageContext) {
            block13: {
                block14: {
                    try {
                        if (!as2.a) {
                            System.out.println("received an invalid Message @RequestServerModelAvailability :(");
                            return null;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.as$a.a(runtimeException);
                    }
                    try {
                        try {
                            if (!messageContext.side.isClient()) break block13;
                            if (bk.h()) break block14;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.as$a.a(runtimeException);
                        }
                        return null;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.as$a.a(runtimeException);
                    }
                }
                ArrayList<String> arrayList = new ArrayList<String>();
                for (Map.Entry<String, Float> entry : as2.b.entrySet()) {
                    String string = entry.getKey();
                    try {
                        if (!bk.k(string)) {
                            arrayList.add(string);
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.as$a.a(runtimeException);
                    }
                    float f2 = bk.d(string);
                    float f3 = entry.getValue().floatValue();
                    try {
                        if (!(f3 > f2)) continue;
                        arrayList.add(string);
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.as$a.a(runtimeException);
                    }
                }
                return new bD(arrayList);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> at_0.a.sendTo((IMessage)new as(bk.a()), messageContext.getServerHandler().field_147369_b));
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

