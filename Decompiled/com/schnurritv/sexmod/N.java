/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ah_0;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.f;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class N
implements IMessage {
    boolean b;
    UUID a;

    public N() {
    }

    public N(UUID uUID) {
        this.a = uUID;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
    }

    public static class a
    implements IMessageHandler<N, IMessage> {
        public IMessage a(N n, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (n.b && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.N$a.a(runtimeException);
                    }
                    System.out.println("received an invalid message @SendCompanionHome :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.N$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(n.a);
                for (bi bi2 : arrayList) {
                    try {
                        if (bi2.field_70170_p.field_72995_K) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.N$a.a(runtimeException);
                    }
                    try {
                        if (bi2.D() != bj_0.THROW_PEARL) {
                            bi2.b(bj_0.THROW_PEARL);
                            bi2.b((float)Math.atan2(bi2.field_70161_v - bi2.d.field_72449_c, bi2.field_70165_t - bi2.d.field_72450_a) * 57.29578f + 90.0f);
                            bi2.a(bi2.func_174791_d());
                            bi2.func_184212_Q().func_187227_b(bi.z, (Object)true);
                            bi2.a = null;
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.N$a.a(runtimeException);
                    }
                    if (bi2.a == null) {
                        float f2 = (float)bi2.func_174791_d().func_72438_d(bi2.d);
                        bi2.a = new ah_0(bi2.field_70170_p, (EntityLivingBase)bi2);
                        bi2.a.func_70186_c(bi2.d.field_72450_a - bi2.field_70165_t, bi2.d.field_72448_b - bi2.field_70163_u, bi2.d.field_72449_c - bi2.field_70161_v, Math.min(4.0f, f2 * 0.1f), 0.0f);
                        bi2.field_70170_p.func_72838_d((Entity)bi2.a);
                        continue;
                    }
                    WorldServer worldServer = (WorldServer)bi2.field_70170_p;
                    try {
                        for (int j = 0; j < 32; ++j) {
                            worldServer.func_180505_a(EnumParticleTypes.PORTAL, false, bi2.field_70165_t, bi2.field_70163_u + f.a.nextDouble() * 2.0, bi2.field_70161_v, 32, 0.2, 0.2, 0.2, f.a.nextGaussian(), new int[0]);
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.N$a.a(runtimeException);
                    }
                    bi2.func_70107_b(bi2.d.field_72450_a, bi2.d.field_72448_b, bi2.d.field_72449_c);
                    bi2.a = null;
                    bi2.b(bj_0.NULL);
                    bi2.func_184212_Q().func_187227_b(bi.z, (Object)false);
                    bi2.m();
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

