/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.ak_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Renamed from com.schnurritv.sexmod.cT
 */
public class ct_0
extends bg {
    boolean am = false;
    int al = 0;

    protected ct_0(World world) {
        super(world);
    }

    public ct_0(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 1.6f;
    }

    public float func_70047_e() {
        return 1.64f;
    }

    @Override
    public boolean i() {
        return false;
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public p b(int n2) {
        return new ak_0();
    }

    @Override
    public String c(int n2) {
        return "textures/entity/slime/hand.png";
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("action.names.blowjob".equals(string)) {
                this.a(0, bj_0.SUCKBLOWJOB);
                this.b(bj_0.SUCKBLOWJOB);
                this.a(uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        ct_0.a(entityPlayer, this, new String[]{"action.names.blowjob"}, false);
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
                                if (this.D() != bj_0.CUMBLOWJOB) break block12;
                                if (bj_02 == bj_0.THRUSTBLOWJOB) break block13;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ct_0.a(runtimeException);
                            }
                            if (bj_02 != bj_0.SUCKBLOWJOB) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ct_0.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ct_0.a(runtimeException);
                }
            }
            try {
                block15: {
                    try {
                        try {
                            if (this.D() != bj_0.DOGGYCUM) break block14;
                            if (bj_02 == bj_0.DOGGYFAST) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ct_0.a(runtimeException);
                        }
                        if (bj_02 != bj_0.DOGGYSLOW) break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ct_0.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ct_0.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.SUCKBLOWJOB) {
                return bj_0.THRUSTBLOWJOB;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.DOGGYSLOW) {
                return bj_0.DOGGYFAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block9: {
            block8: {
                try {
                    try {
                        if (bj_02 != bj_0.SUCKBLOWJOB && bj_02 != bj_0.THRUSTBLOWJOB) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ct_0.a(runtimeException);
                    }
                    return bj_0.CUMBLOWJOB;
                }
                catch (RuntimeException runtimeException) {
                    throw ct_0.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.DOGGYSLOW && bj_02 != bj_0.DOGGYFAST) break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw ct_0.a(runtimeException);
                }
                return bj_0.DOGGYCUM;
            }
            catch (RuntimeException runtimeException) {
                throw ct_0.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void func_70619_bc() {
        try {
            super.func_70619_bc();
            if (this.D() != bj_0.WAITDOGGY) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.l();
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
        try {
            if (entityPlayer.func_174791_d().func_72438_d(this.t()) > 1.0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ct_0.a(runtimeException);
        }
        at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
        this.g(entityPlayer.getPersistentID());
        entityPlayer.field_70177_z = this.d().floatValue();
        this.y = this.d().floatValue();
        entityPlayer.func_70107_b(this.t().field_72450_a, this.t().field_72448_b, this.t().field_72449_c);
        entityPlayer.func_191958_b(0.0f, 0.0f, 0.0f, 0.0f);
        this.a(0.0, 0.0, 0.4, 0.0f, 60.0f);
        this.b(bj_0.DOGGYSTART);
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        EntityPlayer entityPlayer2 = this.field_70170_p.func_152378_a(this.q());
        entityPlayer2.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        entityPlayer.field_71075_bZ.field_75100_b = true;
        entityPlayer2.field_71075_bZ.field_75100_b = true;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 17[SWITCH]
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
            throw ct_0.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 25[SWITCH]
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
        animationData.addAnimationController(this.B);
        animationData.addAnimationController(this.b);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

