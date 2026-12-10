/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class R
implements IMessage {
    boolean b;
    UUID a;
    boolean c;

    public R() {
        this.b = false;
    }

    public R(UUID uUID) {
        this.a = uUID;
        this.c = false;
        this.b = true;
    }

    public R(UUID uUID, boolean bl2) {
        this.a = uUID;
        this.c = bl2;
        this.b = true;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.c = byteBuf.readBoolean();
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
        byteBuf.writeBoolean(this.c);
        this.b = true;
    }

    public static class a
    implements IMessageHandler<R, IMessage> {
        public static void a(bi bi2) {
            Vec3d vec3d;
            World world;
            block7: {
                try {
                    bi2.w();
                    if (!(bi2 instanceof bg) || bi2.field_70170_p.func_152378_a(((bg)bi2).q()) == null) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.R$a.a(runtimeException);
                }
                at_0.a.sendTo((IMessage)new a5(true), (EntityPlayerMP)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(bi2.field_71093_bK).func_152378_a(((bg)bi2).q()));
                bi2.func_184212_Q().func_187227_b(bi.t, (Object)1);
                world = bi2.field_70170_p.func_152378_a(((bg)bi2).q());
                world.field_71075_bZ.field_75100_b = false;
                world.func_189654_d(false);
                world.field_70145_X = false;
                bi2.a(false);
                bi2.b(bj_0.NULL);
                if (bi2.r() != null) {
                    vec3d = bi2.field_70170_p.func_152378_a(bi2.r());
                    try {
                        if (vec3d != null) {
                            vec3d.field_71075_bZ.field_75100_b = false;
                            vec3d.func_189654_d(false);
                            vec3d.field_70145_X = false;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.R$a.a(runtimeException);
                    }
                }
            }
            bi2.a(false);
            bi2.g(null);
            bi2.E = null;
            bi2.func_189654_d(false);
            bi2.field_70145_X = false;
            world = bi2.field_70170_p;
            vec3d = bi2.func_174791_d();
            while (world.func_180495_p(new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c)).func_177230_c() != Blocks.field_150350_a) {
                vec3d = vec3d.func_72441_c(0.0, 1.0, 0.0);
            }
            bi2.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        }

        public static void a(EntityPlayerMP entityPlayerMP) {
            try {
                if (entityPlayerMP == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.R$a.a(runtimeException);
            }
            World world = entityPlayerMP.field_70170_p;
            Vec3d vec3d = entityPlayerMP.func_174791_d();
            while (world.func_180495_p(new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c)).func_177230_c() != Blocks.field_150350_a) {
                vec3d = vec3d.func_72441_c(0.0, 1.0, 0.0);
            }
            entityPlayerMP.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
            entityPlayerMP.func_82142_c(false);
            entityPlayerMP.field_70145_X = false;
            entityPlayerMP.func_189654_d(false);
            entityPlayerMP.field_71075_bZ.field_75100_b = false;
            at_0.a.sendTo((IMessage)new a5(true), entityPlayerMP);
        }

        public IMessage a(R r, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (r.b && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.R$a.a(runtimeException);
                    }
                    System.out.println("recieved an unvalid message @ResetGirl :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.R$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(r.a);
                for (bi bi2 : arrayList) {
                    try {
                        if (bi2.field_70170_p.field_72995_K) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.R$a.a(runtimeException);
                    }
                    try {
                        if (bi2.r() != null) {
                            com.schnurritv.sexmod.R$a.a(FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(bi2.r()));
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.R$a.a(runtimeException);
                    }
                    try {
                        if (r.c) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.R$a.a(runtimeException);
                    }
                    com.schnurritv.sexmod.R$a.a(bi2);
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

