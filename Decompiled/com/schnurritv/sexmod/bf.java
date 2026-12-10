/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  javax.vecmath.Vector3f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.bP;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.cn;
import java.util.Arrays;
import java.util.HashSet;
import javax.annotation.Nullable;
import javax.vecmath.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class bf
extends bP<ca_0> {
    static final HashSet<String> A = new HashSet<String>(Arrays.asList("colorSpots", "neck", "head", "snout", "midSectionR", "midSectionL", "innerCheekLR", "innerCheekRR", "gayL", "gayR", "legR", "legL", "shinL", "toesL", "kneeL", "curvesL", "shinR", "toesR", "kneeR", "curvesR", "sideL", "sideR", "hip", "torsoL", "torsoR", "armR", "lowerArmR", "ellbowR", "armL", "lowerArmL", "ellbowL", "hornUL", "hornUR", "tail", "tail2", "tail3", "tail4", "tail5", "hornDL2", "hornDR2", "hornDR3M", "hornDL3M", "frecklesAL1", "frecklesAL2", "frecklesAR1", "frecklesAR2", "frecklesHL1", "frecklesHL2", "frecklesHR1", "frecklesHR2"));
    static final HashSet<String> z = new HashSet<String>(Arrays.asList("boobR", "boobL", "frontNeck", "Rside", "Lside", "frontAndInside", "innerCheekLL", "innerCheekRL", "layer", "layer2", "down", "down2", "down3", "down4", "down5", "fuckhole", "hornDR3S", "hornDL3S", "assholeCoverUp", "assholeCoverUp2"));
    Minecraft y = Minecraft.func_71410_x();
    Vector3f B;

    public bf(RenderManager renderManager, AnimatedGeoModel animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel, d2);
    }

    @Override
    protected Vec3i a(String string) {
        block10: {
            EntityDataManager entityDataManager = ((ca_0)this.g).func_184212_Q();
            EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ca_0.G));
            BlockPos blockPos = (BlockPos)entityDataManager.func_187225_a(ca_0.H);
            try {
                if (A.contains(string)) {
                    return eyeAndKoboldColor.getMainColor();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bf.b(runtimeException);
            }
            try {
                if (z.contains(string)) {
                    return eyeAndKoboldColor.getSecondaryColor();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bf.b(runtimeException);
            }
            try {
                try {
                    if (!"irisR".equals(string) && !"irisL".equals(string)) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw bf.b(runtimeException);
                }
                return blockPos;
            }
            catch (RuntimeException runtimeException) {
                throw bf.b(runtimeException);
            }
        }
        return w;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected ItemStack a(@Nullable ItemStack var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 3[SWITCH]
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
    public void a(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        String[] stringArray;
        int n;
        try {
            if (((ca_0)this.g).field_70170_p instanceof b) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        String string = geoBone.getName();
        if ("blowOpening".equals(string)) {
            d2 = 0.0;
        }
        if ("mouth".equals(string) && (n = Integer.parseInt((stringArray = cC.a(this.g))[7])) == 1) {
            d2 = -0.078125;
        }
        super.a(bufferBuilder, geoBone, f2, f3, f4, f5, d2);
    }

    @Override
    protected void d() {
        float f2 = 0.25f - ((Float)((ca_0)this.g).func_184212_Q().func_187225_a(cn.ax)).floatValue();
        GlStateManager.func_179152_a((float)(1.0f - f2), (float)(1.0f - f2), (float)(1.0f - f2));
    }

    @Override
    protected void f() {
        float f2 = 0.25f - ((Float)((ca_0)this.g).func_184212_Q().func_187225_a(cn.ax)).floatValue();
        double d2 = 1.0 / (1.0 - (double)f2);
        GlStateManager.func_179139_a((double)d2, (double)d2, (double)d2);
    }

    @Override
    protected ItemStack a() {
        String string = (String)((ca_0)this.g).func_184212_Q().func_187225_a(bi.n);
        try {
            if ("STARTBLOWJOB".equals(string)) {
                return new ItemStack(Items.field_151035_b);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        try {
            if ("ANAL_START".equals(string)) {
                return new ItemStack(Items.field_151043_k, 3);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        return null;
    }

    @Override
    public void a(ca_0 ca_02, double d2, double d3, double d4, float f2, float f3) {
        String string = (String)ca_02.func_184212_Q().func_187225_a(cC.G);
        try {
            if (ca_02.U == null) {
                ca_02.U = string;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        try {
            if (!ca_02.U.equals(string)) {
                bf.a();
                ca_02.U = string;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        this.B = new Vector3f((float)d2, (float)d3, (float)d4);
        super.a(ca_02, d2, d3, d4, f2, f3);
    }

    @Override
    protected void a(double d2, double d3, double d4) {
        EntityDataManager entityDataManager = ((ca_0)this.g).func_184212_Q();
        String string = (String)entityDataManager.func_187225_a(ca_0.a1);
        try {
            if ("null".equals(string)) {
                super.a(d2, d3, d4);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bf.b(runtimeException);
        }
        EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ca_0.G));
        string = eyeAndKoboldColor.getTextColor() + " -" + string + "-";
        this.func_147906_a((Entity)this.g, ((ca_0)this.g).P() + string, d2, d3 + (double)((ca_0)this.g).s(), d4, 300);
    }

    private static RuntimeException b(RuntimeException runtimeException) {
        return runtimeException;
    }
}

