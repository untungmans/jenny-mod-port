/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.ct;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Renamed from com.schnurritv.sexmod.F
 */
public class f_0
extends A {
    final float c = 60.0f;
    Minecraft d = Minecraft.func_71410_x();

    @Override
    protected ResourceLocation[] c() {
        return new ResourceLocation[]{new ResourceLocation("sexmod", "geo/goblin/goblin.geo.json"), new ResourceLocation("sexmod", "geo/goblin/armored.geo.json")};
    }

    @Override
    public ResourceLocation a() {
        return new ResourceLocation("sexmod", "textures/entity/goblin/goblin.png");
    }

    @Override
    public ResourceLocation b() {
        return new ResourceLocation("sexmod", "animations/goblin/goblin.animation.json");
    }

    protected boolean d(bi bi2) {
        try {
            if (!(bi2 instanceof ct)) {
                return super.d(bi2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        ct ct2 = (ct)bi2;
        UUID uUID = ct2.r();
        if (uUID == null) {
            uUID = ct2.a();
        }
        try {
            if (uUID == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        World world = ct2.field_70170_p;
        AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)world.func_152378_a(uUID);
        try {
            if (abstractClientPlayer == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        return "default".equals(abstractClientPlayer.func_175154_l());
    }

    public void a(bi bi2, Integer n, AnimationEvent animationEvent) {
        block50: {
            ct ct2;
            bj_0 bj_02;
            AnimationProcessor animationProcessor;
            block49: {
                float f2;
                float f3;
                int n2;
                Vec3d vec3d;
                Vec3d vec3d2;
                IBone iBone;
                block48: {
                    block47: {
                        block45: {
                            block46: {
                                IBone iBone2;
                                block44: {
                                    boolean bl2;
                                    block43: {
                                        boolean bl3;
                                        IBone iBone3;
                                        try {
                                            super.a(bi2, n, animationEvent);
                                            if (bi2.field_70170_p instanceof b) {
                                                return;
                                            }
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw f_0.a(runtimeException);
                                        }
                                        animationProcessor = this.getAnimationProcessor();
                                        bl2 = bi2 instanceof ct;
                                        IBone iBone4 = animationProcessor.getBone("preggy");
                                        try {
                                            iBone3 = iBone4;
                                            bl3 = (Boolean)bi2.func_184212_Q().func_187225_a(ct.aH) == false;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw f_0.a(runtimeException);
                                        }
                                        iBone3.setHidden(bl3);
                                        iBone = animationProcessor.getBone("body");
                                        iBone2 = animationProcessor.getBone("head");
                                        bj_02 = bi2.D();
                                        try {
                                            try {
                                                block42: {
                                                    try {
                                                        try {
                                                            if (bj_02 == bj_0.BREEDING_SLOW_2 || bj_02 == bj_0.BREEDING_FAST_2) break block42;
                                                        }
                                                        catch (RuntimeException runtimeException) {
                                                            throw f_0.a(runtimeException);
                                                        }
                                                        if (bj_02 != bj_0.BREEDING_CUM_2) break block43;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw f_0.a(runtimeException);
                                                    }
                                                }
                                                if (this.d.field_71474_y.field_74320_O != 0) break block43;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw f_0.a(runtimeException);
                                            }
                                            iBone.setPositionY(iBone.getPositionY() + 1.5f);
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw f_0.a(runtimeException);
                                        }
                                    }
                                    try {
                                        if (!bl2) {
                                            return;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw f_0.a(runtimeException);
                                    }
                                    ct2 = (ct)bi2;
                                    try {
                                        try {
                                            if (bj_02 != bj_0.AWAIT_PICK_UP && bj_02 != bj_0.VANISH) break block44;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw f_0.a(runtimeException);
                                        }
                                        this.a(ct2, iBone, iBone2);
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw f_0.a(runtimeException);
                                    }
                                }
                                try {
                                    if (bj_02 == bj_0.SIT) {
                                        this.a(ct2, iBone2);
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw f_0.a(runtimeException);
                                }
                                try {
                                    try {
                                        if (bj_02 != bj_0.START_THROWING) break block45;
                                        if (!this.d.field_71439_g.getPersistentID().equals(ct2.a())) break block46;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw f_0.a(runtimeException);
                                    }
                                    this.a(iBone, animationProcessor, ct2);
                                    break block47;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw f_0.a(runtimeException);
                                }
                            }
                            this.b(iBone, animationProcessor, ct2);
                            break block47;
                        }
                        iBone.setHidden(false);
                    }
                    try {
                        try {
                            if (!iBone.isHidden() && bj_02 == bj_0.START_THROWING) break block48;
                        }
                        catch (RuntimeException runtimeException) {
                            throw f_0.a(runtimeException);
                        }
                        if (bj_02 != bj_0.THROWN) break block49;
                    }
                    catch (RuntimeException runtimeException) {
                        throw f_0.a(runtimeException);
                    }
                }
                Vec3d vec3d3 = bi2.func_174791_d().func_178786_a(bi2.field_70142_S, bi2.field_70137_T, bi2.field_70136_U);
                Vec3d vec3d4 = new Vec3d(Math.abs(vec3d3.field_72450_a), Math.abs(vec3d3.field_72448_b), Math.abs(vec3d3.field_72449_c));
                double d2 = vec3d4.field_72450_a / (vec3d4.field_72450_a + vec3d4.field_72448_b + vec3d4.field_72449_c);
                double d3 = vec3d4.field_72448_b / (vec3d4.field_72450_a + vec3d4.field_72448_b + vec3d4.field_72449_c);
                double d4 = vec3d4.field_72449_c / (vec3d4.field_72450_a + vec3d4.field_72448_b + vec3d4.field_72449_c);
                try {
                    Vec3d vec3d5;
                    vec3d2 = vec3d5;
                    vec3d = vec3d5;
                    n2 = vec3d3.field_72450_a > 0.0 ? 1 : -1;
                }
                catch (RuntimeException runtimeException) {
                    throw f_0.a(runtimeException);
                }
                vec3d2((double)n2 * d2, (double)(vec3d3.field_72448_b > 0.0 ? 1 : -1) * d3, (double)(vec3d3.field_72449_c > 0.0 ? 1 : -1) * d4);
                Vec3d vec3d6 = vec3d;
                double d5 = vec3d6.field_72448_b / 2.0 + 0.5;
                float f4 = (float)b1.a(-180.0, 0.0, d5);
                if (Float.isNaN(f4)) {
                    f4 = -90.0f;
                }
                try {
                    float f5 = f3 = d5 < 0.5 ? 0.0f : (float)b1.a(0.0, 16.0, -d5);
                }
                catch (RuntimeException runtimeException) {
                    throw f_0.a(runtimeException);
                }
                if (Float.isNaN(f3)) {
                    f3 = 0.0f;
                }
                if (Float.isNaN(f2 = (float)(4.0 - Math.sin(1.5707963267948966 + d5 * 2.0 * Math.PI) * 4.0))) {
                    f2 = 8.0f;
                }
                iBone.setRotationX(b1.b(f4));
                iBone.setPositionY(f3);
                iBone.setPositionZ(f2);
            }
            try {
                try {
                    if (bj_02 != bj_0.START_THROWING && bj_02 != bj_0.PICK_UP) break block50;
                }
                catch (RuntimeException runtimeException) {
                    throw f_0.a(runtimeException);
                }
                this.a(animationProcessor, ct2);
            }
            catch (RuntimeException runtimeException) {
                throw f_0.a(runtimeException);
            }
        }
    }

    void a(AnimationProcessor animationProcessor, ct ct2) {
        UUID uUID = ct2.a();
        try {
            if (uUID == null) {
                ct2.r();
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = ct2.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        float f2 = b1.a(entityPlayer.field_184618_aE, entityPlayer.field_70721_aZ, this.d.func_184121_ak());
        float f3 = entityPlayer.field_184619_aG;
        float f4 = (float)Math.sin(f3);
        IBone iBone = animationProcessor.getBone("LeftLeg");
        IBone iBone2 = animationProcessor.getBone("RightLeg");
        float f5 = b1.b(60.0f * f4 * f2);
        iBone.setRotationX(f5);
        iBone2.setRotationX(-f5);
    }

    /*
     * Exception decompiling
     */
    void a(ct var1_1, IBone var2_2) {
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

    void a(ct ct2, IBone iBone, IBone iBone2) {
        EntityPlayer entityPlayer = ct2.field_70170_p.func_72890_a((Entity)ct2, 15.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
        Vec3d vec3d = entityPlayer.func_174791_d();
        Vec3d vec3d2 = ct2.func_174791_d();
        Vec3d vec3d3 = vec3d.func_178788_d(vec3d2);
        float f2 = (float)(-(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a) * 57.29577951308232)) + 90.0f;
        float f3 = b1.b((float)((double)entityPlayer.func_70047_e() + vec3d.field_72448_b - ((double)ct2.func_70047_e() + vec3d2.field_72448_b)), -0.75f, 0.75f);
        iBone.setRotationY(b1.b(f2));
        iBone2.setRotationX(f3);
    }

    void b(IBone iBone, AnimationProcessor animationProcessor, ct ct2) {
        block3: {
            block2: {
                try {
                    if (!ct2.aB) break block2;
                    iBone.setHidden(true);
                    break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw f_0.a(runtimeException);
                }
            }
            iBone.setHidden(false);
            animationProcessor.getBone("steve").setHidden(true);
        }
    }

    void a(IBone iBone, AnimationProcessor animationProcessor, ct ct2) {
        block8: {
            boolean bl2;
            IBone iBone2;
            block7: {
                try {
                    if (!ct2.aB) break block7;
                    iBone.setHidden(true);
                    break block8;
                }
                catch (RuntimeException runtimeException) {
                    throw f_0.a(runtimeException);
                }
            }
            try {
                iBone2 = iBone;
                bl2 = ct2.aQ < 15;
            }
            catch (RuntimeException runtimeException) {
                throw f_0.a(runtimeException);
            }
            iBone2.setHidden(bl2);
        }
        try {
            if (!ct2.aB) {
                animationProcessor.getBone("steve").setHidden(true);
            }
        }
        catch (RuntimeException runtimeException) {
            throw f_0.a(runtimeException);
        }
    }

    @Override
    public String[] d() {
        return new String[]{"armorHelmet"};
    }

    @Override
    public String[] a() {
        return new String[]{"armorBoobL", "armorBoobR"};
    }

    @Override
    public String[] c() {
        return new String[]{"nippleL", "nippleR"};
    }

    @Override
    public String[] e() {
        return new String[]{"armorCheekR", "armorCheekL", "armorLegL", "armorLegR", "armorShinL", "armorShinR", "armorTorso"};
    }

    @Override
    public String[] f() {
        return new String[]{"fuckhole", "vagina", "meatCheekR", "meatCheekL", "meatLegL", "meatLegR", "meatShinL", "meatShinR"};
    }

    @Override
    public String[] h() {
        return new String[]{"armorFootL", "armorFootR"};
    }

    @Override
    public String[] b() {
        return new String[]{"meatFootL", "meatFootR"};
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

