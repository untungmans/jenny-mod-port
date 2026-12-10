/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bk_0;
import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class L
implements IMessage {
    boolean b = false;
    BlockPos a;

    public L() {
    }

    public L(BlockPos blockPos) {
        this.a = blockPos;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = new BlockPos(byteBuf.readInt(), byteBuf.readInt(), byteBuf.readInt());
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        byteBuf.writeInt(this.a.func_177958_n());
        byteBuf.writeInt(this.a.func_177956_o());
        byteBuf.writeInt(this.a.func_177952_p());
    }

    public static class a
    implements IMessageHandler<L, IMessage> {
        public IMessage a(L l2, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (l2.b && messageContext.side.equals((Object)Side.SERVER)) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.L$a.a(runtimeException);
                    }
                    System.out.println("received an invalid Message @CancelTask :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.L$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                UUID uUID = bk_0.g(messageContext.getServerHandler().field_147369_b.getPersistentID());
                try {
                    if (uUID == null) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.L$a.a(runtimeException);
                }
                HashSet<BlockPos> hashSet = bk_0.d(uUID, l2.a);
                try {
                    if (hashSet.isEmpty()) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.L$a.a(runtimeException);
                }
                at_0.a.sendTo((IMessage)new aR(hashSet, false), messageContext.getServerHandler().field_147369_b);
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

