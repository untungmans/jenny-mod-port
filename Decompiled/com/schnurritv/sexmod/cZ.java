/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.aV;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.ax_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.c0;
import com.schnurritv.sexmod.f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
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

public class cZ
extends bi {
    static final double O = (double)0.7f;
    static final float I = 0.9f;
    static final double Q = 100.0;
    static final float P = 0.1f;
    static final int J = 2400;
    b R = com.schnurritv.sexmod.cZ$b.IDLE;
    public static DataParameter<Integer> S = EntityDataManager.func_187226_a(cZ.class, (DataSerializer)DataSerializers.field_187192_b).func_187156_b().func_187161_a(113);
    public static DataParameter<Float> K = EntityDataManager.func_187226_a(cZ.class, (DataSerializer)DataSerializers.field_187193_c).func_187156_b().func_187161_a(112);
    public static DataParameter<Integer> N = EntityDataManager.func_187226_a(cZ.class, (DataSerializer)DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);
    int M = 0;
    boolean G = true;
    boolean H = false;
    int L = 0;

    public cZ(World world) {
        super(world);
    }

    @Override
    public String P() {
        return "Slime";
    }

    @Override
    public float s() {
        return 1.6f;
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
                                throw cZ.a(runtimeException);
                            }
                            if (bj_02 != bj_0.SUCKBLOWJOB) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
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
                            throw cZ.a(runtimeException);
                        }
                        if (bj_02 != bj_0.DOGGYSLOW) break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cZ.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean G() {
        return false;
    }

    @Override
    protected void func_184651_r() {
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_184212_Q().func_187214_a(N, (Object)0);
        this.func_184212_Q().func_187214_a(K, (Object)Float.valueOf(0.0f));
        this.func_184212_Q().func_187214_a(S, (Object)-1);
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
                        throw cZ.a(runtimeException);
                    }
                    return bj_0.CUMBLOWJOB;
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.DOGGYSLOW && bj_02 != bj_0.DOGGYFAST) break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
                }
                return bj_0.DOGGYCUM;
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.SUCKBLOWJOB) {
                return bj_0.THRUSTBLOWJOB;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.DOGGYSLOW) {
                return bj_0.DOGGYFAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        return null;
    }

    protected float func_175134_bD() {
        return 0.9f;
    }

    @Override
    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        super.func_70014_b(nBTTagCompound);
        nBTTagCompound.func_74768_a("hornyLevel", ((Integer)this.D.func_187225_a(N)).intValue());
        nBTTagCompound.func_74768_a("ticksUntilBirth", ((Integer)this.D.func_187225_a(S)).intValue());
    }

    @Override
    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        try {
            super.func_70037_a(nBTTagCompound);
            this.D.func_187227_b(N, (Object)nBTTagCompound.func_74762_e("hornyLevel"));
            this.D.func_187227_b(S, (Object)nBTTagCompound.func_74762_e("ticksUntilBirth"));
            if ((Integer)this.D.func_187225_a(N) != 0) {
                this.D.func_187227_b(t, (Object)0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        this.field_70145_X = false;
        this.func_189654_d(false);
    }

    @Override
    protected ResourceLocation func_184647_J() {
        return ax_0.b;
    }

    @Override
    public void w() {
        this.D.func_187227_b(N, (Object)0);
        this.D.func_187227_b(t, (Object)1);
    }

    @Override
    public void func_70619_bc() {
        block8: {
            block9: {
                try {
                    try {
                        try {
                            try {
                                super.func_70619_bc();
                                this.i();
                                this.a();
                                if (!this.func_70644_a(c0.b) || this.R != com.schnurritv.sexmod.cZ$b.IDLE) break block8;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cZ.a(runtimeException);
                            }
                            if ((Integer)this.D.func_187225_a(S) != -1) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                        this.D.func_187227_b(N, (Object)2);
                        if ((Integer)this.D.func_187225_a(t) != 1) break block9;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cZ.a(runtimeException);
                    }
                    this.b(bj_0.UNDRESS);
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
                }
            }
            this.func_184589_d(c0.b);
        }
    }

    public void func_70071_h_() {
        block10: {
            try {
                super.func_70071_h_();
                if (this.D() == bj_0.NULL) {
                    this.d();
                }
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
            try {
                try {
                    if ((Integer)this.D.func_187225_a(N) < 2 || this.field_70173_aa % 10 != 0) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
                }
                cZ.a(EnumParticleTypes.HEART, (bi)this);
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                this.b();
                this.h();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    void h() {
        try {
            if (this.r() == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
        try {
            if (!this.r().equals(entityPlayerSP.getPersistentID())) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        Vec3d vec3d = this.func_174791_d();
        Vec3d vec3d2 = b1.a(new Vec3d(0.0, 0.0, (double)0.65f), this.d().floatValue());
        vec3d = vec3d.func_178787_e(vec3d2);
        entityPlayerSP.func_70107_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        entityPlayerSP.func_70016_h(0.0, 0.0, 0.0);
    }

    void b() {
        int n2 = (Integer)this.D.func_187225_a(S);
        try {
            if (n2 == -1) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        try {
            cZ.a(EnumParticleTypes.SPELL_WITCH, (bi)this);
            if (n2 == 0) {
                this.a(az_0.MISC_PLOB[0]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
    }

    void a() {
        int n2 = (Integer)this.D.func_187225_a(S);
        try {
            if (n2 == -1) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        try {
            this.D.func_187227_b(S, (Object)(n2 - 1));
            if (--n2 >= 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        aV aV2 = new aV(this.field_70170_p);
        aV2.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70170_p.func_72838_d((Entity)aV2);
        this.D.func_187227_b(S, (Object)-1);
    }

    void i() {
        block21: {
            block20: {
                EntityPlayer entityPlayer;
                block19: {
                    block17: {
                        int n2 = (Integer)this.D.func_187225_a(N);
                        try {
                            if (n2 < 2) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                        try {
                            try {
                                try {
                                    if (n2 < 4 || !this.field_70122_E) break block17;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cZ.a(runtimeException);
                                }
                                if (this.D() != bj_0.NULL) break block17;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cZ.a(runtimeException);
                            }
                            this.a(this.func_174791_d());
                            this.b(this.field_70177_z);
                            this.D.func_187227_b(z, (Object)true);
                            this.func_189654_d(true);
                            this.field_70145_X = true;
                            this.b(bj_0.STARTDOGGY);
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                    }
                    entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 1.0);
                    try {
                        block18: {
                            try {
                                try {
                                    if (entityPlayer == null || !entityPlayer.field_70122_E) break block18;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cZ.a(runtimeException);
                                }
                                if (cZ.a(entityPlayer) == null) break block19;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cZ.a(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cZ.a(runtimeException);
                    }
                }
                this.a(this.func_174791_d());
                this.b(this.field_70177_z);
                this.D.func_187227_b(z, (Object)true);
                this.func_189654_d(true);
                this.field_70145_X = true;
                entityPlayer.func_189654_d(true);
                entityPlayer.field_70145_X = true;
                at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
                this.g(entityPlayer.getPersistentID());
                entityPlayer.field_70177_z = this.d().floatValue();
                Vec3d vec3d = b1.a(new Vec3d(0.0, 0.0, (double)0.65f), this.d().floatValue());
                try {
                    entityPlayer.func_70107_b(this.field_70165_t + vec3d.field_72450_a, this.field_70163_u, this.field_70161_v + vec3d.field_72449_c);
                    if (this.D() != bj_0.WAITDOGGY) break block20;
                    this.b(bj_0.DOGGYSTART);
                    break block21;
                }
                catch (RuntimeException runtimeException) {
                    throw cZ.a(runtimeException);
                }
            }
            this.b(bj_0.SUCKBLOWJOB);
        }
    }

    void d() {
        block36: {
            block33: {
                boolean bl2;
                block35: {
                    block34: {
                        block30: {
                            float f2;
                            block32: {
                                block31: {
                                    try {
                                        try {
                                            if (!this.field_70170_p.field_72995_K) break block30;
                                            if ((double)this.M != 90.0) break block31;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw cZ.a(runtimeException);
                                        }
                                        this.R = com.schnurritv.sexmod.cZ$b.JUMP_START;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cZ.a(runtimeException);
                                    }
                                }
                                try {
                                    try {
                                        if (this.G || !this.field_70122_E) break block32;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cZ.a(runtimeException);
                                    }
                                    this.R = com.schnurritv.sexmod.cZ$b.JUMP_END;
                                    this.M = 0;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cZ.a(runtimeException);
                                }
                            }
                            this.field_70177_z = f2 = ((Float)this.D.func_187225_a(K)).floatValue();
                            this.field_70759_as = f2;
                            this.field_70761_aq = f2;
                            break block36;
                        }
                        try {
                            if ((double)this.M == 85.0) {
                                this.D.func_187227_b(K, (Object)Float.valueOf(this.g()));
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                        try {
                            if ((double)this.M == 100.0) {
                                this.f();
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (this.G || !this.field_70122_E) break block33;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw cZ.a(runtimeException);
                                    }
                                    cZ cZ2 = this;
                                    if ((Integer)this.D.func_187225_a(S) != -1) break block34;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw cZ.a(runtimeException);
                                }
                                if (!(this.func_70681_au().nextFloat() < 0.1f)) break block34;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cZ.a(runtimeException);
                            }
                            bl2 = true;
                            break block35;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cZ.a(runtimeException);
                        }
                    }
                    bl2 = false;
                }
                cZ2.H = bl2;
            }
            try {
                if (!this.H || this.M != 50) break block36;
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
            int n2 = (Integer)this.D.func_187225_a(N);
            int n3 = n2 + 1;
            try {
                this.D.func_187227_b(N, (Object)n3);
                if (n3 == 1) {
                    this.b(bj_0.UNDRESS);
                }
            }
            catch (RuntimeException runtimeException) {
                throw cZ.a(runtimeException);
            }
        }
        try {
            if (this.field_70122_E) {
                ++this.M;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        this.G = this.field_70122_E;
    }

    void f() {
        float f2;
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        this.func_70664_aZ();
        this.field_70177_z = f2 = ((Float)this.D.func_187225_a(K)).floatValue();
        this.field_70126_B = f2;
        Vec3d vec3d = new Vec3d(0.0, 0.0, (double)0.7f);
        vec3d = b1.a(vec3d, f2);
        this.field_70159_w = vec3d.field_72450_a;
        this.field_70179_y = vec3d.field_72449_c;
        this.M = 0;
    }

    float g() {
        int n2 = (Integer)this.D.func_187225_a(N);
        try {
            if ((Integer)this.D.func_187225_a(S) != -1) {
                return this.c();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        try {
            if (n2 < 2) {
                return this.c();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 30.0);
        try {
            if (entityPlayer == null) {
                return this.c();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        try {
            if (cZ.a(entityPlayer) != null) {
                return this.c();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cZ.a(runtimeException);
        }
        return (float)Math.atan2(this.field_70161_v - entityPlayer.field_70161_v, this.field_70165_t - entityPlayer.field_70165_t) * 57.29578f + 90.0f;
    }

    float c() {
        return com.schnurritv.sexmod.f.a.nextFloat() * 360.0f;
    }

    public void func_180430_e(float f2, float f3) {
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 7[SWITCH]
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
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 22[SWITCH]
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
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    static enum b {
        IDLE("animation.slime.idle"),
        JUMP_START("animation.slime.jumpstart"),
        JUMP_AIR("animation.slime.jumpair"),
        JUMP_END("animation.slime.jumpend");

        String b;

        public String a() {
            return this.b;
        }

        private b(String string2) {
            this.b = string2;
        }
    }
}

