/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bi;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class ac
implements IMessage {
    public static final int b = 100;
    boolean d;
    UUID a;
    UUID c;

    public ac() {
        this.d = false;
    }

    public ac(UUID uUID) {
        this.a = uUID;
        this.d = true;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.d = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
    }

    public static class a
    implements IMessageHandler<ac, IMessage> {
        public IMessage a(ac ac2, MessageContext messageContext) {
            try {
                if (!ac2.d) {
                    System.out.println("received an invalid message @ResetController :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.ac$a.a(runtimeException);
            }
            if (messageContext.side.isServer()) {
                bi bi2 = bi.d(ac2.a);
                UUID uUID = messageContext.getServerHandler().field_147369_b.getPersistentID();
                bi2.D().ticksPlaying = 0;
                for (EntityPlayerMP entityPlayerMP : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                    try {
                        try {
                            if (uUID.equals(entityPlayerMP.getPersistentID()) || !(entityPlayerMP.func_70032_d((Entity)bi2) < 100.0f)) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.ac$a.a(runtimeException);
                        }
                        at_0.a.sendTo((IMessage)new ac(ac2.a), entityPlayerMP);
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.ac$a.a(runtimeException);
                    }
                }
                return null;
            }
            bi bi3 = bi.f(ac2.a);
            try {
                if (bi3 != null) {
                    bi3.I();
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.ac$a.a(runtimeException);
            }
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

