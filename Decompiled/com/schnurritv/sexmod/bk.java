/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.client.event.ClientChatEvent
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.network.FMLNetworkEvent$ClientConnectedToServerEvent
 *  net.minecraftforge.fml.common.network.FMLNetworkEvent$ClientDisconnectionFromServerEvent
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.apache.logging.log4j.Level
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.ad;
import com.schnurritv.sexmod.as;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bQ;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.k_0;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Level;
import software.bernie.geckolib3.geo.raw.pojo.RawGeoModel;
import software.bernie.geckolib3.geo.raw.tree.RawGeometryTree;
import software.bernie.geckolib3.geo.render.GeoBuilder;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.resource.GeckoLibCache;

public class bk {
    public static final String b = "sexmod/custom_models";
    static final String d = "sexmod/custom_models/whitelisted_servers.txt";
    public static final String a = "sexmod_custom_models";
    static Map<String, b> e = new HashMap<String, b>();
    public static boolean c = false;

    public static Map<String, b> e() {
        return e;
    }

    public static boolean k(String string) {
        boolean bl2;
        try {
            bl2 = e.get(string) != null;
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        return bl2;
    }

    public static int a(boolean bl2) {
        bk.c(bl2);
        return bk.b(bl2);
    }

    static void b(Level level, String string) {
        block3: {
            block2: {
                try {
                    if (!(Main.proxy instanceof ClientProxy)) break block2;
                    bk.a(level, string);
                    break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            Main.LOGGER.log(level, string);
        }
    }

    public static void c(boolean bl2) {
        try {
            if (bl2) {
                bk.g();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        e.clear();
    }

    public static void c() {
        at_0.a.sendToServer((IMessage)new as());
    }

    @SideOnly(value=Side.CLIENT)
    public static boolean h() {
        ServerData serverData = Minecraft.func_71410_x().func_147104_D();
        try {
            if (serverData == null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        return bk.i(serverData.field_78845_b);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(String string) {
        File file = new File(d);
        file.mkdirs();
        HashSet<Object> hashSet = new HashSet<String>();
        if (file.exists()) {
            hashSet = bk.d();
        }
        hashSet.add(string);
        file.delete();
        file = new File(d);
        try {
            FileWriter fileWriter;
            block17: {
                fileWriter = new FileWriter(file);
                Throwable throwable = null;
                try {
                    for (String string2 : hashSet) {
                        fileWriter.write(string2 + "\n");
                    }
                }
                catch (Throwable throwable4) {
                    try {
                        throwable = throwable4;
                        throw throwable4;
                    }
                    catch (Throwable throwable5) {
                        block16: {
                            try {
                                if (fileWriter == null) throw throwable5;
                                if (throwable == null) break block16;
                            }
                            catch (Throwable throwable2) {
                                throw bk.a(throwable2);
                            }
                            try {
                                fileWriter.close();
                                throw throwable5;
                            }
                            catch (Throwable throwable7) {
                                throwable.addSuppressed(throwable7);
                                throw throwable5;
                            }
                        }
                        fileWriter.close();
                        throw throwable5;
                    }
                }
                try {
                    if (fileWriter == null) return;
                    if (throwable == null) break block17;
                }
                catch (Throwable throwable3) {
                    throw bk.a(throwable3);
                }
                try {
                    fileWriter.close();
                    return;
                }
                catch (Throwable throwable3) {
                    throwable.addSuppressed(throwable3);
                    return;
                }
            }
            fileWriter.close();
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public static boolean i(String string) {
        return bk.d().contains(string);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static HashSet<String> d() {
        var0 = new File("sexmod/custom_models/whitelisted_servers.txt");
        try {
            var0.createNewFile();
        }
        catch (Exception var1_1) {
            var1_1.printStackTrace();
        }
        var1_2 = new HashSet<String>();
        try {
            block20: {
                block21: {
                    var2_3 = new BufferedReader(new FileReader(var0));
                    var3_5 = null;
                    ** try [egrp 2[TRYBLOCK] [3, 4 : 49->73)] { 
lbl13:
                    // 1 sources

                    break block21;
lbl14:
                    // 1 sources

                    catch (Throwable var4_8) {
                        try {
                            var3_5 = var4_8;
                            throw var4_8;
                        }
lbl18:
                        // 2 sources

                        catch (Throwable var5_9) {
                            block19: {
                                try {
                                    if (var2_3 == null) throw var5_9;
                                    if (var3_5 == null) break block19;
                                }
                                catch (Exception v0) {
                                    throw bk.a(v0);
                                }
                                try {
                                    var2_3.close();
                                    throw var5_9;
                                }
                                catch (Throwable var6_10) {
                                    var3_5.addSuppressed(var6_10);
                                    throw var5_9;
                                }
                            }
                            var2_3.close();
                            throw var5_9;
                        }
                    }
                }
                while (true) {
                    var4_6 = var2_3.readLine();
                    try {
                        if (var4_6 == null) break;
                        var1_2.add(var4_6);
                    }
                    catch (Exception v1) {
                        throw bk.a(v1);
                    }
                }
                try {
                    if (var2_3 == null) return var1_2;
                    if (var3_5 == null) break block20;
                }
                catch (Exception v2) {
                    throw bk.a(v2);
                }
                try {
                    var2_3.close();
                    return var1_2;
                }
                catch (Throwable var4_7) {
                    var3_5.addSuppressed(var4_7);
                    return var1_2;
                }
            }
            var2_3.close();
            return var1_2;
        }
        catch (IOException var2_4) {
            var2_4.printStackTrace();
            return new HashSet<String>();
        }
    }

    public static float d(String string) {
        b b10 = e.get(string);
        try {
            if (b10 == null) {
                return 0.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        return b10.a();
    }

    @SideOnly(value=Side.CLIENT)
    static void g() {
        for (Map.Entry<String, b> entry : e.entrySet()) {
            b b10 = entry.getValue();
            try {
                if (b10 == null) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
            ResourceLocation resourceLocation = b10.h();
            ResourceLocation resourceLocation2 = b10.d();
            try {
                if (resourceLocation != null) {
                    GeckoLibCache.getInstance().getGeoModels().remove(resourceLocation);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
            try {
                if (resourceLocation2 == null) continue;
                Minecraft.func_71410_x().field_71446_o.func_147645_c(resourceLocation2);
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    static void a(Level level, String string) {
        EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
        try {
            if (entityPlayerSP == null) {
                Main.LOGGER.log(level, string);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        TextFormatting textFormatting = Level.DEBUG.equals((Object)level) ? TextFormatting.DARK_GREEN : (Level.ERROR.equals((Object)level) ? TextFormatting.RED : TextFormatting.WHITE);
        entityPlayerSP.func_145747_a((ITextComponent)new TextComponentString(textFormatting.toString() + string));
    }

    public static String f() {
        try {
            if (Main.proxy instanceof ClientProxy) {
                return bk.b();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        return a;
    }

    @SideOnly(value=Side.CLIENT)
    public static String b() {
        Minecraft minecraft = Minecraft.func_71410_x();
        ServerData serverData = minecraft.func_147104_D();
        try {
            if (serverData == null) {
                return "sexmod/custom_models/singleplayer";
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        String string = serverData.field_78845_b;
        return "sexmod/custom_models/" + string;
    }

    public static int b(boolean bl2) {
        bk.b(Level.INFO, "loading up custom models...");
        String string2 = bk.f();
        File file2 = new File(string2);
        file2.mkdirs();
        String[] stringArray = file2.list((file, string) -> new File(file, string).isDirectory());
        try {
            if (stringArray == null) {
                bk.b(Level.ERROR, String.format("Something is wrong with the custom models folder at '%s'. Check if it exists, if not - make the directory yourself because Minecraft cannot do it itself for some reason", file2.getAbsolutePath()));
                return -1;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        bk.b(Level.INFO, String.format("found %s custom model(s)", stringArray.length));
        int n = 0;
        for (String string3 : stringArray) {
            String string4 = bk.a(string3, string2);
            try {
                if (!"".equals(string4)) {
                    bk.b(Level.ERROR, string4);
                    return -1;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
            string4 = bk.a(string3, string2, bl2);
            try {
                if (!"".equals(string4)) {
                    bk.b(Level.ERROR, string4);
                    return -1;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
            ++n;
        }
        bk.b(Level.DEBUG, String.format("successfully registered %s custom models", n));
        return 0;
    }

    static String a(String string, String string2) {
        String string3 = String.format("%s/%s", string2, string);
        File file = new File(String.format("%s/%s.geo.json", string3, string));
        File file2 = new File(String.format("%s/%s.png", string3, string));
        File file3 = new File(String.format("%s/%s.cfg", string3, string));
        try {
            if (!file.exists()) {
                return String.format("couldn't find model File for '%s'. It should have been at '%s'. Are you sure it exists?", string, file.getAbsolutePath());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        try {
            if (!file2.exists()) {
                return String.format("couldn't find texture File for '%s'. It should have been at '%s'. Are you sure it exists?", string, file2.getAbsolutePath());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        try {
            if (!file3.exists()) {
                return String.format("couldn't find cfg File for '%s'. It should have been at '%s'. Are you sure it exists?", string, file3.getAbsolutePath());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk.a(runtimeException);
        }
        return "";
    }

    @SideOnly(value=Side.CLIENT)
    static ResourceLocation a(String string, File file) throws Exception {
        BufferedImage bufferedImage = ImageIO.read(file);
        return Minecraft.func_71410_x().field_71446_o.func_110578_a(string, new DynamicTexture(bufferedImage));
    }

    /*
     * Exception decompiling
     */
    @SideOnly(value=Side.CLIENT)
    static RawGeoModel a(File var0) throws IOException {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 14[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static String a(String string, String string2, boolean bl2) {
        try {
            if (e.get(string) != null) {
                return String.format("already registered '%s'... honestly, unsure how this could happen lol", string);
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        String string3 = String.format("%s/%s/", string2, string);
        String string4 = string3 + string + ".cfg";
        File file = new File(string4);
        try {
            if (!file.exists()) {
                return String.format("couldn't find cfg File for '%s'. It should have been at '%s'. Are you sure it exists?", string, string4);
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        b b10 = new b(file, string);
        try {
            if (b10.k != null) {
                return b10.k;
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        String string5 = string3 + string + ".png";
        File file2 = new File(string5);
        try {
            if (!file2.exists()) {
                return String.format("The texture for the custom model '%s' couldn't be found at '%s' are you sure it exists?", string, string5);
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        ResourceLocation resourceLocation = null;
        if (bl2) {
            try {
                resourceLocation = bk.a(string, file2);
            }
            catch (IOException iOException) {
                return String.format("The texture for the custom model '%s' at '%s' appears to be corrupted. Try making a new one", string, string5);
            }
            catch (Exception exception) {
                return String.format("Couldn't load the texture for the custom model '%s' at '%s'. Maybe try increasing the amount of RAM of ur Minecraft client", string, file2);
            }
        }
        ResourceLocation resourceLocation2 = new ResourceLocation("sexmod", string + "Model");
        String string6 = string3 + string + ".geo.json";
        File file3 = new File(string6);
        try {
            if (!file3.exists()) {
                return String.format("The geo model for the custom model '%s' couldn't be found at '%s' are you sure it exists?", string, string6);
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        if (bl2) {
            RawGeoModel rawGeoModel;
            try {
                rawGeoModel = bk.a(file3);
            }
            catch (IOException iOException) {
                return String.format("The geo model for the custom model '%s' at '%s' appears to be corrupted. Try replacing it.", string, string6);
            }
            try {
                RawGeometryTree rawGeometryTree = RawGeometryTree.parseHierarchy(rawGeoModel, resourceLocation2);
                GeoModel geoModel = GeoBuilder.getGeoBuilder(resourceLocation2.func_110624_b()).constructGeoModel(rawGeometryTree);
                GeckoLibCache.getInstance().getGeoModels().put(resourceLocation2, geoModel);
            }
            catch (Exception exception) {
                return String.format("The geo model for the custom model '%s' at '%s' appears to be corrupted. Try replacing it.", string, string6);
            }
        }
        try {
            if (bl2) {
                b10.b(resourceLocation2);
                b10.a(resourceLocation);
            }
        }
        catch (IOException iOException) {
            throw bk.a(iOException);
        }
        e.put(string, b10);
        bk.b(Level.DEBUG, String.format("successfully registered custom model '%s'", string));
        return "";
    }

    public static ResourceLocation h(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The custom model for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return null;
        }
        return b10.h();
    }

    public static ResourceLocation c(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The custom texture for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return null;
        }
        return b10.d();
    }

    public static GeoModel j(String string) {
        return GeckoLibCache.getInstance().getGeoModels().get(bk.h(string));
    }

    public static bQ g(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The ClothingType for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return bQ.HEAD;
        }
        return b10.i;
    }

    public static HashSet<k_0> a(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The HashSet<GirlType> for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return new HashSet<k_0>();
        }
        return b10.f;
    }

    public static HashSet<String> f(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The HashSet<String> for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return new HashSet<String>();
        }
        return b10.b;
    }

    public static String b(String string) {
        b b10;
        block4: {
            block5: {
                b10 = e.get(string);
                try {
                    try {
                        if (b10 != null) break block4;
                        if (string.equals("cross")) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bk.a(runtimeException);
                    }
                    System.out.printf("The author for '%s', hasn't been registered, but gamers tried to use it anyways. Crash is imminent%n", string);
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            return "";
        }
        return b10.a;
    }

    @Nullable
    public static b l(String string) {
        return e.get(string);
    }

    public static HashMap<bQ, List<String>> a(bi bi2) {
        HashMap<bQ, List<String>> hashMap = new HashMap<bQ, List<String>>();
        for (Object object : bQ.values()) {
            hashMap.put((bQ)((Object)object), new ArrayList());
        }
        for (Map.Entry entry : e.entrySet()) {
            Object object;
            String string = (String)entry.getKey();
            object = (b)entry.getValue();
            bQ bQ2 = ((b)object).i;
            List<String> list = hashMap.get((Object)bQ2);
            try {
                try {
                    if (!((b)object).f.isEmpty() && !((b)object).f.contains((Object)k_0.a((Entity)bi2))) {
                        continue;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bk.a(runtimeException);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk.a(runtimeException);
            }
            list.add(string);
            hashMap.put(bQ2, list);
        }
        return hashMap;
    }

    public static HashMap<String, Float> a() {
        HashMap<String, Float> hashMap = new HashMap<String, Float>();
        for (Map.Entry<String, b> entry : bk.e().entrySet()) {
            hashMap.put(entry.getKey(), Float.valueOf(entry.getValue().a()));
        }
        return hashMap;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    public static class b {
        bQ i;
        HashSet<k_0> f;
        HashSet<String> b;
        String a;
        String j;
        boolean h;
        ad c;
        float m;
        float l;
        ResourceLocation d;
        ResourceLocation g;
        public String k;
        float e;

        /*
         * Could not resolve type clashes
         * Unable to fully structure code
         */
        public b(File var1_1, String var2_2) {
            block57: {
                block56: {
                    block55: {
                        block54: {
                            block53: {
                                block52: {
                                    block51: {
                                        block50: {
                                            block49: {
                                                super();
                                                this.f = new HashSet<E>();
                                                this.b = new HashSet<E>();
                                                this.m = 1.0f;
                                                this.l = 0.0f;
                                                this.k = null;
                                                if (var2_2.contains(" ")) ** GOTO lbl15
                                                if (var2_2.contains("#")) ** GOTO lbl15
                                                try {
                                                    block58: {
                                                        if (!var2_2.contains("$")) break block49;
                                                        break block58;
                                                        catch (FileNotFoundException v0) {
                                                            throw com.schnurritv.sexmod.bk$b.a(v0);
                                                        }
                                                    }
                                                    this.k = String.format("You cannot call your custom model '%s'. '#', '$' and spaces are illegal characters", new Object[]{var2_2});
                                                    return;
                                                }
                                                catch (FileNotFoundException v1) {
                                                    throw com.schnurritv.sexmod.bk$b.a(v1);
                                                }
                                            }
                                            try {
                                                if ("cross".equalsIgnoreCase(var2_2)) {
                                                    this.k = "You cannot call your custom model 'cross'. Im sorry, but I need that specific name for internal stuff";
                                                    return;
                                                }
                                            }
                                            catch (FileNotFoundException v2) {
                                                throw com.schnurritv.sexmod.bk$b.a(v2);
                                            }
                                            var3_3 = new Properties();
                                            try {
                                                var4_4 = new FileInputStream(var1_1);
                                            }
                                            catch (FileNotFoundException var5_5) {
                                                this.k = String.format("couldn't find cfg File for '%s'. It should have been at '%s'. Are you sure it exists?", new Object[]{var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                            try {
                                                var3_3.load(var4_4);
                                            }
                                            catch (IOException var5_6) {
                                                this.k = String.format("couldn't read the cfg File for '%s' at '%s'. It appears to be corrupted. Try making a new one", new Object[]{var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                            var5_7 = var3_3.getProperty("wear_type");
                                            try {
                                                if (var5_7 == null) {
                                                    this.k = String.format("The cfg File for the model '%s' at '%s' is missing the 'wear_type'. Go to the bottom of the cfg File and write 'wear_type=HEAD'. Check the cfg files of my examples to see what values for 'wear_type' are possible", new Object[]{var2_2, var1_1.getAbsolutePath()});
                                                    return;
                                                }
                                            }
                                            catch (FileNotFoundException v3) {
                                                throw com.schnurritv.sexmod.bk$b.a(v3);
                                            }
                                            try {
                                                var5_7 = var5_7.replace(" ", "");
                                                this.i = bQ.valueOf(var5_7);
                                            }
                                            catch (IllegalArgumentException var6_8) {
                                                this.k = String.format("you entered '%s' into the 'wear_type' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'wear_type", new Object[]{var5_7, var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                            if (!bQ.CUSTOM_BONE.equals((Object)this.i)) break block50;
                                            try {
                                                block59: {
                                                    this.j = var3_3.getProperty("custom_bone");
                                                    if (!"".equals(this.j)) break block50;
                                                    break block59;
                                                    catch (FileNotFoundException v4) {
                                                        throw com.schnurritv.sexmod.bk$b.a(v4);
                                                    }
                                                }
                                                this.k = String.format("You selected CUSTOM_BONE as the 'wear_type' in the cfg file for '%s' at '%s', yet you left the 'custom_bone' field right underneath it empty. If you want ur model to be parented to a specific bone, you have to enter the name of that bone at the field 'custom_bone'.", new Object[]{var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                            catch (FileNotFoundException v5) {
                                                throw com.schnurritv.sexmod.bk$b.a(v5);
                                            }
                                        }
                                        var6_9 = var3_3.getProperty("which_girls");
                                        var6_9 = var6_9.replace(" ", "");
                                        var7_10 = var6_9.split(",");
                                        for (String[] var11_17 : var7_10) {
                                            try {
                                                if ("".equals(var11_17)) {
                                                    continue;
                                                }
                                            }
                                            catch (FileNotFoundException v6) {
                                                throw com.schnurritv.sexmod.bk$b.a(v6);
                                            }
                                            try {
                                                this.f.add(k_0.valueOf((String)var11_17));
                                            }
                                            catch (IllegalArgumentException var12_18) {
                                                this.k = String.format("you entered '%s' as one of the girls, you put into the 'which_girls' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'which_girls'.", new Object[]{var11_17, var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                        }
                                        var8_11 = var3_3.getProperty("which_lighting");
                                        try {
                                            if (var8_11 == null) {
                                                this.k = String.format("The %s's cfg file at '%s' doesn't contain the field 'which_lighting'. Go to the bottom of the cfg file and write either 'which_lighting=DEFAULT', 'which_lighting=SEXMOD', or 'which_lighting=NONE'.", new Object[]{var2_2, var1_1.getAbsolutePath()});
                                                return;
                                            }
                                        }
                                        catch (FileNotFoundException v7) {
                                            throw com.schnurritv.sexmod.bk$b.a(v7);
                                        }
                                        var8_11 = var8_11.replace(" ", "");
                                        try {
                                            this.c = ad.valueOf((String)var8_11);
                                        }
                                        catch (IllegalArgumentException var9_13) {
                                            this.k = String.format("you entered '%s' into the 'which_lighting' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'which_lighting'.", new Object[]{var8_11, var2_2, var1_1.getAbsolutePath()});
                                        }
                                        var9_14 = var3_3.getProperty("author");
                                        if (var9_14 == null) ** GOTO lbl109
                                        try {
                                            block60: {
                                                if (!"".equals(var9_14)) break block51;
                                                break block60;
                                                catch (FileNotFoundException v8) {
                                                    throw com.schnurritv.sexmod.bk$b.a(v8);
                                                }
                                            }
                                            this.a = "anon";
                                            break block52;
                                        }
                                        catch (FileNotFoundException v9) {
                                            throw com.schnurritv.sexmod.bk$b.a(v9);
                                        }
                                    }
                                    this.a = var9_14;
                                }
                                var10_16 = var3_3.getProperty("bones_to_hide");
                                try {
                                    if (var10_16 == null || "".equals(var10_16)) break block53;
                                }
                                catch (FileNotFoundException v10) {
                                    throw com.schnurritv.sexmod.bk$b.a(v10);
                                }
                                var10_16 = var10_16.replace(" ", "");
                                var11_17 = var10_16.split(",");
                                this.b.addAll(Arrays.asList(var11_17));
                            }
                            var11_17 = var3_3.getProperty("enable_when_nude");
                            try {
                                if (var11_17 != null) break block54;
                                this.h = false;
                                break block55;
                            }
                            catch (FileNotFoundException v11) {
                                throw com.schnurritv.sexmod.bk$b.a(v11);
                            }
                        }
                        var11_17 = var11_17.replace(" ", "");
                        this.h = var11_17.equalsIgnoreCase("yes");
                    }
                    var12_19 = var3_3.getProperty("gui_size_factor");
                    try {
                        if (var12_19 == null || "".equals(var12_19)) break block56;
                    }
                    catch (FileNotFoundException v12) {
                        throw com.schnurritv.sexmod.bk$b.a(v12);
                    }
                    var12_19 = var12_19.replace(" ", "");
                    var12_19 = var12_19.replace(",", ".");
                    try {
                        this.m = Float.parseFloat(var12_19);
                    }
                    catch (NumberFormatException var13_20) {
                        this.k = String.format("you entered '%s' into the 'gui_size_factor' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'gui_size_factor'.", new Object[]{var12_19, var2_2, var1_1.getAbsolutePath()});
                    }
                }
                var13_21 = var3_3.getProperty("gui_vertical_positioning");
                try {
                    if (var13_21 == null || "".equals(var13_21)) break block57;
                }
                catch (FileNotFoundException v13) {
                    throw com.schnurritv.sexmod.bk$b.a(v13);
                }
                var13_21 = var13_21.replace(" ", "");
                var13_21 = var13_21.replace(",", ".");
                try {
                    this.l = Float.parseFloat(var13_21);
                }
                catch (NumberFormatException var14_22) {
                    this.k = String.format("you entered '%s' into the 'gui_vertical_positioning' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'gui_vertical_positioning'.", new Object[]{var13_21, var2_2, var1_1.getAbsolutePath()});
                }
            }
            var14_23 = var3_3.getProperty("version");
            var14_23 = var14_23.replace(" ", "");
            var14_23 = var14_23.replace(",", ".");
            try {
                this.e = Float.parseFloat(var14_23);
            }
            catch (NumberFormatException var15_24) {
                this.k = String.format("you entered '%s' into the 'versionString' field of the %s's cfg file at '%s'. This is not a valid value. Check my examples on what valid values are to enter into the field 'versionString'.", new Object[]{var14_23, var2_2, var1_1.getAbsolutePath()});
            }
        }

        public String k() {
            return this.j;
        }

        public ad g() {
            return this.c;
        }

        public float f() {
            return this.l;
        }

        public float c() {
            return this.m;
        }

        public bQ l() {
            return this.i;
        }

        public HashSet<k_0> i() {
            return this.f;
        }

        public String e() {
            return this.a;
        }

        public boolean j() {
            return this.h;
        }

        public HashSet<String> b() {
            return this.b;
        }

        public ResourceLocation d() {
            return this.d;
        }

        public void a(ResourceLocation resourceLocation) {
            this.d = resourceLocation;
        }

        public ResourceLocation h() {
            return this.g;
        }

        public void b(ResourceLocation resourceLocation) {
            this.g = resourceLocation;
        }

        public float a() {
            return this.e;
        }

        private static FileNotFoundException a(FileNotFoundException fileNotFoundException) {
            return fileNotFoundException;
        }
    }

    public static class a {
        boolean a = false;

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void a(ClientChatEvent clientChatEvent) {
            String string = clientChatEvent.getOriginalMessage();
            try {
                if (!"id".equals(string)) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.bk$a.a(runtimeException);
            }
            EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
            List list = entityPlayerSP.field_70170_p.func_72872_a(bi.class, entityPlayerSP.func_174813_aQ().func_186662_g(10.0));
            bi bi2 = null;
            for (bi bi3 : list) {
                if (bi2 == null) {
                    bi2 = bi3;
                    continue;
                }
                if (!(entityPlayerSP.func_70032_d((Entity)bi3) < entityPlayerSP.func_70032_d((Entity)bi2))) continue;
                bi2 = bi3;
            }
            try {
                if (bi2 == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.bk$a.a(runtimeException);
            }
            entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString(bi2.A().toString()), false);
            clientChatEvent.setCanceled(true);
        }

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void a(FMLNetworkEvent.ClientConnectedToServerEvent clientConnectedToServerEvent) {
            Minecraft minecraft = Minecraft.func_71410_x();
            minecraft.func_152343_a(() -> bk.b(true));
            this.a = false;
        }

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void a(EntityJoinWorldEvent entityJoinWorldEvent) {
            try {
                if (!entityJoinWorldEvent.getEntity().equals((Object)Minecraft.func_71410_x().field_71439_g)) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.bk$a.a(runtimeException);
            }
            try {
                if (this.a) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.bk$a.a(runtimeException);
            }
            try {
                this.a = true;
                if (bk.h()) {
                    bk.c();
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.bk$a.a(runtimeException);
            }
        }

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void a(FMLNetworkEvent.ClientDisconnectionFromServerEvent clientDisconnectionFromServerEvent) {
            Minecraft.func_71410_x().func_152344_a(() -> bk.c(true));
            this.a = false;
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

