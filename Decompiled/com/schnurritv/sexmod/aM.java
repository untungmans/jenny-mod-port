/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class aM
implements IMessage {
    boolean b = false;
    UUID a;
    ItemStack c;

    public aM() {
    }

    public aM(UUID uUID, ItemStack itemStack) {
        this.a = uUID;
        this.c = itemStack;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.a = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        this.c = ByteBufUtils.readItemStack((ByteBuf)byteBuf);
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.a.toString());
        ByteBufUtils.writeItemStack((ByteBuf)byteBuf, (ItemStack)this.c);
    }

    public static class a
    implements IMessageHandler<aM, IMessage> {
        public IMessage a(aM aM2, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (aM2.b && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.aM$a.a(runtimeException);
                    }
                    System.out.println("recieved an unvalid message @RemoveItems :(");
                    return null;
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.aM$a.a(runtimeException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                InventoryPlayer inventoryPlayer = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a((UUID)aM2.a).field_71071_by;
                for (int j = 0; j < inventoryPlayer.func_70302_i_(); ++j) {
                    ItemStack itemStack = inventoryPlayer.func_70301_a(j);
                    try {
                        if (!itemStack.func_77973_b().equals(aM2.c.func_77973_b())) continue;
                        itemStack.func_190918_g(aM2.c.func_190916_E());
                        break;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.aM$a.a(runtimeException);
                    }
                }
            });
            return null;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

