/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.aK;
import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.ax_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.ba_0;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.c0;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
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

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ca
extends bs
implements aK {
    static final float ai = 10.0f;
    static final int ac = 16;
    static final int aj = 79;
    static final int an = 109;
    static final int al = 150;
    static final int aa = 20;
    static final int X = 110;
    static final int Y = 4;
    int V = -1;
    boolean ah = false;
    boolean Z = false;
    boolean am = false;
    int ad = -1;
    int ae = -1;
    int W = -1;
    int af = -1;
    boolean ak = false;
    Object[] U;
    int ao = -1;
    int ag = 1;
    boolean ab = false;

    public ca(World world) {
        super(world);
        this.M = -85;
        this.R = -175;
        this.I = -85;
        this.O = new Vec3d(-0.1, 0.05, 0.0);
    }

    public ca(World world, boolean bl2) {
        this(world);
        this.j = bl2;
    }

    @Override
    public void d() {
        this.c("Okay, I will be residing here then..");
        this.a(az_0.GIRLS_ELLIE_HUH[0], 6.0f);
    }

    @Override
    public String P() {
        return "Ellie";
    }

    @Override
    protected ResourceLocation func_184647_J() {
        return ax_0.a;
    }

    boolean a() {
        boolean bl2;
        try {
            if (this.j) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            bl2 = this.field_70170_p.func_180495_p(this.func_180425_c().func_177982_a(0, 2, 0)).func_177230_c() != Blocks.field_150350_a;
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        return bl2;
    }

    public float func_70047_e() {
        float f2;
        try {
            f2 = this.a() ? 1.53f : 1.9f;
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        return f2;
    }

    @Override
    public float s() {
        return 0.4f;
    }

    @Override
    public void b() {
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                this.j();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                this.j();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        float f2 = entityPlayer.field_70177_z - 180.0f;
        this.b(f2);
        this.b(bj_0.CARRY_INTRO);
        this.a(true);
    }

    @Override
    public boolean G() {
        try {
            if (this.D() == bj_0.CARRY_INTRO) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        return true;
    }

    public boolean a(EntityPlayer entityPlayer, boolean bl2) {
        try {
            if (bl2) {
                ca.a(entityPlayer, this, new String[]{"action.names.cowgirl", "action.names.missionary"}, false);
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if ((Integer)this.D.func_187225_a(t) == 0) {
                ca.a(entityPlayer, this, new String[]{"action.names.dressup"}, true);
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        ca.a(entityPlayer, this, new String[]{"Face fuck"}, true);
        return true;
    }

    @Override
    public void m() {
        super.m();
        this.c("stay safe darling~");
        this.a(az_0.GIRLS_ELLIE_SIGH[1], 6.0f);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(String var1_1, UUID var2_2) {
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
    protected void a(EntityPlayerMP entityPlayerMP, boolean bl2) {
    }

    @Override
    public void b(bj_0 bj_02) {
        block30: {
            bj_0 bj_03;
            block28: {
                block26: {
                    block25: {
                        bj_03 = this.D();
                        try {
                            try {
                                if (bj_02 != bj_0.HUGSELECTED || this.field_70170_p.field_72995_K) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca.a(runtimeException);
                            }
                            this.af = 79;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca.a(runtimeException);
                        }
                    }
                    try {
                        block27: {
                            try {
                                try {
                                    if (bj_03 != bj_0.MISSIONARY_CUM) break block26;
                                    if (bj_02 == bj_0.MISSIONARY_FAST) break block27;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca.a(runtimeException);
                                }
                                if (bj_02 != bj_0.MISSIONARY_SLOW) break block26;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca.a(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca.a(runtimeException);
                    }
                }
                try {
                    block29: {
                        try {
                            try {
                                if (bj_03 != bj_0.COWGIRLCUM) break block28;
                                if (bj_02 == bj_0.COWGIRLSLOW) break block29;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca.a(runtimeException);
                            }
                            if (bj_02 != bj_0.COWGIRLFAST) break block28;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ca.a(runtimeException);
                }
            }
            try {
                block31: {
                    try {
                        try {
                            if (bj_03 != bj_0.CARRY_CUM) break block30;
                            if (bj_02 == bj_0.CARRY_SLOW) break block31;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca.a(runtimeException);
                        }
                        if (bj_02 != bj_0.CARRY_FAST) break block30;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
        }
        try {
            if (bj_02 == bj_0.CARRY_INTRO) {
                this.V = 0;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        super.b(bj_02);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_70071_h_() {
        try {
            super.func_70071_h_();
            if (this.Z) {
                this.a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, true);
                this.Z = false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.v();
        this.r();
    }

    void r() {
        try {
            if (aT.b()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.D() != bj_0.CARRY_SLOW) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        aT.c();
    }

    void s() {
        try {
            if (this.V == -1) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (++this.V < 110) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            this.V = -1;
            if (this.D() != bj_0.CARRY_INTRO) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        float f2 = this.d().floatValue();
        Vec3d vec3d = this.o().func_178787_e(b1.a(new Vec3d(0.0, (double)(2.5625f - entityPlayer.func_70047_e()), -0.3125), 180.0f + f2));
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    void v() {
        try {
            if (this.D() != bj_0.SITDOWNIDLE) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.func_70032_d((Entity)entityPlayer) > 1.5f) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (entityPlayer.getPersistentID().equals(Minecraft.func_71410_x().field_71439_g.getPersistentID())) {
                ba_0.b();
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
    }

    @Override
    public void func_70619_bc() {
        super.func_70619_bc();
        this.p();
        this.z();
        this.f();
        this.o();
        this.h();
        this.u();
        this.q();
        this.i();
    }

    void p() {
        try {
            if (this.am) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.am = true;
        this.field_70145_X = false;
        this.func_189654_d(false);
    }

    @Override
    protected void t() {
        Vec3d vec3d;
        Vec3d vec3d2;
        EntityPlayer entityPlayer;
        UUID uUID;
        String string = (String)this.D.func_187225_a(n);
        if ("Missionary".equals(string)) {
            this.D.func_187227_b(t, (Object)0);
            this.b(bj_0.MISSIONARY_START);
            uUID = this.r();
            try {
                if (uUID == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
            entityPlayer = this.field_70170_p.func_152378_a(uUID);
            try {
                if (entityPlayer == null) {
                    this.x();
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
            entityPlayer.func_189654_d(true);
            entityPlayer.field_70145_X = true;
            vec3d2 = this.o();
            entityPlayer.field_70177_z = this.d().floatValue();
            vec3d = b1.a(new Vec3d(0.0, 0.0, 0.1), entityPlayer.field_70177_z);
            vec3d2 = vec3d2.func_178787_e(vec3d);
            entityPlayer.func_70634_a(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
            at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
        }
        if ("cowgirl".equals(string)) {
            this.D.func_187227_b(t, (Object)0);
            this.b(bj_0.COWGIRLSTART);
            uUID = this.r();
            try {
                if (uUID == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
            entityPlayer = this.field_70170_p.func_152378_a(uUID);
            try {
                if (entityPlayer == null) {
                    this.x();
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
            entityPlayer.func_189654_d(true);
            entityPlayer.field_70145_X = true;
            vec3d2 = this.o();
            entityPlayer.field_70177_z = this.d().floatValue() + 180.0f;
            vec3d = b1.a(new Vec3d(0.0, 1.0 - (double)entityPlayer.eyeHeight, -1.8125), entityPlayer.field_70177_z);
            vec3d2 = vec3d2.func_178787_e(vec3d);
            entityPlayer.func_70634_a(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
            at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
        }
    }

    void i() {
        try {
            if (--this.ad != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.t();
    }

    void q() {
        block10: {
            try {
                try {
                    if (this.D() == bj_0.SITDOWNIDLE && this.ad < 0) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw ca.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.func_70032_d((Entity)entityPlayer) > 1.5f) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.ad = 20;
        this.g(entityPlayer.getPersistentID());
    }

    void u() {
        try {
            if (--this.ae != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.b(bj_0.HUGIDLE);
    }

    void h() {
        try {
            if (--this.W != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.b(bj_0.SITDOWNIDLE);
    }

    void o() {
        block16: {
            try {
                try {
                    if (--this.af == 0 || this.ak) break block16;
                }
                catch (RuntimeException runtimeException) {
                    throw ca.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
        }
        try {
            this.ak = true;
            this.D.func_187227_b(z, (Object)false);
            this.b(bj_0.NULL);
            this.field_70145_X = false;
            this.func_189654_d(false);
            if (this.U == null) {
                this.U = this.k();
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.U == null) {
                this.a("no bed in sight...");
                this.field_70170_p.func_184133_a(null, this.func_180425_c(), az_0.GIRLS_ELLIE_SIGH[0], SoundCategory.NEUTRAL, 6.0f, 1.0f);
                this.Q();
                this.j();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer != null) {
                entityPlayer.func_189654_d(false);
                entityPlayer.field_70145_X = false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        Vec3d vec3d = (Vec3d)this.U[0];
        int n = (Integer)this.U[1];
        try {
            if (vec3d.func_72438_d(this.func_174791_d()) > 1.0) {
                this.func_70661_as().func_75492_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, (double)0.35f);
                this.e();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.a(vec3d);
        this.b((float)n);
        this.b(bj_0.SITDOWN);
        this.D.func_187227_b(z, (Object)true);
        this.W = 109;
        this.field_70145_X = true;
        this.func_189654_d(true);
        this.ak = false;
        this.U = null;
    }

    @Override
    public void w() {
        super.w();
        this.ae = -1;
    }

    Object[] k() {
        Vec3d vec3d;
        BlockPos blockPos;
        int n = -1;
        int n2 = 0;
        Vec3d[][] vec3dArrayArray = new Vec3d[][]{{new Vec3d(0.5, 0.0, -0.18), new Vec3d(0.0, 0.0, -1.0), new Vec3d(0.0, 0.0, 1.0)}, {new Vec3d(0.5, 0.0, 1.18), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, -1.0)}, {new Vec3d(-0.18, 0.0, 0.5), new Vec3d(-1.0, 0.0, 0.0), new Vec3d(1.0, 0.0, 0.0)}, {new Vec3d(1.18, 0.0, 0.5), new Vec3d(1.0, 0.0, 0.0), new Vec3d(-1.0, 0.0, 0.0)}};
        int[] nArray = new int[]{0, 180, -90, 90};
        do {
            if ((blockPos = this.a(this.func_180425_c(), ++n2)) == null) {
                return null;
            }
            vec3d = new Vec3d((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
            for (int j = 0; j < vec3dArrayArray.length; ++j) {
                block7: {
                    Vec3d vec3d2 = vec3d.func_178787_e(vec3dArrayArray[j][1]);
                    Block block = this.field_70170_p.func_180495_p(new BlockPos(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c)).func_177230_c();
                    Vec3d vec3d3 = vec3d.func_178787_e(vec3dArrayArray[j][2]);
                    Block block2 = this.field_70170_p.func_180495_p(new BlockPos(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c)).func_177230_c();
                    try {
                        try {
                            if (block != Blocks.field_150350_a || block2 != Blocks.field_150324_C) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca.a(runtimeException);
                        }
                        if (n != -1) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca.a(runtimeException);
                    }
                    n = j;
                    continue;
                }
                double d2 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72450_a, vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72448_b, vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72449_c);
                double d3 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72450_a, vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72448_b, vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72449_c);
                if (!(d3 < d2)) continue;
                n = j;
            }
        } while (n == -1);
        blockPos = vec3d.func_178787_e(vec3dArrayArray[n][0]);
        return new Object[]{blockPos, nArray[n]};
    }

    void z() {
        try {
            if (this.func_70660_b(c0.b) == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        this.func_184596_c(c0.b);
        this.g(entityPlayer.getPersistentID());
        float f2 = (float)(Math.atan2(this.field_70161_v - entityPlayer.field_70161_v, this.field_70165_t - entityPlayer.field_70165_t) * 57.29577951308232);
        this.b(f2);
        this.a(this.func_174791_d());
        this.D.func_187227_b(z, (Object)true);
        this.b(bj_0.DASH);
        this.ao = 16;
        this.func_189654_d(true);
        this.field_70145_X = true;
        at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
        this.field_70714_bg.func_85156_a((EntityAIBase)this.m);
        this.field_70714_bg.func_85156_a((EntityAIBase)this.u);
    }

    void f() {
        try {
            if (--this.ao != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                this.j();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                this.j();
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        Vec3d vec3d = b1.a(new Vec3d(0.0, 0.0, -0.5), entityPlayer.field_70177_z);
        Vec3d vec3d2 = vec3d.func_178787_e(entityPlayer.func_174791_d());
        this.a(vec3d2);
        this.b(entityPlayer.field_70177_z);
        this.b(bj_0.HUG);
        this.ae = 150;
    }

    void j() {
        this.D.func_187227_b(z, (Object)false);
        this.b(bj_0.NULL);
        this.g(null);
        this.field_70145_X = false;
        this.func_189654_d(false);
        this.ak = false;
        this.ae = -1;
        this.ao = -1;
        this.af = -1;
        this.U = null;
    }

    protected boolean func_184645_a(EntityPlayer entityPlayer, EnumHand enumHand) {
        try {
            if (ca.a(entityPlayer) != null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.r() != null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                this.a(entityPlayer, false);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        return true;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            if (bj_02 != bj_0.COWGIRLFAST && bj_02 != bj_0.COWGIRLSLOW) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca.a(runtimeException);
                        }
                        return bj_0.COWGIRLCUM;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.MISSIONARY_FAST && bj_02 != bj_0.MISSIONARY_SLOW) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca.a(runtimeException);
                    }
                    return bj_0.MISSIONARY_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw ca.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.CARRY_SLOW && bj_02 != bj_0.CARRY_FAST) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw ca.a(runtimeException);
                }
                return bj_0.CARRY_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw ca.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.COWGIRLSLOW) {
                return bj_0.COWGIRLFAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.MISSIONARY_SLOW) {
                return bj_0.MISSIONARY_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.CARRY_SLOW) {
                return bj_0.CARRY_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca.a(runtimeException);
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[SWITCH]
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
            throw ca.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 35[SWITCH]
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

