/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.management.PlayerList
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.ck_0;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class cD
implements IMessage {
    boolean a;
    UUID b;
    UUID c;

    public cD() {
        this.a = false;
    }

    public cD(UUID uUID, UUID uUID2) {
        this.b = uUID;
        this.c = uUID2;
        this.a = true;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.b = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.c = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.a = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c.toString());
    }

    public static class a
    implements IMessageHandler<cD, IMessage> {
        public IMessage a(cD cD2, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (cD2.a && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw com.schnurritv.sexmod.cD$a.a(nullPointerException);
                    }
                    System.out.println("received an invalid message @SetPlayerForGirl :(");
                    return null;
                }
                catch (NullPointerException nullPointerException) {
                    throw com.schnurritv.sexmod.cD$a.a(nullPointerException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                ArrayList<bi> arrayList = bi.i(cD2.b);
                for (bi bi2 : arrayList) {
                    PlayerList playerList = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al();
                    try {
                        playerList.func_177451_a(cD2.c).func_70005_c_();
                    }
                    catch (NullPointerException nullPointerException) {
                        System.out.println("couldn't find player with UUID: " + cD2.c);
                        System.out.println("could only find players with thsese UUID's:");
                        for (EntityPlayerMP entityPlayerMP : playerList.func_181057_v()) {
                            System.out.println(entityPlayerMP.func_70005_c_() + " " + entityPlayerMP.func_110124_au());
                        }
                        continue;
                    }
                    try {
                        if (bi2 instanceof ck_0) {
                            ((ck_0)bi2).Y = true;
                        }
                    }
                    catch (NullPointerException nullPointerException) {
                        throw com.schnurritv.sexmod.cD$a.a(nullPointerException);
                    }
                    bi2.g(cD2.c);
                }
            });
            return null;
        }

        private static NullPointerException a(NullPointerException nullPointerException) {
            return nullPointerException;
        }
    }
}

