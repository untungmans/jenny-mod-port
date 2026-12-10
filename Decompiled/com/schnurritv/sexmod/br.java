/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aq;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class br
extends bg {
    static final double am = 4.0;
    static final double ap = 4.0;
    public float ao = 0.0f;
    EntityPlayer aq = null;
    boolean an = false;
    int ar = 1;
    int al = 1;

    protected br(World world) {
        super(world);
    }

    public br(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 1.9f + this.ao;
    }

    public float func_70047_e() {
        return 1.63f;
    }

    @Override
    public boolean i() {
        return false;
    }

    @Override
    public p b(int n) {
        return new aq();
    }

    @Override
    public String c(int n) {
        return "textures/entity/allie/hand.png";
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("action.names.deepthroat".equals(string)) {
                this.b(bj_0.DEEPTHROAT_START);
                this.a(this.L(), bj_0.DEEPTHROAT_START);
                this.a(uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
        try {
            if ("Reverse cowgirl".equals(string)) {
                this.b(bj_0.REVERSE_COWGIRL_START);
                this.a(0, bj_0.REVERSE_COWGIRL_START);
                this.a(uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        br.a(entityPlayer, this, new String[]{"action.names.deepthroat", "Reverse cowgirl"}, false);
        return true;
    }

    @Override
    public void b(bj_0 bj_02) {
        block16: {
            block14: {
                try {
                    block15: {
                        try {
                            try {
                                if (this.D() != bj_0.DEEPTHROAT_CUM) break block14;
                                if (bj_02 == bj_0.DEEPTHROAT_FAST) break block15;
                            }
                            catch (RuntimeException runtimeException) {
                                throw br.a(runtimeException);
                            }
                            if (bj_02 != bj_0.DEEPTHROAT_SLOW) break block14;
                        }
                        catch (RuntimeException runtimeException) {
                            throw br.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw br.a(runtimeException);
                }
            }
            try {
                block17: {
                    try {
                        try {
                            try {
                                if (this.D() != bj_0.REVERSE_COWGIRL_CUM) break block16;
                                if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW) break block17;
                            }
                            catch (RuntimeException runtimeException) {
                                throw br.a(runtimeException);
                            }
                            if (bj_02 == bj_0.REVERSE_COWGIRL_FAST_START) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw br.a(runtimeException);
                        }
                        if (bj_02 != bj_0.REVERSE_COWGIRL_FAST_CONTINUES) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        throw br.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw br.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    public boolean n() {
        try {
            switch (this.D()) {
                case ALLIE_PREPARE_NORMAL: 
                case DEEPTHROAT_START: 
                case DEEPTHROAT_CUM: 
                case DEEPTHROAT_FAST: 
                case ALLIE_PREPARE_FIRST_TIME: 
                case DEEPTHROAT_SLOW: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
    }

    @Override
    public void func_70619_bc() {
        EntityPlayer entityPlayer;
        block7: {
            try {
                super.func_70619_bc();
                if (this.q() == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw br.a(runtimeException);
            }
            entityPlayer = this.field_70170_p.func_152378_a(this.q());
            try {
                try {
                    if (entityPlayer == null || this.aq != null) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw br.a(runtimeException);
                }
                this.b(true);
            }
            catch (RuntimeException runtimeException) {
                throw br.a(runtimeException);
            }
        }
        this.aq = entityPlayer;
    }

    @Override
    public void func_70071_h_() {
        try {
            super.func_70071_h_();
            if (this.field_70170_p.field_72995_K) {
                this.a();
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    void a() {
        try {
            if (this.field_70173_aa % 10 != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
        int n = this.func_70681_au().nextInt(8);
        Vec3d vec3d = this.b("tail" + n, true, this.field_70177_z).func_178787_e(this.func_174791_d());
        this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, this.func_70681_au().nextGaussian() * (double)0.01f, this.func_70681_au().nextGaussian() * (double)0.01f, this.func_70681_au().nextGaussian() * (double)0.01f, new int[0]);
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
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.DEEPTHROAT_SLOW) {
                return bj_0.DEEPTHROAT_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW) {
                return bj_0.REVERSE_COWGIRL_FAST_START;
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block12: {
            block10: {
                try {
                    try {
                        if (bj_02 != bj_0.DEEPTHROAT_FAST && bj_02 != bj_0.DEEPTHROAT_SLOW) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw br.a(runtimeException);
                    }
                    return bj_0.DEEPTHROAT_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw br.a(runtimeException);
                }
            }
            try {
                block11: {
                    try {
                        try {
                            if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW || bj_02 == bj_0.REVERSE_COWGIRL_FAST_START) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw br.a(runtimeException);
                        }
                        if (bj_02 != bj_0.REVERSE_COWGIRL_FAST_CONTINUES) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw br.a(runtimeException);
                    }
                }
                return bj_0.REVERSE_COWGIRL_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw br.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void registerControllers(AnimationData animationData) {
        try {
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw br.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 20[SWITCH]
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

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 6[SWITCH]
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

