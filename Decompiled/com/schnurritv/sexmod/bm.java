/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a9;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class bm
extends bg {
    protected bm(World world) {
        super(world);
    }

    public bm(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public void A() {
        this.b(true);
    }

    @Override
    public void u() {
        this.b(false);
    }

    @Override
    public float s() {
        return 1.4f;
    }

    public float func_70047_e() {
        return 1.3f;
    }

    @Override
    public p b(int n) {
        return new a9();
    }

    @Override
    public String c(int n) {
        return "textures/entity/bee/hand.png";
    }

    @Override
    public void b(String string, UUID uUID) {
        this.a(0, bj_0.CITIZEN_START);
        this.d(0);
        this.b(bj_0.CITIZEN_START);
        this.a(uUID);
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bm.a(runtimeException);
        }
        Vec3d vec3d = this.a(-0.2);
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        bm.a(entityPlayer, this, new String[]{"action.names.sex"}, false);
        return true;
    }

    @Override
    public void b(bj_0 bj_02) {
        block6: {
            try {
                block7: {
                    try {
                        try {
                            if (this.D() != bj_0.CITIZEN_CUM) break block6;
                            if (bj_02 == bj_0.CITIZEN_FAST) break block7;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bm.a(runtimeException);
                        }
                        if (bj_02 != bj_0.COWGIRLSLOW) break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bm.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bm.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
    }

    @Override
    public boolean i() {
        return false;
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.CITIZEN_SLOW) {
                return bj_0.CITIZEN_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bm.a(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block4: {
            try {
                try {
                    if (bj_02 != bj_0.CITIZEN_FAST && bj_02 != bj_0.CITIZEN_SLOW) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw bm.a(runtimeException);
                }
                return bj_0.CITIZEN_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw bm.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void w() {
        super.w();
        this.d(1);
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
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
    public void registerControllers(AnimationData animationData) {
        try {
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bm.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 15[SWITCH]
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
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

