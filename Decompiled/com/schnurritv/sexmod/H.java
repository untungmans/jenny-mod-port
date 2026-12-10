/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.ca_0;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.AnimationState;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class H
extends A {
    static final float d = 1.2f;
    static final float c = 1.0f;

    @Override
    protected ResourceLocation[] c() {
        return new ResourceLocation[]{new ResourceLocation("sexmod", "geo/kobold/kobold.geo.json"), new ResourceLocation("sexmod", "geo/kobold/armored.geo.json")};
    }

    @Override
    public ResourceLocation a() {
        return new ResourceLocation("sexmod", "textures/entity/kobold/kobold.png");
    }

    @Override
    public ResourceLocation b() {
        return new ResourceLocation("sexmod", "animations/kobold/kobold.animation.json");
    }

    /*
     * Exception decompiling
     */
    public void a(bi var1_1, Integer var2_2, AnimationEvent var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 6[SWITCH]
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

    void b(bi bi2, AnimationProcessor animationProcessor) {
        try {
            if (bi2.g.getAnimationState() != AnimationState.Transitioning) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        float f2 = ((Float)bi2.func_184212_Q().func_187225_a(ca_0.ar)).floatValue();
        f2 = 0.25f - f2;
        switch (bi2.D()) {
            case SUCKBLOWJOB_BLINK: 
            case THRUSTBLOWJOB: 
            case CUMBLOWJOB: {
                IBone iBone = animationProcessor.getBone("body");
                iBone.setPositionZ(11.43f + f2 * -7.0f);
                return;
            }
            case KOBOLD_ANAL_SLOW: 
            case ANAL_FAST: 
            case ANAL_CUM: 
            case ANAL_START: {
                IBone iBone = animationProcessor.getBone("body");
                iBone.setPositionX(1.78f + f2 * -1.5f);
                iBone.setPositionY(13.07f + f2 * -11.0f);
                iBone.setPositionZ(2.05f + f2 * -8.0f);
                return;
            }
            case MATING_PRESS_CUM: 
            case MATING_PRESS_HARD: 
            case MATING_PRESS_SOFT: 
            case MATING_PRESS_START: {
                IBone iBone = animationProcessor.getBone("body");
                iBone.setPositionX(0.0f);
                iBone.setPositionY(2.85f);
                iBone.setPositionZ(-7.0f + f2 * 4.7f);
                return;
            }
        }
    }

    /*
     * Exception decompiling
     */
    void a(bi var1_1, AnimationProcessor var2_2, String var3_3) {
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

    void b(AnimationProcessor animationProcessor, String string) {
        boolean bl2;
        IBone iBone;
        boolean bl3;
        IBone iBone2;
        boolean bl4;
        IBone iBone3;
        boolean bl5;
        IBone iBone4;
        int n = Integer.parseInt(string);
        IBone iBone5 = animationProcessor.getBone("frecklesHR1");
        IBone iBone6 = animationProcessor.getBone("frecklesHR2");
        IBone iBone7 = animationProcessor.getBone("frecklesHL1");
        IBone iBone8 = animationProcessor.getBone("frecklesHL2");
        try {
            iBone4 = iBone7;
            bl5 = n != 1;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone4.setHidden(bl5);
            iBone3 = iBone5;
            bl4 = n != 1;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone3.setHidden(bl4);
            iBone2 = iBone8;
            bl3 = n != 2;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone2.setHidden(bl3);
            iBone = iBone6;
            bl2 = n != 2;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        iBone.setHidden(bl2);
    }

    void c(AnimationProcessor animationProcessor, String string) {
        boolean bl2;
        IBone iBone;
        boolean bl3;
        IBone iBone2;
        boolean bl4;
        IBone iBone3;
        boolean bl5;
        IBone iBone4;
        int n = Integer.parseInt(string);
        IBone iBone5 = animationProcessor.getBone("frecklesAR1");
        IBone iBone6 = animationProcessor.getBone("frecklesAR2");
        IBone iBone7 = animationProcessor.getBone("frecklesAL1");
        IBone iBone8 = animationProcessor.getBone("frecklesAL2");
        try {
            iBone4 = iBone7;
            bl5 = n != 1;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone4.setHidden(bl5);
            iBone3 = iBone5;
            bl4 = n != 1;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone3.setHidden(bl4);
            iBone2 = iBone8;
            bl3 = n != 2;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        try {
            iBone2.setHidden(bl3);
            iBone = iBone6;
            bl2 = n != 2;
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        iBone.setHidden(bl2);
    }

    void a(AnimationProcessor animationProcessor, String string, float f2, float f3) {
        try {
            if (Minecraft.func_71410_x().func_147113_T()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw H.a(runtimeException);
        }
        float f4 = Float.parseFloat(string);
        f4 /= 100.0f;
        f4 = f2 + (f3 - f2) * f4 - 1.0f;
        IBone iBone = animationProcessor.getBone("eyeL");
        iBone.setPositionX(iBone.getPositionX() + f4);
        IBone iBone2 = animationProcessor.getBone("eyeR");
        iBone2.setPositionX(iBone2.getPositionX() - f4);
    }

    void a(AnimationProcessor animationProcessor, String string, float f2, float f3, String ... stringArray) {
        float f4 = Float.parseFloat(string);
        f4 /= 100.0f;
        f4 = f2 + (f3 - f2) * f4;
        for (String string2 : stringArray) {
            IBone iBone = animationProcessor.getBone(string2);
            try {
                if (iBone == null) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw H.a(runtimeException);
            }
            iBone.setScaleX(f4);
            iBone.setScaleY(f4);
            iBone.setScaleZ(f4);
        }
    }

    void d(AnimationProcessor animationProcessor, String string) {
        List<IBone> list = this.a(animationProcessor, "hornDL");
        List<IBone> list2 = this.a(animationProcessor, "hornDR");
        this.a(list);
        this.a(list2);
        int n = new Integer(string);
        animationProcessor.getBone("hornDL" + n).setHidden(false);
        animationProcessor.getBone("hornDR" + n).setHidden(false);
    }

    void e(AnimationProcessor animationProcessor, String string) {
        List<IBone> list = this.a(animationProcessor, "hornUL");
        List<IBone> list2 = this.a(animationProcessor, "hornUR");
        this.a(list);
        this.a(list2);
        int n = new Integer(string);
        animationProcessor.getBone("hornUL" + n).setHidden(false);
        animationProcessor.getBone("hornUR" + n).setHidden(false);
    }

    List<IBone> a(AnimationProcessor animationProcessor, String string) {
        ArrayList<IBone> arrayList = new ArrayList<IBone>();
        int n = 0;
        while (true) {
            IBone iBone = animationProcessor.getBone(string + n);
            try {
                if (iBone == null) {
                    break;
                }
            }
            catch (RuntimeException runtimeException) {
                throw H.a(runtimeException);
            }
            arrayList.add(iBone);
            ++n;
        }
        return arrayList;
    }

    void a(List<IBone> list) {
        for (IBone iBone : list) {
            iBone.setHidden(true);
        }
    }

    /*
     * Exception decompiling
     */
    protected void a(bi var1_1, AnimationProcessor var2_2, AnimationEvent var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 7[SWITCH]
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
    public String[] d() {
        return new String[]{"armorHelmet"};
    }

    @Override
    public String[] a() {
        return new String[]{"armorShoulderR", "armorShoulderL", "armorChest", "armorBoobs"};
    }

    @Override
    public String[] c() {
        return new String[]{"boobsFlesh", "upperBodyL", "upperBodyR"};
    }

    @Override
    public String[] e() {
        return new String[]{"armorBootyR", "armorBootyL", "armorPantsLowL", "armorPantsLowR", "armorPantsLowR", "armorPantsUpR", "armorPantsUpL", "armorHip", "armorKneeR", "armorKneeL"};
    }

    @Override
    public String[] f() {
        return new String[]{"fleshL", "fleshR", "vagina", "fuckhole", "curvesL", "curvesR", "kneeL", "kneeR"};
    }

    @Override
    public String[] h() {
        return new String[]{"armorShoesL", "armorShoesR"};
    }

    @Override
    public String[] b() {
        return new String[]{"toesR", "toesL"};
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

