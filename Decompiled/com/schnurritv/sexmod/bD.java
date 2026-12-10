/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.apache.commons.io.FileUtils
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bk;
import io.netty.buffer.ByteBuf;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.io.FileUtils;

public class bD
implements IMessage {
    boolean f;
    List<String> d = new ArrayList<String>();
    byte[] e;
    a b;
    String c;
    int a = 0;

    public bD() {
    }

    public bD(List<String> list) {
        this.d = list;
    }

    public bD(byte[] byArray, a a10, String string) {
        this.e = byArray;
        this.b = a10;
        this.c = string;
    }

    public int a() {
        return this.a;
    }

    public void a(int n) {
        this.a = n;
    }

    public void fromBytes(ByteBuf byteBuf) {
        block10: {
            block11: {
                try {
                    try {
                        if (!(Main.proxy instanceof ClientProxy)) break block10;
                        if (bk.h()) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bD.a(runtimeException);
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw bD.a(runtimeException);
                }
            }
            this.c = ByteBufUtils.readUTF8String((ByteBuf)byteBuf);
            this.b = com.schnurritv.sexmod.bD$a.valueOf(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
            this.a = byteBuf.readInt();
            int n = byteBuf.readInt();
            this.e = new byte[n];
            try {
                for (int j = 0; j < n; ++j) {
                    this.e[j] = byteBuf.readByte();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bD.a(runtimeException);
            }
            this.f = true;
            return;
        }
        int n = byteBuf.readInt();
        try {
            for (int j = 0; j < n; ++j) {
                this.d.add(ByteBufUtils.readUTF8String((ByteBuf)byteBuf));
            }
        }
        catch (RuntimeException runtimeException) {
            throw bD.a(runtimeException);
        }
        this.f = true;
    }

    public void toBytes(ByteBuf byteBuf) {
        if (Main.proxy instanceof ClientProxy) {
            byteBuf.writeInt(this.d.size());
            for (String string : this.d) {
                ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)string);
            }
            return;
        }
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.c);
        ByteBufUtils.writeUTF8String((ByteBuf)byteBuf, (String)this.b.toString());
        byteBuf.writeInt(this.a);
        byteBuf.writeInt(this.e.length);
        for (byte by : this.e) {
            byteBuf.writeByte((int)by);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static enum a {
        CFG(".cfg"),
        PNG(".png"),
        GEO(".geo.json");

        public String ending;

        private a(String string2) {
            this.ending = string2;
        }
    }

    public static class b
    implements IMessageHandler<bD, IMessage> {
        static int a = 0;

        @SideOnly(value=Side.CLIENT)
        void a(String string) {
            Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString(string));
        }

        @SideOnly(value=Side.CLIENT)
        void a() {
            Minecraft.func_71410_x().func_152343_a(() -> bk.a(true));
        }

        /*
         * Loose catch block
         */
        public IMessage a(bD bD2, MessageContext messageContext) {
            block27: {
                block34: {
                    int n;
                    int n2;
                    String string;
                    block33: {
                        String string2;
                        block29: {
                            block28: {
                                try {
                                    if (!bD2.f) {
                                        System.out.println("received an invalid Message @DownloadServerModel :(");
                                        return null;
                                    }
                                }
                                catch (Throwable throwable) {
                                    throw com.schnurritv.sexmod.bD$b.a(throwable);
                                }
                                if (!messageContext.side.isClient()) break block27;
                                try {
                                    block35: {
                                        if (bk.h()) break block28;
                                        break block35;
                                        catch (Throwable throwable) {
                                            throw com.schnurritv.sexmod.bD$b.a(throwable);
                                        }
                                    }
                                    return null;
                                }
                                catch (Throwable throwable) {
                                    throw com.schnurritv.sexmod.bD$b.a(throwable);
                                }
                            }
                            string = bD2.c;
                            a a10 = bD2.b;
                            byte[] byArray = bD2.e;
                            string2 = bk.f() + "/" + string;
                            File file = new File(string2);
                            file.mkdirs();
                            File file2 = new File(string2 + "/" + string + a10.ending);
                            try {
                                Throwable throwable;
                                FileOutputStream fileOutputStream;
                                block30: {
                                    fileOutputStream = new FileOutputStream(file2);
                                    throwable = null;
                                    fileOutputStream.write(byArray);
                                    if (fileOutputStream == null) break block29;
                                    if (throwable == null) break block30;
                                    try {
                                        fileOutputStream.close();
                                    }
                                    catch (Throwable throwable2) {
                                        throwable.addSuppressed(throwable2);
                                    }
                                    break block29;
                                }
                                fileOutputStream.close();
                                break block29;
                                catch (Throwable throwable3) {
                                    try {
                                        throwable = throwable3;
                                        throw throwable3;
                                    }
                                    catch (Throwable throwable4) {
                                        block31: {
                                            block32: {
                                                try {
                                                    if (fileOutputStream == null) break block31;
                                                    if (throwable == null) break block32;
                                                }
                                                catch (Throwable throwable5) {
                                                    throw com.schnurritv.sexmod.bD$b.a(throwable5);
                                                }
                                                try {
                                                    fileOutputStream.close();
                                                }
                                                catch (Throwable throwable6) {
                                                    throwable.addSuppressed(throwable6);
                                                }
                                                break block31;
                                            }
                                            fileOutputStream.close();
                                        }
                                        throw throwable4;
                                    }
                                }
                            }
                            catch (IOException iOException) {
                                iOException.printStackTrace();
                            }
                        }
                        n2 = 0;
                        n = com.schnurritv.sexmod.bD$a.values().length;
                        for (a a11 : com.schnurritv.sexmod.bD$a.values()) {
                            try {
                                if (!new File(string2 + "/" + string + a11.ending).exists()) continue;
                                ++n2;
                            }
                            catch (Throwable throwable) {
                                throw com.schnurritv.sexmod.bD$b.a(throwable);
                            }
                        }
                        try {
                            if (n2 != n) break block33;
                            this.a(String.format("%sSuccessfully downloaded the custom model '%s%s%s'!", TextFormatting.GREEN, TextFormatting.YELLOW, string, TextFormatting.GREEN));
                            break block34;
                        }
                        catch (Throwable throwable) {
                            throw com.schnurritv.sexmod.bD$b.a(throwable);
                        }
                    }
                    this.a(String.format("%sdownloading custom model '%s%s%s' (%s/%s)...", TextFormatting.GRAY, TextFormatting.YELLOW, string, TextFormatting.GRAY, n2, n));
                }
                try {
                    if (++a < bD2.a) {
                        return null;
                    }
                }
                catch (Throwable throwable) {
                    throw com.schnurritv.sexmod.bD$b.a(throwable);
                }
                a = 0;
                this.a();
                return null;
            }
            MinecraftServer minecraftServer = FMLCommonHandler.instance().getMinecraftServerInstance();
            minecraftServer.func_152344_a(() -> {
                List<String> list = bD2.d;
                ArrayList<bD> arrayList = new ArrayList<bD>();
                for (String object : list) {
                    String string = "sexmod_custom_models/" + object;
                    for (a a10 : com.schnurritv.sexmod.bD$a.values()) {
                        File file = new File(string + "/" + object + a10.ending);
                        try {
                            if (!file.exists()) {
                                System.out.println(file.getAbsolutePath() + " doesnt exist lol");
                                continue;
                            }
                        }
                        catch (IOException iOException) {
                            throw com.schnurritv.sexmod.bD$b.a(iOException);
                        }
                        byte[] byArray = null;
                        try {
                            byArray = FileUtils.readFileToByteArray((File)file);
                        }
                        catch (IOException iOException) {
                            throw new RuntimeException(iOException);
                        }
                        try {
                            if (byArray == null) {
                                continue;
                            }
                        }
                        catch (IOException iOException) {
                            throw com.schnurritv.sexmod.bD$b.a(iOException);
                        }
                        arrayList.add(new bD(byArray, a10, object));
                    }
                }
                int n = arrayList.size();
                for (bD bD3 : arrayList) {
                    bD3.a(n);
                    minecraftServer.func_152344_a(() -> at_0.a.sendTo((IMessage)bD3, messageContext.getServerHandler().field_147369_b));
                }
            });
            return null;
        }

        private static Throwable a(Throwable throwable) {
            return throwable;
        }
    }
}

