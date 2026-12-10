/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.ae_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.ba_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class cR
extends bg {
    int al = -1;
    boolean an = false;
    int am = 1;

    public cR(World world) {
        super(world);
    }

    public cR(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 1.5f;
    }

    public float func_70047_e() {
        return 1.5f;
    }

    @Override
    public void r() {
    }

    @Override
    public boolean a(String string) {
        try {
            if ("anal".equals(string)) {
                this.b(bj_0.ANAL_PREPARE);
                this.d(0);
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        try {
            if ("doggy".equals(string)) {
                this.b(bj_0.SITDOWN);
                this.d(0);
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        return false;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void o() {
        cR.a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this, new String[]{"anal", "doggy"}, false);
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("action.names.headpat".equals(string)) {
                this.a(uUID);
                this.b(bj_0.HEAD_PAT);
                this.a(this.L(), bj_0.HEAD_PAT);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
    }

    @Override
    public p b(int n) {
        return new ae_0();
    }

    @Override
    public String c(int n) {
        return "textures/entity/bia/hand.png";
    }

    @Override
    public float F() {
        return 35.0f;
    }

    @Override
    public float i() {
        return 140.0f;
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        cR.a(entityPlayer, this, new String[]{"action.names.headpat"}, false);
        return true;
    }

    @Override
    public void b(bj_0 bj_02) {
        block14: {
            block12: {
                try {
                    block13: {
                        try {
                            try {
                                if (this.D() != bj_0.ANAL_CUM) break block12;
                                if (bj_02 == bj_0.ANAL_FAST) break block13;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cR.a(runtimeException);
                            }
                            if (bj_02 != bj_0.ANAL_SLOW) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cR.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cR.a(runtimeException);
                }
            }
            try {
                block15: {
                    try {
                        try {
                            if (this.D() != bj_0.PRONE_DOGGY_CUM) break block14;
                            if (bj_02 == bj_0.PRONE_DOGGY_HARD) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cR.a(runtimeException);
                        }
                        if (bj_02 != bj_0.PRONE_DOGGY_SOFT) break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cR.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cR.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.ANAL_SLOW) {
                return bj_0.ANAL_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.PRONE_DOGGY_INTRO) {
                return bj_0.PRONE_DOGGY_INSERT;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block9: {
            block8: {
                try {
                    try {
                        if (bj_02 != bj_0.ANAL_SLOW && bj_02 != bj_0.ANAL_FAST) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cR.a(runtimeException);
                    }
                    return bj_0.ANAL_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw cR.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.PRONE_DOGGY_SOFT && bj_02 != bj_0.PRONE_DOGGY_HARD) break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw cR.a(runtimeException);
                }
                return bj_0.PRONE_DOGGY_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw cR.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        this.a();
    }

    @Override
    protected void g() {
        super.g();
        this.al = -1;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean a(EntityPlayer entityPlayer) {
        return Minecraft.func_71410_x().field_71439_g.getPersistentID().equals(entityPlayer.getPersistentID());
    }

    void a() {
        float f2;
        EntityPlayer entityPlayer;
        block35: {
            block37: {
                block36: {
                    bj_0 bj_02;
                    block32: {
                        block34: {
                            block33: {
                                block31: {
                                    block30: {
                                        bj_02 = this.D();
                                        try {
                                            try {
                                                if (bj_02 == bj_0.ANAL_WAIT || bj_02 == bj_0.SITDOWNIDLE) break block30;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw cR.a(runtimeException);
                                            }
                                            return;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw cR.a(runtimeException);
                                        }
                                    }
                                    entityPlayer = this.l();
                                    try {
                                        if (entityPlayer == null) {
                                            return;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cR.a(runtimeException);
                                    }
                                    try {
                                        if (entityPlayer.func_70032_d((Entity)this) > 1.0f) {
                                            return;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cR.a(runtimeException);
                                    }
                                    try {
                                        try {
                                            if (!this.field_70170_p.field_72995_K || this.a(entityPlayer)) break block31;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw cR.a(runtimeException);
                                        }
                                        return;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cR.a(runtimeException);
                                    }
                                }
                                try {
                                    try {
                                        if (this.al != -1) break block32;
                                        if (!this.field_70170_p.field_72995_K) break block33;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cR.a(runtimeException);
                                    }
                                    ba_0.b();
                                    bE.a(false);
                                    break block34;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cR.a(runtimeException);
                                }
                            }
                            this.g(entityPlayer.getPersistentID());
                        }
                        this.al = x;
                        return;
                    }
                    try {
                        if (--this.al > 0) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw cR.a(runtimeException);
                    }
                    try {
                        this.al = -1;
                        entityPlayer.field_70145_X = true;
                        entityPlayer.func_189654_d(true);
                        if (bj_02 != bj_0.ANAL_WAIT) break block35;
                        if (this.field_70170_p.field_72995_K) break block36;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cR.a(runtimeException);
                    }
                    this.b(bj_0.ANAL_START);
                    Vec3d vec3d = this.o().func_178787_e(b1.a(-0.3, -1.0, -0.5, this.d().floatValue()));
                    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
                    break block37;
                }
                try {
                    if (this.f()) {
                        aT.c();
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw cR.a(runtimeException);
                }
            }
            return;
        }
        entityPlayer.field_70177_z = f2 = this.d().floatValue();
        entityPlayer.field_70125_A = 60.0f;
        if (!this.field_70170_p.field_72995_K) {
            this.d(0);
            this.b(bj_0.PRONE_DOGGY_INTRO);
            Vec3d vec3d = this.o();
            Vec3d vec3d2 = vec3d.func_178787_e(b1.a(0.0, 0.0, 1.0, f2));
            this.a(vec3d2);
            EntityPlayer entityPlayer2 = this.w();
            try {
                if (entityPlayer2 != null) {
                    entityPlayer2.func_70634_a(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
                }
            }
            catch (RuntimeException runtimeException) {
                throw cR.a(runtimeException);
            }
            Vec3d vec3d3 = vec3d.func_178787_e(b1.a(0.0, 1.1875 - (double)entityPlayer.func_70047_e(), 0.5, f2));
            entityPlayer.func_70634_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
            this.a(true);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void I() {
        try {
            super.I();
            if (this.D() != bj_0.PRONE_DOGGY_HARD) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        int n = this.am;
        try {
            do {
                this.am = this.func_70681_au().nextInt(3) + 1;
            } while (n == this.am);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 16[SWITCH]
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
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
        try {
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cR.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 23[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        };
        this.g.registerSoundListener(iSoundListener);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
        animationData.addAnimationController(this.g);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

