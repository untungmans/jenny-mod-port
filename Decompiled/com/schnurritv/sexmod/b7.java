/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.vecmath.Vector4d
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.aB;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bk_0;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.ca_0;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.vecmath.Vector4d;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class b7
implements IMessage {
    boolean a = false;
    boolean b;
    List<Vector4d> c;

    public b7() {
        this.b = false;
        this.c = new ArrayList<Vector4d>();
    }

    public b7(boolean bl2, List<Vector4d> list) {
        this.b = bl2;
        this.c = list;
    }

    static b7 a() {
        return new b7(false, new ArrayList<Vector4d>());
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.b = byteBuf.readBoolean();
        int n = byteBuf.readInt();
        try {
            for (int j = 0; j < n; ++j) {
                this.c.add(new Vector4d((double)byteBuf.readInt(), (double)byteBuf.readInt(), (double)byteBuf.readInt(), (double)byteBuf.readInt()));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b7.a(runtimeException);
        }
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        byteBuf.writeBoolean(this.b);
        byteBuf.writeInt(this.c.size());
        for (Vector4d vector4d : this.c) {
            byteBuf.writeInt((int)vector4d.getX());
            byteBuf.writeInt((int)vector4d.getY());
            byteBuf.writeInt((int)vector4d.getZ());
            byteBuf.writeInt((int)vector4d.getW());
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static class a
    implements IMessageHandler<b7, IMessage> {
        public IMessage a(b7 b72, MessageContext messageContext) {
            try {
                if (!b72.a) {
                    System.out.println("received an invalid message @GetTribeUIValues :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b7$a.a(runtimeException);
            }
            try {
                if (messageContext.side.isClient()) {
                    aB.b = b72.b;
                    ca_0.aM = b72.c;
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b7$a.a(runtimeException);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                UUID uUID;
                UUID uUID2 = bk_0.g(messageContext.getServerHandler().field_147369_b.getPersistentID());
                try {
                    if (uUID2 == null) {
                        at_0.a.sendTo((IMessage)b7.a(), messageContext.getServerHandler().field_147369_b);
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.b7$a.a(runtimeException);
                }
                boolean bl2 = bk_0.c(uUID2);
                EntityPlayerMP entityPlayerMP = messageContext.getServerHandler().field_147369_b;
                HashMap<UUID, BlockPos> hashMap = bk_0.a(uUID2, entityPlayerMP.field_70170_p);
                List<ca_0> list = bk_0.p(uUID2);
                ArrayList<Vector4d> arrayList = new ArrayList<Vector4d>();
                int n = bk_0.i(uUID2).getWoolMeta();
                HashSet<UUID> hashSet = new HashSet<UUID>();
                for (ca_0 object : list) {
                    try {
                        if (object.field_70128_L) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b7$a.a(runtimeException);
                    }
                    uUID = object.A();
                    try {
                        if (hashSet.contains(uUID)) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b7$a.a(runtimeException);
                    }
                    if (object.aa) {
                        n = EyeAndKoboldColor.safeValueOf((String)object.func_184212_Q().func_187225_a(cC.G)).getWoolMeta();
                    }
                    arrayList.add(new Vector4d(object.field_70165_t, object.field_70163_u, object.field_70161_v, (double)n));
                    hashSet.add(uUID);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    try {
                        if (hashSet.contains(entry.getKey())) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.b7$a.a(runtimeException);
                    }
                    uUID = (BlockPos)entry.getValue();
                    arrayList.add(new Vector4d((double)uUID.func_177958_n(), (double)uUID.func_177956_o(), (double)uUID.func_177952_p(), (double)n));
                }
                at_0.a.sendTo((IMessage)new b7(bl2, arrayList), entityPlayerMP);
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

