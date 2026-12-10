/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Vector3f
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.item.ItemStack
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bm_0;
import java.util.HashSet;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bx
 */
public class bx_0
extends bm_0 {
    Vector3f J = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f I = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f F = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f K = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f H = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f G = new Vector3f(0.0f, 0.0f, 0.0f);
    Vector3f E = new Vector3f(0.0f, 0.0f, 0.0f);

    public bx_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    @Override
    protected void a() {
        GlStateManager.func_179109_b((float)0.0f, (float)-1.25f, (float)0.0f);
        GlStateManager.func_179152_a((float)0.8f, (float)0.8f, (float)0.8f);
    }

    @Override
    protected void a(String string, GeoBone geoBone) {
        try {
            if ("slime".equals(string)) {
                this.F = new Vector3f(geoBone.getRotationX(), geoBone.getRotationY(), geoBone.getRotationZ());
                this.J = new Vector3f(geoBone.getScaleX(), geoBone.getScaleY(), geoBone.getScaleZ());
                this.I = new Vector3f(geoBone.getPositionX(), geoBone.getPositionY(), geoBone.getPositionZ());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("upperBody".equals(string)) {
                this.G = new Vector3f(geoBone.getRotationX(), geoBone.getRotationY(), geoBone.getRotationZ());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("torso".equals(string)) {
                this.K = new Vector3f(geoBone.getRotationX(), geoBone.getRotationY(), geoBone.getRotationZ());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("head".equals(string)) {
                this.E = new Vector3f(geoBone.getRotationX(), geoBone.getRotationY(), geoBone.getRotationZ());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("boobs".equals(string)) {
                this.H = new Vector3f(geoBone.getRotationX(), geoBone.getRotationY(), geoBone.getRotationZ());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("figure".equals(string)) {
                geoBone.setRotationX(this.F.x);
                geoBone.setRotationY(this.F.y);
                geoBone.setRotationZ(this.F.z);
                geoBone.setScaleX(this.J.x);
                geoBone.setScaleY(this.J.y);
                geoBone.setScaleZ(this.J.z);
                geoBone.setPositionX(this.I.x);
                geoBone.setPositionY(this.I.y);
                geoBone.setPositionZ(this.I.z);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("dress".equals(string)) {
                geoBone.setRotationX(this.G.x);
                geoBone.setRotationY(this.G.y);
                geoBone.setRotationZ(this.G.z);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("hat".equals(string)) {
                geoBone.setRotationX(this.E.x);
                geoBone.setRotationY(this.E.y);
                geoBone.setRotationZ(this.E.z);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
        try {
            if ("boobsSlime".equals(string)) {
                geoBone.setRotationX(this.H.x);
                geoBone.setRotationY(this.H.y);
                geoBone.setRotationZ(this.H.z);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bx_0.a(runtimeException);
        }
    }

    @Override
    protected void a(boolean bl2) {
        block3: {
            block2: {
                try {
                    super.a(bl2);
                    if (!bl2) break block2;
                    GlStateManager.func_179109_b((float)0.15f, (float)0.0f, (float)0.0f);
                    break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw bx_0.a(runtimeException);
                }
            }
            GlStateManager.func_179137_b((double)-0.02, (double)0.0, (double)0.0);
            GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    @Override
    protected HashSet<String> b() {
        HashSet<String> hashSet = super.b();
        hashSet.add("figure");
        return hashSet;
    }

    @Override
    protected void a(boolean bl2, boolean bl3) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            super.a(bl2, bl3);
                            if (!bl2 || bl3) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bx_0.a(runtimeException);
                        }
                        GlStateManager.func_179137_b((double)-0.025, (double)-0.025, (double)0.0);
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bx_0.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (bl2 || !bl3) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bx_0.a(runtimeException);
                    }
                    GlStateManager.func_179114_b((float)120.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw bx_0.a(runtimeException);
                }
            }
            try {
                try {
                    if (bl2 || bl3) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw bx_0.a(runtimeException);
                }
                GlStateManager.func_179137_b((double)0.0, (double)0.4, (double)-0.1);
                GlStateManager.func_179114_b((float)-30.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            }
            catch (RuntimeException runtimeException) {
                throw bx_0.a(runtimeException);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void a(boolean var1_1, ItemStack var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

