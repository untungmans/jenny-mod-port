/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.a_0;
import com.schnurritv.sexmod.aq_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bf;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bu_0;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.c_;
import com.schnurritv.sexmod.cj;
import com.schnurritv.sexmod.p;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.util.MatrixStack;

public class cn
extends cj
implements aq_0 {
    public static final EyeAndKoboldColor at = EyeAndKoboldColor.PURPLE;
    public static final DataParameter<Float> ax = EntityDataManager.func_187226_a(cn.class, (DataSerializer)DataSerializers.field_187193_c).func_187156_b().func_187161_a(122);
    boolean au = false;
    boolean aw = true;
    boolean av = false;
    int as = 0;

    protected cn(World world) {
        super(world);
    }

    public cn(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.values()[this.func_70681_au().nextInt(EyeAndKoboldColor.values().length)];
        this.D.func_187214_a(aq, (Object)new BlockPos(eyeAndKoboldColor.getMainColor()));
        this.D.func_187214_a(an, (Object)at.name());
        this.D.func_187214_a(ax, (Object)Float.valueOf(0.0f));
    }

    @Override
    public AxisAlignedBB a(EntityPlayer entityPlayer) {
        float f2 = 0.6f;
        float f3 = 0.9f;
        float f4 = f2 / 2.0f;
        return new AxisAlignedBB(entityPlayer.field_70165_t - (double)f4, entityPlayer.field_70163_u, entityPlayer.field_70161_v - (double)f4, entityPlayer.field_70165_t + (double)f4, entityPlayer.field_70163_u + (double)f3, entityPlayer.field_70161_v + (double)f4);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void c(List<Integer> var1_1) {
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
    public ArrayList<Integer> T() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        arrayList.add(Math.round(((Float)this.D.func_187225_a(ax)).floatValue() * 100.0f / 0.25f));
        arrayList.add(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((String)this.D.func_187225_a(an))));
        arrayList.add(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((Vec3i)this.D.func_187225_a(aq))));
        return arrayList;
    }

    @Override
    protected String a(StringBuilder stringBuilder) {
        cC.a(stringBuilder, 8);
        cC.a(stringBuilder, 3);
        cC.b(stringBuilder);
        cC.b(stringBuilder);
        cC.b(stringBuilder, 2);
        cC.b(stringBuilder, 2);
        cC.b(stringBuilder, 1);
        cC.b(stringBuilder, 1);
        return stringBuilder.toString();
    }

    @Override
    public ArrayList<Integer> S() {
        return new ArrayList<Integer>(){
            {
                this.add(101);
                this.add(EyeAndKoboldColor.values().length);
                this.add(EyeAndKoboldColor.values().length);
                this.add(8);
                this.add(3);
                this.add(101);
                this.add(101);
                this.add(3);
                this.add(3);
                this.add(4);
                this.add(2);
            }
        };
    }

    @Override
    protected void b() {
        bu_0.b();
        bf.a();
    }

    @Override
    public float s() {
        float f2 = 0.25f - ((Float)this.D.func_187225_a(ax)).floatValue();
        return 1.4f - f2;
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("anal".equals(string)) {
                this.a(uUID);
                this.b(bj_0.KOBOLD_ANAL_START);
                this.a(this.L(), bj_0.KOBOLD_ANAL_START);
                this.d(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        try {
            if ("oral".equals(string)) {
                this.a(uUID);
                this.b(bj_0.STARTBLOWJOB);
                this.a(this.L(), bj_0.STARTBLOWJOB);
                this.d(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        try {
            if ("mating".equals(string)) {
                this.a(uUID);
                this.b(bj_0.MATING_PRESS_START);
                this.a(this.L(), bj_0.MATING_PRESS_START);
                this.d(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean b(EntityPlayer entityPlayer) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(this, entityPlayer, new String[]{"anal", "oral", "mating"}, null, false));
        return true;
    }

    @Override
    public boolean a() {
        boolean bl2;
        Block block = this.field_70170_p.func_180495_p(this.func_180425_c().func_177982_a(0, 1, 0)).func_177230_c();
        try {
            bl2 = !block.func_176205_b((IBlockAccess)this.field_70170_p, this.func_180425_c().func_177982_a(0, 1, 0));
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        return bl2;
    }

    @Override
    protected MatrixStack a(MatrixStack matrixStack) {
        float f2 = 0.25f - ((Float)this.D.func_187225_a(ax)).floatValue();
        matrixStack.scale(1.0f - f2, 1.0f - f2, 1.0f - f2);
        return matrixStack;
    }

    @Override
    protected float a(float f2) {
        float f3 = 1.0f - (0.25f - ((Float)this.D.func_187225_a(ax)).floatValue());
        return f2 * f3;
    }

    @Override
    public p b(int n) {
        return new c_();
    }

    @Override
    public String c(int n) {
        return "textures/entity/kobold/hand.png";
    }

    @Override
    public Vec3i a(int n) {
        try {
            return EyeAndKoboldColor.valueOf((String)this.D.func_187225_a(an)).getMainColor();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return super.a(n);
        }
    }

    @Override
    @Nullable
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.SUCKBLOWJOB_BLINK) {
                return bj_0.THRUSTBLOWJOB;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        try {
            if (bj_02 == bj_0.KOBOLD_ANAL_SLOW) {
                return bj_0.KOBOLD_ANAL_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            if (bj_02 != bj_0.THRUSTBLOWJOB && bj_02 != bj_0.SUCKBLOWJOB_BLINK) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cn.c(runtimeException);
                        }
                        return bj_0.CUMBLOWJOB;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cn.c(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.KOBOLD_ANAL_SLOW && bj_02 != bj_0.KOBOLD_ANAL_FAST) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cn.c(runtimeException);
                    }
                    return bj_0.KOBOLD_ANAL_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw cn.c(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.MATING_PRESS_HARD && bj_02 != bj_0.MATING_PRESS_SOFT) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw cn.c(runtimeException);
                }
                return bj_0.MATING_PRESS_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw cn.c(runtimeException);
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
                                    if (bj_03 != bj_0.MATING_PRESS_CUM) break block18;
                                    if (bj_02 == bj_0.MATING_PRESS_SOFT) break block19;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cn.c(runtimeException);
                                }
                                if (bj_02 != bj_0.MATING_PRESS_HARD) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cn.c(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cn.c(runtimeException);
                    }
                }
                try {
                    block21: {
                        try {
                            try {
                                if (bj_03 != bj_0.KOBOLD_ANAL_CUM) break block20;
                                if (bj_02 == bj_0.KOBOLD_ANAL_SLOW) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cn.c(runtimeException);
                            }
                            if (bj_02 != bj_0.KOBOLD_ANAL_FAST) break block20;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cn.c(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cn.c(runtimeException);
                }
            }
            try {
                block23: {
                    try {
                        try {
                            if (bj_03 != bj_0.CUMBLOWJOB) break block22;
                            if (bj_02 == bj_0.SUCKBLOWJOB) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cn.c(runtimeException);
                        }
                        if (bj_02 != bj_0.THRUSTBLOWJOB) break block22;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cn.c(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cn.c(runtimeException);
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 19[SWITCH]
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

    void b(SoundEvent soundEvent) {
        this.b(soundEvent, 1.0f);
    }

    void b(SoundEvent[] soundEventArray) {
        this.b(soundEventArray, 1.0f);
    }

    void b(SoundEvent[] soundEventArray, float f2) {
        this.b(soundEventArray[this.func_70681_au().nextInt(soundEventArray.length)], f2);
    }

    void b(SoundEvent soundEvent, float f2) {
        float f3 = 0.25f - ((Float)this.D.func_187225_a(ax)).floatValue();
        double d2 = f3 / 0.25f;
        float f4 = (float)b1.a((double)0.9f, (double)1.1f, d2);
        this.a(soundEvent, f2, f4);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
        try {
            super.registerControllers(animationData);
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cn.c(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 34[SWITCH]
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
        this.b.transitionLengthTicks = 3.0;
        this.g.registerSoundListener(iSoundListener);
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    private static RuntimeException c(RuntimeException runtimeException) {
        return runtimeException;
    }
}

