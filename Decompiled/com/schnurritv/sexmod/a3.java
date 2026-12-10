/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bj_0;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class a3
implements IMessage {
    boolean a = false;

    public void fromBytes(ByteBuf byteBuf) {
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
    }

    public static class a
    implements IMessageHandler<a3, IMessage> {
        public IMessage a(a3 a32, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (a32.a && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.a3$a.a(runtimeException);
                    }
                    System.out.println("received an invalid message @SummonAllie :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.a3$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                block5: {
                    bj_0 bj_02;
                    bO bO2;
                    bO bO3;
                    block4: {
                        EntityPlayerMP entityPlayerMP = messageContext.getServerHandler().field_147369_b;
                        Vec3d vec3d = entityPlayerMP.func_174791_d().func_72441_c(-Math.sin((double)entityPlayerMP.field_70759_as * (Math.PI / 180)) * 2.0, 0.0, Math.cos((double)entityPlayerMP.field_70759_as * (Math.PI / 180)) * 2.0);
                        bO3 = new bO(entityPlayerMP.field_70170_p, entityPlayerMP.func_184614_ca());
                        bO3.g(entityPlayerMP.getPersistentID());
                        bO3.func_70080_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, entityPlayerMP.field_70759_as + 180.0f, entityPlayerMP.field_70125_A);
                        bO3.a(bO3.func_174791_d());
                        bO3.b(entityPlayerMP.field_70759_as + 180.0f);
                        bO3.func_189654_d(true);
                        bO3.field_70145_X = true;
                        entityPlayerMP.field_70170_p.func_72838_d((Entity)bO3);
                        BlockPos blockPos = bO3.func_180425_c().func_177982_a(0, -1, 0);
                        try {
                            if (!bO3.field_70170_p.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150354_m)) break block4;
                            bO3.b(bj_0.SUMMON_SAND);
                            break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.a3$a.a(runtimeException);
                        }
                    }
                    try {
                        bO2 = bO3;
                        bj_02 = bO3.b() ? bj_0.SUMMON : bj_0.SUMMON_NORMAL;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.a3$a.a(runtimeException);
                    }
                    bO2.b(bj_02);
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

