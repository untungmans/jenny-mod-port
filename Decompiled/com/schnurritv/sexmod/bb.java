/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Vector4f
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.ActiveRenderInfo
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.an_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bn_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.cU;
import java.util.HashSet;
import java.util.UUID;
import javax.vecmath.Vector4f;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class bb
extends bn_0 {
    static final ResourceLocation G = new ResourceLocation("sexmod", "textures/line.png");

    public bb(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    @Override
    protected Vec3i c(String string) {
        String[] stringArray;
        block24: {
            block23: {
                stringArray = cC.a(this.g);
                try {
                    if (stringArray.length < 8) {
                        return E;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bb.a(runtimeException);
                }
                try {
                    if (string.contains("band")) {
                        return bg_0.M;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bb.a(runtimeException);
                }
                try {
                    try {
                        if (!string.contains("eyeColor") && !string.contains("eyeColor2")) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bb.a(runtimeException);
                    }
                    return bg_0.b(stringArray[8]);
                }
                catch (RuntimeException runtimeException) {
                    throw bb.a(runtimeException);
                }
            }
            try {
                try {
                    if (!string.contains("variant") && !string.contains("boob")) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw bb.a(runtimeException);
                }
                return bg_0.c(stringArray[7]);
            }
            catch (RuntimeException runtimeException) {
                throw bb.a(runtimeException);
            }
        }
        try {
            if (string.contains("hair")) {
                return bg_0.d(stringArray[6]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        try {
            if (bg_0.H.contains(string)) {
                return bg_0.c(stringArray[7]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        try {
            if (bg_0.y.contains(string)) {
                return bg_0.d(stringArray[6]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        return E;
    }

    @Override
    protected Vector4f a(String string, float f2, float f3, float f4) {
        if (string.startsWith("crown")) {
            ItemStack itemStack = (ItemStack)this.g.func_184212_Q().func_187225_a(bs.G);
            try {
                if (itemStack.func_190926_b()) {
                    return super.a(string, f2, f3, f4);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bb.a(runtimeException);
            }
            ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
            ItemArmor.ArmorMaterial armorMaterial = itemArmor.func_82812_d();
            float f5 = 0.0f;
            switch (armorMaterial) {
                case GOLD: {
                    f5 = 1.0f;
                    break;
                }
                case CHAIN: 
                case IRON: {
                    f5 = 2.0f;
                    break;
                }
                case LEATHER: {
                    f5 = 4.0f;
                    int n = itemArmor.func_82814_b(itemStack);
                    float f6 = (float)(n >> 16 & 0xFF) / 255.0f;
                    float f7 = (float)(n >> 8 & 0xFF) / 255.0f;
                    float f8 = (float)(n & 0xFF) / 255.0f;
                    f2 = f6;
                    f3 = f7;
                    f4 = f8;
                }
            }
            return new Vector4f(f2, f3, f4, 72.0f * f5 / 4096.0f);
        }
        return super.a(string, f2, f3, f4);
    }

    @Override
    protected boolean b(String string) {
        try {
            if (string.startsWith("crown")) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        return super.b(string);
    }

    @Override
    protected HashSet<String> b() {
        return new HashSet<String>(){
            {
                this.add("boobs");
                this.add("booty");
                this.add("vagina");
                this.add("fuckhole");
                this.add("preggy");
                this.add("LegL");
                this.add("LegR");
                this.add("cheekR");
                this.add("cheekL");
            }
        };
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void a(String var1_1, GeoBone var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 4[SWITCH]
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

    @Override
    public void a(bi bi2, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2 = x;
        try {
            super.a(bi2, d2, d3, d4, f2, f3);
            if (bl2) {
                this.a((cU)this.g, f3);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
    }

    /*
     * Exception decompiling
     */
    an_0 a(ItemStack var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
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

    public void a(cU cU2, float f2) {
        EntityPlayerSP entityPlayerSP;
        block16: {
            try {
                if (cU2 == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bb.a(runtimeException);
            }
            UUID uUID = cU2.q();
            entityPlayerSP = this.n.field_71439_g;
            try {
                block15: {
                    try {
                        try {
                            if (uUID == null) break block15;
                            if (this.n.field_71474_y.field_74320_O != 0) break block16;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bb.a(runtimeException);
                        }
                        if (!entityPlayerSP.getPersistentID().equals(uUID)) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bb.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bb.a(runtimeException);
            }
        }
        EntityPlayer entityPlayer = cU2.w();
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        ItemStack itemStack = (ItemStack)cU2.func_184212_Q().func_187225_a(bs.T);
        try {
            if (itemStack.func_190926_b()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        an_0 an_02 = this.a(itemStack);
        an_02 = new an_0(an_02.b / 255.0f, an_02.c / 255.0f, an_02.a / 255.0f);
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)0.0, (double)0.01, (double)0.0);
        Vec3d vec3d = b1.a(new Vec3d(entityPlayer.field_70142_S, entityPlayer.field_70137_T, entityPlayer.field_70136_U), entityPlayer.func_174791_d(), (double)f2);
        Vec3d vec3d2 = b1.a(new Vec3d(entityPlayerSP.field_70142_S, entityPlayerSP.field_70137_T, entityPlayerSP.field_70136_U), entityPlayerSP.func_174791_d(), (double)f2);
        Vec3d vec3d3 = vec3d.func_178788_d(vec3d2);
        GlStateManager.func_179137_b((double)vec3d3.field_72450_a, (double)vec3d3.field_72448_b, (double)vec3d3.field_72449_c);
        this.n.func_110434_K().func_110577_a(G);
        Vec3d vec3d4 = ActiveRenderInfo.getCameraPosition().func_178787_e(vec3d2);
        float f3 = (float)vec3d4.func_72438_d(vec3d);
        float f4 = Math.abs(f3) / 5.0f;
        float f5 = b1.a(5.0f, 1.0f, b1.b(f4, 0.0f, 1.0f));
        float f6 = b1.a(entityPlayer.field_70760_ar, entityPlayer.field_70761_aq, f2);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidStartR", "braStringMidMid1R", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid1R", "braStringMidMid2R", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid2R", "braStringMidMid3R", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid3R", "braStringMidEndR", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidEndR", "braStringBackR", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringBackR", "braStringRightEndR", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringRightEndR", "braStringRightStartR", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringRightR", "braStringRightL", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidStartL", "braStringMidMid1L", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid1L", "braStringMidMid2L", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid2L", "braStringMidMid3L", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidMid3L", "braStringMidEndL", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringMidEndL", "braStringBackL", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringBackL", "braStringLeftEndL", an_02.b, an_02.c, an_02.a, f5);
        this.a(bufferBuilder, tessellator, cU2, f6, "braStringLeftEndL", "braStringLeftStartL", an_02.b, an_02.c, an_02.a, f5);
        GlStateManager.func_179121_F();
    }

    void a(BufferBuilder bufferBuilder, Tessellator tessellator, bi bi2, float f2, String string, String string2, float f3, float f4, float f5, float f6) {
        bufferBuilder.func_181668_a(1, DefaultVertexFormats.field_181709_i);
        GlStateManager.func_187441_d((float)f6);
        Vec3d vec3d = bi2.b(string, true, f2);
        Vec3d vec3d2 = bi2.b(string2, true, f2);
        bufferBuilder.func_181662_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c).func_187315_a(0.0, 0.0).func_181666_a(f3, f4, f5, 1.0f).func_181675_d();
        bufferBuilder.func_181662_b(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c).func_187315_a(0.0, 0.0).func_181666_a(f3, f4, f5, 1.0f).func_181675_d();
        tessellator.func_78381_a();
    }

    @Override
    protected void a() {
        GlStateManager.func_179137_b((double)0.0, (double)-0.77, (double)-0.05);
        GlStateManager.func_179139_a((double)0.5, (double)0.5, (double)0.5);
    }

    @Override
    protected void a(boolean bl2, ItemStack itemStack) {
        float f2;
        block6: {
            block8: {
                block7: {
                    try {
                        try {
                            super.a(bl2, itemStack);
                            if (itemStack.func_77973_b().func_77661_b(itemStack) != EnumAction.BOW) break block6;
                            if (!bl2) break block7;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bb.a(runtimeException);
                        }
                        GlStateManager.func_179109_b((float)0.1f, (float)0.0f, (float)0.0f);
                        GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                        break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bb.a(runtimeException);
                    }
                }
                GlStateManager.func_179114_b((float)170.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            }
            return;
        }
        try {
            f2 = bl2 ? 70.0f : 180.0f;
        }
        catch (RuntimeException runtimeException) {
            throw bb.a(runtimeException);
        }
        GlStateManager.func_179114_b((float)f2, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179137_b((double)0.0, (double)0.05, (double)-0.03);
    }

    @Override
    protected void a(boolean bl2) {
    }

    @Override
    protected void a(boolean bl2, boolean bl3) {
        block8: {
            block9: {
                block6: {
                    block7: {
                        try {
                            try {
                                super.a(bl2, bl3);
                                if (!bl2) break block6;
                                if (!bl3) break block7;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bb.a(runtimeException);
                            }
                            GlStateManager.func_179137_b((double)0.0, (double)0.2, (double)-0.25);
                            GlStateManager.func_179114_b((float)85.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                            GlStateManager.func_179114_b((float)38.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                            break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bb.a(runtimeException);
                        }
                    }
                    GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179137_b((double)0.0, (double)-0.265, (double)-0.04);
                    break block8;
                }
                try {
                    if (!bl3) break block9;
                    GlStateManager.func_179114_b((float)0.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179114_b((float)150.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                    GlStateManager.func_179114_b((float)0.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179137_b((double)0.0, (double)-0.33, (double)-0.1);
                    break block8;
                }
                catch (RuntimeException runtimeException) {
                    throw bb.a(runtimeException);
                }
            }
            GlStateManager.func_179137_b((double)-0.02, (double)-0.05, (double)-0.05);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

