/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Vector4d
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aK;
import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.ap_0;
import com.schnurritv.sexmod.ax_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.ba_0;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import java.util.UUID;
import javax.vecmath.Vector4d;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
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
public class bH
extends bs
implements aK,
ap_0 {
    static final int ac = 3;
    public boolean U = false;
    int ab = 0;
    boolean W = false;
    int Y = 0;
    boolean X = true;
    int ad = -1;
    boolean ae = false;
    final int[] aa = new int[]{0, 180, -90, 90};
    final Vec3d[][] V = new Vec3d[][]{{new Vec3d(0.5, 0.0, -0.5), new Vec3d(0.0, 0.0, -1.0)}, {new Vec3d(0.5, 0.0, 1.5), new Vec3d(0.0, 0.0, 1.0)}, {new Vec3d(-0.5, 0.0, 0.5), new Vec3d(-1.0, 0.0, 0.0)}, {new Vec3d(1.5, 0.0, 0.5), new Vec3d(1.0, 0.0, 0.0)}};
    int Z = 1;

    public bH(World world) {
        super(world);
        this.func_70105_a(0.49f, 1.65f);
        this.M = 140;
        this.R = 50;
        this.I = 140;
        this.O = new Vec3d(0.0, -0.029999997854232782, -0.2);
    }

    @Override
    public String P() {
        return "Bia";
    }

    @Override
    public float s() {
        return -0.2f;
    }

    @Override
    public void d() {
        this.c("I am living here now nya~");
        this.a(az_0.GIRLS_BIA_BREATH, new int[0]);
    }

    @Override
    public void b() {
        this.U = true;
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
                            catch (NullPointerException nullPointerException) {
                                throw bH.a(nullPointerException);
                            }
                            if (bj_02 != bj_0.ANAL_SLOW) break block12;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                    }
                    return;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
            }
            try {
                block15: {
                    try {
                        try {
                            if (this.D() != bj_0.PRONE_DOGGY_CUM) break block14;
                            if (bj_02 == bj_0.PRONE_DOGGY_HARD) break block15;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                        if (bj_02 != bj_0.PRONE_DOGGY_SOFT) break block14;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                }
                return;
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        super.b(bj_02);
    }

    @Override
    protected ResourceLocation func_184647_J() {
        return ax_0.d;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void func_70619_bc() {
        block25: {
            block27: {
                block28: {
                    block23: {
                        block24: {
                            block29: {
                                try {
                                    super.func_70619_bc();
                                    if (this.X) {
                                        this.func_189654_d(false);
                                        this.field_70145_X = false;
                                        this.X = false;
                                    }
                                }
                                catch (NullPointerException v0) {
                                    throw bH.a(v0);
                                }
                                if (!this.U) break block23;
                                ++this.ab;
                                if (this.func_174791_d().equals((Object)this.o())) ** GOTO lbl24
                                break block29;
                                catch (NullPointerException v1) {
                                    throw bH.a(v1);
                                }
                            }
                            try {
                                block30: {
                                    if (this.ab <= 40) break block24;
                                    break block30;
                                    catch (NullPointerException v2) {
                                        throw bH.a(v2);
                                    }
                                }
                                this.U = false;
                                this.ab = 0;
                                this.b(this.field_70170_p.func_73046_m().func_184103_al().func_177451_a((UUID)this.r()).field_70177_z + 180.0f);
                                this.D.func_187227_b(bH.z, (Object)true);
                                this.func_70661_as().func_75499_g();
                                this.t();
                                break block23;
                            }
                            catch (NullPointerException v3) {
                                throw bH.a(v3);
                            }
                        }
                        this.field_70177_z = this.d().floatValue();
                        try {
                            bH.f.equals(null);
                        }
                        catch (NullPointerException var1_1) {
                            this.a(this.B());
                        }
                        this.func_189654_d(false);
                        var1_2 = b1.a(this.func_174791_d(), this.o(), 40 - this.ab);
                        this.func_70107_b(var1_2.field_72450_a, var1_2.field_72448_b, var1_2.field_72449_c);
                    }
                    try {
                        try {
                            block26: {
                                try {
                                    try {
                                        if (!this.W) break block25;
                                        if (this.func_174791_d().func_72438_d(this.o()) < 0.6) break block26;
                                    }
                                    catch (NullPointerException v4) {
                                        throw bH.a(v4);
                                    }
                                    if (this.Y <= 200) break block27;
                                }
                                catch (NullPointerException v5) {
                                    throw bH.a(v5);
                                }
                            }
                            this.W = false;
                            this.D.func_187227_b(bH.z, (Object)true);
                            this.Y = 0;
                            this.field_70145_X = true;
                            this.func_189654_d(true);
                            this.field_70159_w = 0.0;
                            this.field_70181_x = 0.0;
                            this.field_70179_y = 0.0;
                            if (!"anal".equals(this.D.func_187225_a(bH.n))) break block28;
                        }
                        catch (NullPointerException v6) {
                            throw bH.a(v6);
                        }
                        this.b(bj_0.ANAL_PREPARE);
                        this.d(0);
                        break block25;
                    }
                    catch (NullPointerException v7) {
                        throw bH.a(v7);
                    }
                }
                this.b(bj_0.SITDOWN);
                break block25;
            }
            try {
                try {
                    ++this.Y;
                    if (this.Y != 60 && this.Y != 120) break block25;
                }
                catch (NullPointerException v8) {
                    throw bH.a(v8);
                }
                this.func_70661_as().func_75499_g();
                this.func_70661_as().func_75492_a(this.o().field_72450_a, this.o().field_72448_b, this.o().field_72449_c, 0.35);
            }
            catch (NullPointerException v9) {
                throw bH.a(v9);
            }
        }
    }

    public boolean func_184645_a(EntityPlayer entityPlayer, EnumHand enumHand) {
        block12: {
            boolean bl2;
            try {
                if (super.func_184645_a(entityPlayer, enumHand)) {
                    return true;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
            ItemStack itemStack = entityPlayer.func_184586_b(enumHand);
            try {
                bl2 = itemStack.func_77973_b() == Items.field_151057_cb;
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
            boolean bl3 = bl2;
            try {
                if (bl3) {
                    itemStack.func_111282_a(entityPlayer, (EntityLivingBase)this, enumHand);
                    return true;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
            try {
                try {
                    if (!this.field_70170_p.field_72995_K || this.b(entityPlayer)) break block12;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                this.c(I18n.func_135052_a((String)"bia.dialogue.busy", (Object[])new Object[0]));
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        return true;
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        block8: {
            String string;
            String[] stringArray;
            block11: {
                block10: {
                    try {
                        try {
                            block9: {
                                try {
                                    try {
                                        if (this.r() != null) break block8;
                                        if (!this.O()) break block9;
                                    }
                                    catch (NullPointerException nullPointerException) {
                                        throw bH.a(nullPointerException);
                                    }
                                    if (!((String)this.D.func_187225_a(h)).equals(Minecraft.func_71410_x().field_71439_g.getPersistentID().toString())) break block8;
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw bH.a(nullPointerException);
                                }
                            }
                            String[] stringArray2 = new String[3];
                            String[] stringArray3 = stringArray2;
                            stringArray = stringArray2;
                            int n = 0;
                            if ((Integer)this.D.func_187225_a(t) != 1) break block10;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                        string = "action.names.strip";
                        break block11;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                }
                string = "action.names.dressup";
            }
            stringArray3[n] = string;
            stringArray[1] = "action.names.talk";
            stringArray[2] = "action.names.headpat";
            String[] stringArray4 = stringArray;
            bH.a(entityPlayer, this, stringArray4, true);
            return true;
        }
        return false;
    }

    void a(EntityPlayer entityPlayer) {
        bH.a(entityPlayer, this, new String[]{"action.names.anal", "doggy"}, false);
    }

    @Override
    public void y() {
        block4: {
            try {
                try {
                    if (!this.j() || this.ae) break block4;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                this.x();
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        this.ae = false;
    }

    public void func_70071_h_() {
        block8: {
            try {
                try {
                    try {
                        try {
                            super.func_70071_h_();
                            if (!this.field_70170_p.field_72995_K || !this.f()) break block8;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                        if (this.D() != bj_0.PRONE_DOGGY_INTRO) break block8;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                    if (ba_0.a()) break block8;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                aT.c();
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        this.f();
    }

    @Override
    protected void g() {
        super.g();
        this.ad = -1;
    }

    void f() {
        float f2;
        EntityPlayer entityPlayer;
        block27: {
            block29: {
                block28: {
                    bj_0 bj_02;
                    block24: {
                        block26: {
                            block25: {
                                block23: {
                                    bj_02 = this.D();
                                    try {
                                        try {
                                            if (bj_02 == bj_0.ANAL_WAIT || bj_02 == bj_0.SITDOWNIDLE) break block23;
                                        }
                                        catch (NullPointerException nullPointerException) {
                                            throw bH.a(nullPointerException);
                                        }
                                        return;
                                    }
                                    catch (NullPointerException nullPointerException) {
                                        throw bH.a(nullPointerException);
                                    }
                                }
                                entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0);
                                try {
                                    if (entityPlayer == null) {
                                        return;
                                    }
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw bH.a(nullPointerException);
                                }
                                try {
                                    if (entityPlayer.func_70032_d((Entity)this) > 1.0f) {
                                        return;
                                    }
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw bH.a(nullPointerException);
                                }
                                try {
                                    try {
                                        if (this.ad != -1) break block24;
                                        if (!this.field_70170_p.field_72995_K) break block25;
                                    }
                                    catch (NullPointerException nullPointerException) {
                                        throw bH.a(nullPointerException);
                                    }
                                    ba_0.b();
                                    bE.a(false);
                                    break block26;
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw bH.a(nullPointerException);
                                }
                            }
                            this.g(entityPlayer.getPersistentID());
                        }
                        this.ad = x;
                        return;
                    }
                    try {
                        if (--this.ad > 0) {
                            return;
                        }
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                    try {
                        this.ad = -1;
                        entityPlayer.field_70145_X = true;
                        entityPlayer.func_189654_d(true);
                        if (bj_02 != bj_0.ANAL_WAIT) break block27;
                        if (this.field_70170_p.field_72995_K) break block28;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                    this.b(bj_0.ANAL_START);
                    Vec3d vec3d = this.o().func_178787_e(b1.a(-0.3, -1.0, -0.5, this.d().floatValue()));
                    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
                    break block29;
                }
                try {
                    if (this.f()) {
                        aT.c();
                    }
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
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
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        int n = this.Z;
        try {
            do {
                this.Z = this.func_70681_au().nextInt(3) + 1;
            } while (n == this.Z);
            return;
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
    }

    @Override
    public void w() {
        this.m = new EntityAIWanderAvoidWater((EntityCreature)this, 0.35);
        this.u = new a_((EntityLiving)this, EntityPlayer.class, 3.0f, 1.0f);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.u);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.m);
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

    public void func_70645_a(DamageSource damageSource) {
        try {
            super.func_70645_a(damageSource);
            if (this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        EntityItem entityItem = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack(Blocks.field_150325_L, this.func_70681_au().nextInt(4), 12));
        this.field_70170_p.func_72838_d((Entity)entityItem);
    }

    void a(UUID uUID) {
        this.a(true, true, uUID);
        bE.a(false);
    }

    Vector4d b() {
        BlockPos blockPos;
        block15: {
            blockPos = null;
            int n = 0;
            while (!this.a(blockPos)) {
                blockPos = this.a(this.func_180425_c(), n);
                if (++n != 50) continue;
            }
            try {
                try {
                    if (blockPos != null && n != 50) break block15;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                this.a(az_0.GIRLS_BIA_BREATH[2]);
                this.c(I18n.func_135052_a((String)"jenny.dialogue.nobedinsight", (Object[])new Object[0]));
                return null;
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        this.field_70714_bg.func_85156_a((EntityAIBase)this.m);
        this.field_70714_bg.func_85156_a((EntityAIBase)this.u);
        Vec3d vec3d = new Vec3d((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
        int n = -1;
        for (int j = 0; j < this.V.length; ++j) {
            Vec3d vec3d2 = vec3d.func_178787_e(this.V[j][1]);
            Vec3d vec3d3 = vec3d.func_178788_d(this.V[j][1]);
            Block block = this.field_70170_p.func_180495_p(new BlockPos(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c)).func_177230_c();
            try {
                try {
                    if (block != Blocks.field_150350_a || !b1.a(this.field_70170_p, new BlockPos(vec3d3))) {
                        continue;
                    }
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
            if (n == -1) {
                n = j;
                continue;
            }
            double d2 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72450_a, vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72448_b, vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72449_c);
            double d3 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72450_a, vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72448_b, vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72449_c);
            if (!(d3 < d2)) continue;
            n = j;
        }
        try {
            if (n == -1) {
                this.a(az_0.GIRLS_BIA_BREATH[2]);
                this.c(I18n.func_135052_a((String)"jenny.dialogue.nobedinsight", (Object[])new Object[0]));
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        Vec3d vec3d4 = vec3d.func_178787_e(this.V[n][0]);
        return new Vector4d(vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c, (double)this.aa[n]);
    }

    boolean a(BlockPos blockPos) {
        block22: {
            block21: {
                block20: {
                    block19: {
                        try {
                            if (blockPos == null) {
                                return false;
                            }
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                        try {
                            try {
                                if (!b1.a(this.field_70170_p, blockPos.func_177978_c()) || !this.field_70170_p.func_175623_d(blockPos.func_177968_d())) break block19;
                            }
                            catch (NullPointerException nullPointerException) {
                                throw bH.a(nullPointerException);
                            }
                            return true;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                    }
                    try {
                        try {
                            if (!b1.a(this.field_70170_p, blockPos.func_177974_f()) || !this.field_70170_p.func_175623_d(blockPos.func_177976_e())) break block20;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw bH.a(nullPointerException);
                        }
                        return true;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                }
                try {
                    try {
                        if (!b1.a(this.field_70170_p, blockPos.func_177968_d()) || !this.field_70170_p.func_175623_d(blockPos.func_177978_c())) break block21;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                    return true;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
            }
            try {
                try {
                    if (!b1.a(this.field_70170_p, blockPos.func_177976_e()) || !this.field_70170_p.func_175623_d(blockPos.func_177974_f())) break block22;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                return true;
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        return false;
    }

    Vector4d a() {
        BlockPos blockPos = this.a(this.func_180425_c());
        try {
            if (blockPos == null) {
                this.a(az_0.GIRLS_BIA_BREATH[2]);
                this.c(I18n.func_135052_a((String)"jenny.dialogue.nobedinsight", (Object[])new Object[0]));
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        this.field_70714_bg.func_85156_a((EntityAIBase)this.m);
        this.field_70714_bg.func_85156_a((EntityAIBase)this.u);
        Vec3d vec3d = new Vec3d((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
        int n = -1;
        for (int j = 0; j < this.V.length; ++j) {
            block9: {
                Vec3d vec3d2 = vec3d.func_178787_e(this.V[j][1]);
                try {
                    if (this.field_70170_p.func_180495_p(new BlockPos(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c)).func_177230_c() != Blocks.field_150350_a) continue;
                    if (n != -1) break block9;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                n = j;
                continue;
            }
            double d2 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72450_a, vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72448_b, vec3d.func_178787_e((Vec3d)this.V[n][0]).field_72449_c);
            double d3 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72450_a, vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72448_b, vec3d.func_178787_e((Vec3d)this.V[j][0]).field_72449_c);
            if (!(d3 < d2)) continue;
            n = j;
        }
        try {
            if (n == -1) {
                this.a(az_0.GIRLS_BIA_BREATH[2]);
                this.c(I18n.func_135052_a((String)"jenny.dialogue.bedobscured", (Object[])new Object[0]));
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        Vec3d vec3d3 = vec3d.func_178787_e(this.V[n][0]);
        return new Vector4d(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, (double)this.aa[n]);
    }

    @Override
    public void a() {
        Vector4d vector4d;
        String string = (String)this.D.func_187225_a(n);
        try {
            vector4d = string.equals("anal") ? this.a() : this.b();
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        Vector4d vector4d2 = vector4d;
        try {
            if (vector4d2 == null) {
                return;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        Vec3d vec3d = new Vec3d(vector4d2.getX(), vector4d2.getY(), vector4d2.getZ());
        this.b((float)vector4d2.getW());
        this.a(vec3d);
        this.y = this.d().floatValue();
        this.func_70661_as().func_75499_g();
        this.func_70661_as().func_75492_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 0.35);
        this.W = true;
        this.Y = 0;
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.ANAL_SLOW) {
                return bj_0.ANAL_FAST;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
        }
        try {
            if (bj_02 == bj_0.PRONE_DOGGY_INTRO) {
                return bj_0.PRONE_DOGGY_INSERT;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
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
                    catch (NullPointerException nullPointerException) {
                        throw bH.a(nullPointerException);
                    }
                    return bj_0.ANAL_CUM;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.PRONE_DOGGY_SOFT && bj_02 != bj_0.PRONE_DOGGY_HARD) break block9;
                }
                catch (NullPointerException nullPointerException) {
                    throw bH.a(nullPointerException);
                }
                return bj_0.PRONE_DOGGY_CUM;
            }
            catch (NullPointerException nullPointerException) {
                throw bH.a(nullPointerException);
            }
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void t() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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
    public float F() {
        return 35.0f;
    }

    @Override
    public float i() {
        return 140.0f;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 10[SWITCH]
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
        catch (NullPointerException nullPointerException) {
            throw bH.a(nullPointerException);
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
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    private static NullPointerException a(NullPointerException nullPointerException) {
        return nullPointerException;
    }
}

