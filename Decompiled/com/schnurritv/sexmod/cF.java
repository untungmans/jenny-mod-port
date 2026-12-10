/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b3;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class cF
implements IMessage {
    boolean a = false;
    String e;
    UUID c;
    UUID b;
    boolean d;

    public cF() {
    }

    public cF(String string, UUID uUID, UUID uUID2, boolean bl2) {
        this.e = string;
        this.c = uUID;
        this.b = uUID2;
        this.d = bl2;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.e = ByteBufUtils.readUTF8String((ByteBuf)byteBuf);
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.b = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.d = byteBuf.readBoolean();
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.e);
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
        byteBuf.writeBoolean(this.d);
    }

    public static class a
    implements IMessageHandler<cF, IMessage> {
        public IMessage a(cF cF2, MessageContext messageContext) {
            try {
                if (!cF2.a) {
                    System.out.println("received an invalid message @SexPrompt :(");
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.cF$a.a(runtimeException);
            }
            try {
                if (messageContext.side.equals((Object)Side.CLIENT)) {
                    b3.b.a(new b3.a(cF2.e, cF2.c, cF2.b, cF2.d));
                    return null;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.cF$a.a(runtimeException);
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                EntityPlayer entityPlayer;
                cF cF3;
                SimpleNetworkWrapper simpleNetworkWrapper;
                World world = messageContext.getServerHandler().field_147369_b.field_70170_p;
                EntityPlayer entityPlayer2 = world.func_152378_a(cF2.b);
                EntityPlayer entityPlayer3 = world.func_152378_a(cF2.c);
                try {
                    if (entityPlayer2 == null) {
                        System.out.println("Sex prompt invalid -> female player not found");
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.cF$a.a(runtimeException);
                }
                try {
                    if (entityPlayer3 == null) {
                        System.out.println("Sex prompt invalid -> male player not found");
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.cF$a.a(runtimeException);
                }
                try {
                    simpleNetworkWrapper = at_0.a;
                    cF3 = new cF(cF2.e, cF2.c, cF2.b, cF2.d);
                    entityPlayer = cF2.d ? entityPlayer2 : entityPlayer3;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.cF$a.a(runtimeException);
                }
                simpleNetworkWrapper.sendTo((IMessage)cF3, (EntityPlayerMP)entityPlayer);
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

