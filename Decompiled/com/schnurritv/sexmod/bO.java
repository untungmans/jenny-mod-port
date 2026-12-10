/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.u;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class bO
extends bi {
    public static final int Q = 300;
    public static final int L = 8;
    public static final Vec3d N = new Vec3d(0.5, 1.0, 0.0);
    float P = 1.0f;
    public boolean M = false;
    public static final DataParameter<ItemStack> K = EntityDataManager.func_187226_a(bO.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(111);
    boolean H = true;
    int O = 1;
    int J = 1;
    boolean I = false;
    boolean G = false;

    public bO(World world) {
        super(world);
        this.func_70105_a((float)bO.N.field_72450_a, (float)bO.N.field_72448_b);
    }

    public bO(World world, ItemStack itemStack) {
        this(world);
        this.D.func_187227_b(K, (Object)itemStack);
    }

    @Override
    public String P() {
        return "Allie";
    }

    @Override
    public float s() {
        return 1.0f;
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.D.func_187214_a(K, (Object)ItemStack.field_190927_a);
    }

    public boolean b() {
        boolean bl2;
        NBTTagCompound nBTTagCompound = ((ItemStack)this.D.func_187225_a(K)).func_77978_p();
        try {
            if (nBTTagCompound == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        try {
            bl2 = nBTTagCompound.func_74762_e("sexmodUses") == 1;
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        return bl2;
    }

    @Override
    public void func_70619_bc() {
        try {
            super.func_70619_bc();
            if (this.D() == bj_0.NULL) {
                this.field_70170_p.func_72900_e((Entity)this);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                this.field_70170_p.func_72900_e((Entity)this);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void y() {
        try {
            if (!this.G) {
                this.M = true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
    }

    public void func_70071_h_() {
        block17: {
            block18: {
                try {
                    try {
                        try {
                            try {
                                super.func_70071_h_();
                                if (this.P == 1.0f || this.P == -69.0f) break block17;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bO.a(runtimeException);
                            }
                            if (!(this.P <= 0.0f)) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bO.a(runtimeException);
                        }
                        if (!this.f()) break block18;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bO.a(runtimeException);
                    }
                    at_0.a.sendToServer((IMessage)new u(this.A()));
                    bE.a(true);
                }
                catch (RuntimeException runtimeException) {
                    throw bO.a(runtimeException);
                }
            }
            this.P = -69.0f;
        }
        try {
            if (!this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        try {
            if (this.M) {
                this.h();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        try {
            if (this.H) {
                this.d();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        this.f();
    }

    void f() {
        try {
            if (this.field_70173_aa % 10 != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        int n = this.func_70681_au().nextInt(8);
        Vec3d vec3d = this.b("tail" + n, true, this.field_70177_z).func_178787_e(this.func_174791_d());
        this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, this.func_70681_au().nextGaussian() * (double)0.01f, this.func_70681_au().nextGaussian() * (double)0.01f, this.func_70681_au().nextGaussian() * (double)0.01f, new int[0]);
    }

    @SideOnly(value=Side.CLIENT)
    void d() {
        this.H = false;
        b1.a(this.field_70170_p, EnumParticleTypes.PORTAL, this.func_174791_d(), 300, 0.75, 1.5);
    }

    @SideOnly(value=Side.CLIENT)
    void h() {
        this.b((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        this.M = false;
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        this.G = false;
        String[] stringArray = new String[]{"action.names.makemerichallie", "action.names.deepthroat", "Reverse cowgirl"};
        bO.a(entityPlayer, this, stringArray, false);
        return true;
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.DEEPTHROAT_SLOW) {
                return bj_0.DEEPTHROAT_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW) {
                return bj_0.REVERSE_COWGIRL_FAST_START;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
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
                        throw bO.a(runtimeException);
                    }
                    return bj_0.DEEPTHROAT_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw bO.a(runtimeException);
                }
            }
            try {
                block11: {
                    try {
                        try {
                            if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW || bj_02 == bj_0.REVERSE_COWGIRL_FAST_START) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bO.a(runtimeException);
                        }
                        if (bj_02 != bj_0.REVERSE_COWGIRL_FAST_CONTINUES) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bO.a(runtimeException);
                    }
                }
                return bj_0.REVERSE_COWGIRL_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw bO.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void b(bj_0 bj_02) {
        block22: {
            block20: {
                block18: {
                    try {
                        block19: {
                            try {
                                try {
                                    if (this.D() != bj_0.DEEPTHROAT_CUM) break block18;
                                    if (bj_02 == bj_0.DEEPTHROAT_FAST) break block19;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw bO.a(runtimeException);
                                }
                                if (bj_02 != bj_0.DEEPTHROAT_SLOW) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bO.a(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bO.a(runtimeException);
                    }
                }
                try {
                    block21: {
                        try {
                            try {
                                try {
                                    if (this.D() != bj_0.REVERSE_COWGIRL_CUM) break block20;
                                    if (bj_02 == bj_0.REVERSE_COWGIRL_SLOW) break block21;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw bO.a(runtimeException);
                                }
                                if (bj_02 == bj_0.REVERSE_COWGIRL_FAST_START) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bO.a(runtimeException);
                            }
                            if (bj_02 != bj_0.REVERSE_COWGIRL_FAST_CONTINUES) break block20;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bO.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw bO.a(runtimeException);
                }
            }
            try {
                try {
                    if (this.field_70170_p.field_72995_K || bj_02 != bj_0.REVERSE_COWGIRL_START) break block22;
                }
                catch (RuntimeException runtimeException) {
                    throw bO.a(runtimeException);
                }
                this.a();
            }
            catch (RuntimeException runtimeException) {
                throw bO.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    void a() {
        EntityPlayer entityPlayer = this.h();
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        Vec3d vec3d = this.o();
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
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

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
        try {
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 26[SWITCH]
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

    @Override
    public void a(String string, UUID uUID) {
        bj_0 bj_02;
        bO bO2;
        String string2;
        String string3;
        bO bO3;
        block8: {
            bj_0 bj_03;
            bO bO4;
            block10: {
                block9: {
                    try {
                        try {
                            this.G = true;
                            if (!"action.names.makemerichallie".equals(string)) break block8;
                            bO4 = this;
                            if (!this.b()) break block9;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bO.a(runtimeException);
                        }
                        bj_03 = bj_0.RICH_FIRST_TIME;
                        break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bO.a(runtimeException);
                    }
                }
                bj_03 = bj_0.RICH_NORMAL;
            }
            bO4.b(bj_03);
            return;
        }
        try {
            bO3 = this;
            string3 = "animationFollowUp";
            string2 = "action.names.deepthroat".equals(string) ? "deepthroat" : "reverse_cowgirl";
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        try {
            bO3.a(string3, string2);
            bO2 = this;
            bj_02 = this.b() ? bj_0.ALLIE_PREPARE_FIRST_TIME : bj_0.ALLIE_PREPARE_NORMAL;
        }
        catch (RuntimeException runtimeException) {
            throw bO.a(runtimeException);
        }
        bO2.b(bj_02);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

