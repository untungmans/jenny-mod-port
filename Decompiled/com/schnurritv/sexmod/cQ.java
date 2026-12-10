/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bt;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class cQ
extends bg {
    boolean am = false;
    int an = 0;
    boolean al = false;

    protected cQ(World world) {
        super(world);
    }

    public cQ(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 1.75f;
    }

    @Override
    public float F() {
        return 35.0f;
    }

    @Override
    public float i() {
        return 140.0f;
    }

    public float func_70047_e() {
        return 1.64f;
    }

    @Override
    public void r() {
        this.b(bj_0.STARTDOGGY);
        this.D.func_187227_b(t, (Object)0);
        this.y = ((Float)this.D.func_187225_a(l)).floatValue();
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public p b(int n) {
        return new bt();
    }

    @Override
    public String c(int n) {
        try {
            if (n == 0) {
                return "textures/entity/jenny/hand_nude.png";
            }
        }
        catch (RuntimeException runtimeException) {
            throw cQ.a(runtimeException);
        }
        return "textures/entity/jenny/hand.png";
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("action.names.boobjob".equals(string)) {
                this.D.func_187227_b(t, (Object)0);
                this.b(bj_0.PAIZURI_START);
                this.a(0, bj_0.PAIZURI_START);
                this.a(uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cQ.a(runtimeException);
        }
        try {
            if ("action.names.blowjob".equals(string)) {
                this.b(bj_0.STARTBLOWJOB);
                this.a(this.L(), bj_0.PAIZURI_START);
                this.a(uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cQ.a(runtimeException);
        }
    }

    @Override
    public void func_70619_bc() {
        block7: {
            super.func_70619_bc();
            if (this.D() == bj_0.WAITDOGGY) {
                EntityPlayer entityPlayer;
                block8: {
                    entityPlayer = this.l();
                    try {
                        try {
                            try {
                                if (entityPlayer == null || !(entityPlayer.func_70011_f(this.t().field_72450_a, this.t().field_72448_b, this.t().field_72449_c) < 1.0)) break block7;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cQ.a(runtimeException);
                            }
                            if (!this.d(entityPlayer.getPersistentID())) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cQ.a(runtimeException);
                        }
                        entityPlayer.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + "sowy no lesbo action yet uwu"));
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cQ.a(runtimeException);
                    }
                }
                this.g(entityPlayer.getPersistentID());
                entityPlayer.func_70634_a(this.func_174791_d().field_72450_a, this.t().field_72448_b, this.func_174791_d().field_72449_c);
                this.a((EntityPlayerMP)entityPlayer, false);
                entityPlayer.func_191958_b(0.0f, 0.0f, 0.0f, 0.0f);
                entityPlayer.field_71075_bZ.field_75100_b = true;
                this.field_70170_p.func_152378_a((UUID)this.q()).field_71075_bZ.field_75100_b = true;
                this.a(0.0, 0.0, 0.4, 0.0f, 60.0f);
                this.E = null;
                this.b(bj_0.DOGGYSTART);
                at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
            }
        }
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        cQ.a(entityPlayer, this, new String[]{"action.names.blowjob", "action.names.boobjob"}, false);
        return true;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected bj_0 c(bj_0 var1_1) {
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

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            if (bj_02 != bj_0.SUCKBLOWJOB && bj_02 != bj_0.THRUSTBLOWJOB) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cQ.a(runtimeException);
                        }
                        this.a(0.0, 0.0, 0.0, 0.0f, 70.0f);
                        return bj_0.CUMBLOWJOB;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cQ.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.DOGGYSLOW && bj_02 != bj_0.DOGGYFAST) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cQ.a(runtimeException);
                    }
                    return bj_0.DOGGYCUM;
                }
                catch (RuntimeException runtimeException) {
                    throw cQ.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.PAIZURI_FAST && bj_02 != bj_0.PAIZURI_SLOW) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw cQ.a(runtimeException);
                }
                return bj_0.PAIZURI_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw cQ.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void b(bj_0 bj_02) {
        block22: {
            bj_0 bj_03;
            block20: {
                block18: {
                    bj_03 = this.D();
                    try {
                        block19: {
                            try {
                                try {
                                    if (bj_03 != bj_0.DOGGYCUM) break block18;
                                    if (bj_02 == bj_0.DOGGYSLOW) break block19;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cQ.a(runtimeException);
                                }
                                if (bj_02 != bj_0.DOGGYFAST) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cQ.a(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cQ.a(runtimeException);
                    }
                }
                try {
                    block21: {
                        try {
                            try {
                                if (bj_03 != bj_0.CUMBLOWJOB) break block20;
                                if (bj_02 == bj_0.THRUSTBLOWJOB) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cQ.a(runtimeException);
                            }
                            if (bj_02 != bj_0.SUCKBLOWJOB) break block20;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cQ.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cQ.a(runtimeException);
                }
            }
            try {
                block23: {
                    try {
                        try {
                            if (bj_03 != bj_0.PAIZURI_CUM) break block22;
                            if (bj_02 == bj_0.PAIZURI_SLOW) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cQ.a(runtimeException);
                        }
                        if (bj_02 != bj_0.PAIZURI_FAST) break block22;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cQ.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cQ.a(runtimeException);
            }
        }
        super.b(bj_02);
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
    public void registerControllers(AnimationData animationData) {
        try {
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cQ.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 37[SWITCH]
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
        animationData.addAnimationController(this.B);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

