/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.k_0;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class c8
implements IMessage {
    boolean b = false;
    String c;
    List<Integer> a = new ArrayList<Integer>();
    UUID d;

    public c8() {
    }

    public c8(String string, UUID uUID) {
        this.c = string;
        this.d = uUID;
    }

    public c8(String string, UUID uUID, List<Integer> list) {
        this.c = string;
        this.d = uUID;
        this.a = list;
    }

    public void fromBytes(ByteBuf byteBuf) {
        this.c = ByteBufUtils.readUTF8String((ByteBuf)byteBuf);
        this.d = UUID.fromString(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
        int n = byteBuf.readInt();
        try {
            for (int j = 0; j < n; ++j) {
                this.a.add(byteBuf.readInt());
            }
        }
        catch (RuntimeException runtimeException) {
            throw c8.a(runtimeException);
        }
        this.b = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c);
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.d.toString());
        byteBuf.writeInt(this.a.size());
        for (int n : this.a) {
            byteBuf.writeInt(n);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static class a
    implements IMessageHandler<c8, IMessage> {
        public IMessage a(c8 c82, MessageContext messageContext) {
            block4: {
                try {
                    try {
                        if (c82.b && messageContext.side == Side.SERVER) break block4;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                    }
                    System.out.println("received an invalid message @UploadModelString :(");
                    return null;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                }
            }
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                block16: {
                    boolean bl2;
                    bi bi2 = bi.d(c82.d);
                    try {
                        bl2 = c82.a.size() > 0;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                    }
                    boolean bl3 = bl2;
                    boolean bl4 = false;
                    if (bl3) {
                        bl4 = this.a(bi2, c82.a);
                        try {
                            if (bl4) {
                                bi2.c(c82.a);
                            }
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                        }
                    }
                    try {
                        if (!(bi2 instanceof bg)) {
                            bi2.f(c82.c);
                            return;
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                    }
                    EntityPlayerMP entityPlayerMP = messageContext.getServerHandler().field_147369_b;
                    NBTTagCompound nBTTagCompound = entityPlayerMP.getEntityData();
                    bg bg2 = bg.c((EntityPlayer)entityPlayerMP);
                    try {
                        if (bg2 == null) {
                            return;
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                    }
                    k_0 k_02 = k_0.a((Entity)bg2);
                    try {
                        try {
                            nBTTagCompound.func_74778_a("sexmod:CustomModel" + k_02.toString(), c82.c);
                            if (!bl3 || !bl4) break block16;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                        }
                        nBTTagCompound.func_74778_a("sexmod:GirlSpecific" + k_02.toString(), bi.b(c82.a));
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                    }
                }
            });
            return null;
        }

        boolean a(bi bi2, List<Integer> list) {
            block5: {
                ArrayList<Integer> arrayList = bi2.S();
                try {
                    int n = 0;
                    while (true) {
                        block6: {
                            try {
                                if (n >= arrayList.size()) break block5;
                                if (arrayList.get(n) > list.get(n)) break block6;
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                                throw com.schnurritv.sexmod.c8$a.a(indexOutOfBoundsException);
                            }
                            return false;
                        }
                        ++n;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    return false;
                }
            }
            return true;
        }

        private static IndexOutOfBoundsException a(IndexOutOfBoundsException indexOutOfBoundsException) {
            return indexOutOfBoundsException;
        }
    }
}

