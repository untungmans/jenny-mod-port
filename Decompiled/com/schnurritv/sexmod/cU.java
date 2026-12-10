/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a_0;
import com.schnurritv.sexmod.bb;
import com.schnurritv.sexmod.bc;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.c6;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.c_;
import com.schnurritv.sexmod.cj;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.p;
import com.schnurritv.sexmod.w_0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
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
public class cU
extends cj {
    public static final DataParameter<Boolean> aw = EntityDataManager.func_187226_a(cU.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(126);
    bj_0 ay = null;
    boolean ax = false;
    boolean av = true;
    boolean au = true;
    boolean at = false;
    boolean az = false;
    String as = "";

    public cU(World world) {
        super(world);
    }

    public cU(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 0.9f;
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
        String[] stringArray = cU.a(this);
        try {
            if (stringArray.length < 8) {
                return super.a(n);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        return bc.values()[Integer.parseInt(stringArray[7])].a();
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        w_0 w_02 = w_0.values()[this.func_70681_au().nextInt(w_0.values().length)];
        this.D.func_187214_a(aq, (Object)new BlockPos(w_02.a()));
        this.D.func_187214_a(an, (Object)ct.aN.name());
        this.D.func_187214_a(aw, (Object)false);
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("anal".equals(string)) {
                this.a(uUID);
                this.b(bj_0.NELSON_INTRO);
                this.a(this.L(), bj_0.NELSON_INTRO);
                this.d(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        try {
            if ("paizuri".equals(string)) {
                this.a(uUID);
                this.b(bj_0.PAIZURI_START);
                this.a(this.L(), bj_0.PAIZURI_START);
                this.d(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean b(EntityPlayer entityPlayer) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(this, entityPlayer, new String[]{"anal", "paizuri"}, null, false));
        return true;
    }

    @Override
    protected String a(StringBuilder stringBuilder) {
        cC.b(stringBuilder, 3);
        cC.b(stringBuilder, 2);
        cC.b(stringBuilder, 2);
        cC.b(stringBuilder, 7);
        cC.b(stringBuilder, 7);
        cC.b(stringBuilder, 5);
        cC.b(stringBuilder, c6.values().length - 1);
        cC.b(stringBuilder, bc.values().length - 1);
        cC.b(stringBuilder, w_0.values().length - 1);
        cC.c(stringBuilder, 0);
        return stringBuilder.toString();
    }

    @Override
    public ArrayList<Integer> S() {
        return new ArrayList<Integer>(){
            {
                this.add(4);
                this.add(3);
                this.add(3);
                this.add(16);
                this.add(16);
                this.add(6);
                this.add(c6.values().length);
                this.add(bc.values().length);
                this.add(w_0.values().length);
            }
        };
    }

    @Override
    public List<Integer> U() {
        return Collections.singletonList(2);
    }

    @Override
    protected void b() {
        bb.b();
        bg_0.a();
    }

    public float func_70047_e() {
        return 0.75f;
    }

    @Override
    public void func_70071_h_() {
        try {
            super.func_70071_h_();
            if (!this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        bj_0 bj_02 = this.D();
        this.a(bj_02);
        this.c(bj_02);
        this.ay = bj_02;
    }

    @Override
    public void w() {
        super.w();
        this.D.func_187227_b(aw, (Object)false);
    }

    @SideOnly(value=Side.CLIENT)
    void c(bj_0 bj_02) {
        block4: {
            try {
                try {
                    if (bj_02 != bj_0.NELSON_FAST || this.ay == bj_0.NELSON_FAST) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw cU.c(runtimeException);
                }
                this.at = false;
            }
            catch (RuntimeException runtimeException) {
                throw cU.c(runtimeException);
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    void a(bj_0 bj_02) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            if (!minecraft.field_71439_g.getPersistentID().equals(this.r())) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        try {
            if (minecraft.field_71474_y.field_74320_O != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        try {
            switch (bj_02) {
                case NELSON_CUM: 
                case NELSON_FAST: 
                case NELSON_INTRO: 
                case NELSON_SLOW: {
                    minecraft.field_71474_y.field_74320_O = 2;
                    break;
                }
                default: {
                    return;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
    }

    @Override
    public void c(List<Integer> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int n : list) {
            cC.c(stringBuilder, n);
        }
        cC.c(stringBuilder, 1);
        this.D.func_187227_b(ao, (Object)stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    protected bj_0 c(bj_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    public void b(bj_0 bj_02) {
        block41: {
            bj_0 bj_03;
            block40: {
                block39: {
                    block37: {
                        block35: {
                            block33: {
                                bj_03 = this.D();
                                try {
                                    block34: {
                                        try {
                                            try {
                                                if (bj_03 != bj_0.PAIZURI_CUM) break block33;
                                                if (bj_02 == bj_0.PAIZURI_SLOW) break block34;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw cU.c(runtimeException);
                                            }
                                            if (bj_02 != bj_0.PAIZURI_FAST) break block33;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw cU.c(runtimeException);
                                        }
                                    }
                                    return;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cU.c(runtimeException);
                                }
                            }
                            try {
                                block36: {
                                    try {
                                        try {
                                            if (bj_03 != bj_0.NELSON_CUM) break block35;
                                            if (bj_02 == bj_0.NELSON_SLOW) break block36;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw cU.c(runtimeException);
                                        }
                                        if (bj_02 != bj_0.NELSON_FAST) break block35;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cU.c(runtimeException);
                                    }
                                }
                                return;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cU.c(runtimeException);
                            }
                        }
                        try {
                            block38: {
                                try {
                                    try {
                                        if (bj_03 != bj_0.BREEDING_CUM_0) break block37;
                                        if (bj_02 == bj_0.BREEDING_SLOW_0) break block38;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cU.c(runtimeException);
                                    }
                                    if (bj_02 != bj_0.BREEDING_FAST_0) break block37;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cU.c(runtimeException);
                                }
                            }
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cU.c(runtimeException);
                        }
                    }
                    try {
                        try {
                            if (bj_02 != bj_0.PAIZURI_START || this.field_70170_p.field_72995_K) break block39;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cU.c(runtimeException);
                        }
                        this.i();
                    }
                    catch (RuntimeException runtimeException) {
                        throw cU.c(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.NELSON_INTRO || this.field_70170_p.field_72995_K) break block40;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cU.c(runtimeException);
                    }
                    this.k();
                }
                catch (RuntimeException runtimeException) {
                    throw cU.c(runtimeException);
                }
            }
            try {
                if (bj_02 == bj_0.NELSON_CUM) {
                    this.D.func_187227_b(aw, (Object)true);
                }
            }
            catch (RuntimeException runtimeException) {
                throw cU.c(runtimeException);
            }
            try {
                try {
                    if (bj_03 != bj_0.NELSON_CUM || bj_02 == bj_0.NELSON_CUM) break block41;
                }
                catch (RuntimeException runtimeException) {
                    throw cU.c(runtimeException);
                }
                this.D.func_187227_b(aw, (Object)false);
            }
            catch (RuntimeException runtimeException) {
                throw cU.c(runtimeException);
            }
        }
        super.b(bj_02);
    }

    void k() {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        this.b(entityPlayer.field_70177_z);
        this.field_70145_X = true;
        this.func_189654_d(true);
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        entityPlayer.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v - 1.0);
    }

    void i() {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        this.b(entityPlayer.field_70177_z + 180.0f);
        this.field_70145_X = true;
        this.func_189654_d(true);
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        entityPlayer.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u - 0.5, entityPlayer.field_70161_v - (double)0.6f);
        entityPlayer.field_70125_A = 70.0f;
        entityPlayer.field_70127_C = 70.0f;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected bj_0 a(bj_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 21[SWITCH]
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
            super.registerControllers(animationData);
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cU.c(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 33[SWITCH]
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
        this.b.transitionLengthTicks = 2.0;
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    private static RuntimeException c(RuntimeException runtimeException) {
        return runtimeException;
    }
}

