/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundEvent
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
import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.ap_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.c0;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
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
 * Renamed from com.schnurritv.sexmod.cK
 */
public class ck_0
extends bs
implements aK,
ap_0 {
    public boolean X = false;
    public boolean W = false;
    public boolean Y = false;
    public static final DataParameter<Boolean> V = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(118);
    int Z = 0;
    int U = 0;
    int ab = 0;
    boolean aa = false;

    public ck_0(World world) {
        super(world);
        this.func_70105_a(0.49f, 1.95f);
        this.M = 140;
        this.R = 50;
        this.I = 140;
        this.O = new Vec3d(0.0, -0.029999997854232782, -0.2);
    }

    public static ck_0 a(World world) {
        ck_0 ck_02 = new ck_0(world);
        ck_02.F = true;
        return ck_02;
    }

    @Override
    public String P() {
        return "Jenny";
    }

    @Override
    public float s() {
        return -0.2f;
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.D.func_187214_a(V, (Object)false);
    }

    @Override
    public void d() {
        this.c("Alright, this is my new Home~");
        this.a(az_0.GIRLS_JENNY_HAPPYOH[1]);
    }

    public float func_70047_e() {
        return 1.64f;
    }

    protected SoundEvent func_184615_bR() {
        return az_0.a(az_0.GIRLS_JENNY_SIGH);
    }

    protected SoundEvent func_184601_bQ(DamageSource damageSource) {
        return null;
    }

    @Override
    public void func_70619_bc() {
        block26: {
            EntityPlayerMP entityPlayerMP;
            block28: {
                block29: {
                    block23: {
                        block25: {
                            block22: {
                                super.func_70619_bc();
                                EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 15.0);
                                try {
                                    try {
                                        if (!this.Y || entityPlayer == null) break block22;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ck_0.a(runtimeException);
                                    }
                                    if (!(entityPlayer.func_174791_d().func_72438_d(this.func_174791_d()) < 0.5)) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ck_0.a(runtimeException);
                                }
                                this.Y = false;
                                this.D.func_187227_b(C, (Object)this.field_70170_p.func_72890_a((Entity)this, 15.0).getPersistentID().toString());
                                entityPlayerMP = this.func_184102_h().func_184103_al().func_177451_a(this.r());
                                this.D.func_187227_b(C, (Object)entityPlayerMP.getPersistentID().toString());
                                entityPlayerMP.func_70634_a(this.func_174791_d().field_72450_a, this.func_174791_d().field_72448_b, this.func_174791_d().field_72449_c);
                                this.a(entityPlayerMP, false);
                                entityPlayerMP.func_191958_b(0.0f, 0.0f, 0.0f, 0.0f);
                                this.a(0.0, 0.0, 0.4, 0.0f, 60.0f);
                                this.E = null;
                                this.b(bj_0.DOGGYSTART);
                                at_0.a.sendTo((IMessage)new a5(false), entityPlayerMP);
                            }
                            try {
                                block24: {
                                    try {
                                        try {
                                            if (!this.X) break block23;
                                            if (this.func_174791_d().func_72438_d(this.o()) < 0.6) break block24;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ck_0.a(runtimeException);
                                        }
                                        if (this.U <= 200) break block25;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ck_0.a(runtimeException);
                                    }
                                }
                                this.X = false;
                                this.D.func_187227_b(z, (Object)true);
                                this.U = 0;
                                this.field_70145_X = true;
                                this.func_189654_d(true);
                                this.field_70159_w = 0.0;
                                this.field_70181_x = 0.0;
                                this.field_70179_y = 0.0;
                                this.b(bj_0.STARTDOGGY);
                                break block23;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ck_0.a(runtimeException);
                            }
                        }
                        try {
                            try {
                                ++this.U;
                                if (this.U != 60 && this.U != 120) break block23;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ck_0.a(runtimeException);
                            }
                            this.func_70661_as().func_75499_g();
                            this.func_70661_as().func_75492_a(this.o().field_72450_a, this.o().field_72448_b, this.o().field_72449_c, 0.35);
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                    }
                    try {
                        try {
                            block27: {
                                try {
                                    try {
                                        if (!this.W) break block26;
                                        ++this.Z;
                                        if (this.func_174791_d().equals((Object)f)) break block27;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ck_0.a(runtimeException);
                                    }
                                    if (this.Z <= 40) break block28;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ck_0.a(runtimeException);
                                }
                            }
                            this.W = false;
                            this.Z = 0;
                            this.b(this.field_70170_p.func_73046_m().func_184103_al().func_177451_a((UUID)this.r()).field_70177_z + 180.0f);
                            this.D.func_187227_b(z, (Object)true);
                            this.func_70661_as().func_75499_g();
                            if (!((Boolean)this.D.func_187225_a(V)).booleanValue()) break block29;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                        this.t();
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                }
                this.b(bj_0.PAYMENT);
                break block26;
            }
            this.field_70177_z = this.d().floatValue();
            this.a(this.B());
            this.func_189654_d(false);
            entityPlayerMP = b1.a(this.func_174791_d(), this.o(), 40 - this.Z);
            this.func_70107_b(entityPlayerMP.field_72450_a, entityPlayerMP.field_72448_b, entityPlayerMP.field_72449_c);
        }
    }

    public boolean func_184645_a(EntityPlayer entityPlayer, EnumHand enumHand) {
        block7: {
            try {
                if (super.func_184645_a(entityPlayer, enumHand)) {
                    return true;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
            try {
                try {
                    if (!this.field_70170_p.field_72995_K || this.b(entityPlayer)) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
                this.c(I18n.func_135052_a((String)"jenny.dialogue.busy", (Object[])new Object[0]));
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
        }
        return true;
    }

    public void func_70071_h_() {
        try {
            super.func_70071_h_();
            if (!this.field_70170_p.field_72995_K) {
                this.D.func_187227_b(V, (Object)this.func_70644_a(c0.b));
            }
        }
        catch (RuntimeException runtimeException) {
            throw ck_0.a(runtimeException);
        }
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        block13: {
            ItemStack itemStack;
            ItemStack[] itemStackArray;
            String[] stringArray;
            ck_0 ck_02;
            EntityPlayer entityPlayer2;
            String string;
            String[] stringArray2;
            block16: {
                block15: {
                    try {
                        try {
                            block14: {
                                try {
                                    try {
                                        if (this.r() != null) break block13;
                                        if (!this.O()) break block14;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ck_0.a(runtimeException);
                                    }
                                    if (!((String)this.D.func_187225_a(h)).equals(Minecraft.func_71410_x().field_71439_g.getPersistentID().toString())) break block13;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ck_0.a(runtimeException);
                                }
                            }
                            String[] stringArray3 = new String[4];
                            stringArray3[0] = "action.names.blowjob";
                            stringArray3[1] = "action.names.boobjob";
                            stringArray3[2] = "action.names.doggy";
                            String[] stringArray4 = stringArray3;
                            stringArray2 = stringArray3;
                            int n = 3;
                            if ((Integer)this.D.func_187225_a(t) != 1) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                        string = "action.names.strip";
                        break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                }
                string = "action.names.dressup";
            }
            stringArray4[n] = string;
            String[] stringArray5 = stringArray2;
            try {
                if (((Boolean)this.D.func_187225_a(V)).booleanValue()) {
                    ck_0.a(entityPlayer, this, stringArray5, true);
                    return true;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
            try {
                entityPlayer2 = entityPlayer;
                ck_02 = this;
                stringArray = stringArray5;
                ItemStack[] itemStackArray2 = new ItemStack[4];
                itemStackArray2[0] = new ItemStack(Items.field_151166_bC, 3);
                itemStackArray2[1] = new ItemStack(Items.field_151079_bi, 2);
                itemStackArray2[2] = new ItemStack(Items.field_151045_i, 2);
                ItemStack[] itemStackArray3 = itemStackArray2;
                itemStackArray = itemStackArray2;
                int n = 3;
                itemStack = (Integer)this.D.func_187225_a(t) == 1 ? new ItemStack(Items.field_151043_k, 1) : new ItemStack(Items.field_190931_a, 0);
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
            itemStackArray3[n] = itemStack;
            ck_0.a(entityPlayer2, ck_02, stringArray, itemStackArray, true);
            return true;
        }
        return false;
    }

    @Override
    public void a(String string, UUID uUID) {
        block12: {
            block15: {
                block14: {
                    block13: {
                        block11: {
                            try {
                                super.a(string, uUID);
                                if (!"action.names.blowjob".equals(string)) break block11;
                                this.a("animationFollowUp", "blowjob");
                                this.a(true, uUID);
                                break block12;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ck_0.a(runtimeException);
                            }
                        }
                        try {
                            if (!"action.names.boobjob".equals(string)) break block13;
                            this.a("animationFollowUp", "boobjob");
                            this.a(true, uUID);
                            break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                    }
                    try {
                        if (!"action.names.doggy".equals(string)) break block14;
                        this.a("animationFollowUp", "doggy");
                        this.a(true, uUID);
                        break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                }
                try {
                    if (!"action.names.strip".equals(string)) break block15;
                    this.a("animationFollowUp", "strip");
                    this.a(true, uUID);
                    break block12;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
            }
            try {
                if ("action.names.dressup".equals(string)) {
                    this.b(bj_0.STRIP);
                }
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
        }
    }

    protected void a(boolean bl2, UUID uUID) {
        super.a(bl2, true, uUID);
        bE.a(false);
    }

    @Override
    public void a() {
        block9: {
            BlockPos blockPos;
            block8: {
                blockPos = this.a(this.func_180425_c());
                try {
                    if (blockPos != null) break block8;
                    this.a(az_0.GIRLS_JENNY_HMPH[2]);
                    this.c(I18n.func_135052_a((String)"jenny.dialogue.nobedinsight", (Object[])new Object[0]));
                    break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
            }
            this.field_70714_bg.func_85156_a((EntityAIBase)this.m);
            this.field_70714_bg.func_85156_a((EntityAIBase)this.u);
            Vec3d vec3d = new Vec3d((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
            int[] nArray = new int[]{0, 180, -90, 90};
            Vec3d[][] vec3dArrayArray = new Vec3d[][]{{new Vec3d(0.5, 0.0, -0.5), new Vec3d(0.0, 0.0, -1.0)}, {new Vec3d(0.5, 0.0, 1.5), new Vec3d(0.0, 0.0, 1.0)}, {new Vec3d(-0.5, 0.0, 0.5), new Vec3d(-1.0, 0.0, 0.0)}, {new Vec3d(1.5, 0.0, 0.5), new Vec3d(1.0, 0.0, 0.0)}};
            int n = -1;
            for (int j = 0; j < vec3dArrayArray.length; ++j) {
                block10: {
                    Vec3d vec3d2 = vec3d.func_178787_e(vec3dArrayArray[j][1]);
                    try {
                        if (this.field_70170_p.func_180495_p(new BlockPos(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c)).func_177230_c() != Blocks.field_150350_a) continue;
                        if (n != -1) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                    n = j;
                    continue;
                }
                double d2 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72450_a, vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72448_b, vec3d.func_178787_e((Vec3d)vec3dArrayArray[n][0]).field_72449_c);
                double d3 = this.func_180425_c().func_177954_c(vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72450_a, vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72448_b, vec3d.func_178787_e((Vec3d)vec3dArrayArray[j][0]).field_72449_c);
                if (!(d3 < d2)) continue;
                n = j;
            }
            try {
                if (n == -1) {
                    this.a(az_0.GIRLS_JENNY_HMPH[2]);
                    this.c(I18n.func_135052_a((String)"jenny.dialogue.bedobscured", (Object[])new Object[0]));
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
            Vec3d vec3d3 = vec3d.func_178787_e(vec3dArrayArray[n][0]);
            this.a(false);
            this.b((float)nArray[n]);
            this.a(new Vec3d(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c));
            this.y = this.d().floatValue();
            this.func_70661_as().func_75499_g();
            this.func_70661_as().func_75492_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, 0.35);
            this.X = true;
            this.U = 0;
        }
    }

    @Override
    public void b(bj_0 bj_02) {
        block34: {
            bj_0 bj_03;
            block32: {
                block30: {
                    block28: {
                        bj_03 = this.D();
                        try {
                            block29: {
                                try {
                                    try {
                                        if (bj_03 != bj_0.DOGGYCUM) break block28;
                                        if (bj_02 == bj_0.DOGGYSLOW) break block29;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ck_0.a(runtimeException);
                                    }
                                    if (bj_02 != bj_0.DOGGYFAST) break block28;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ck_0.a(runtimeException);
                                }
                            }
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                    }
                    try {
                        block31: {
                            try {
                                try {
                                    if (bj_03 != bj_0.CUMBLOWJOB) break block30;
                                    if (bj_02 == bj_0.THRUSTBLOWJOB) break block31;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ck_0.a(runtimeException);
                                }
                                if (bj_02 != bj_0.SUCKBLOWJOB) break block30;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ck_0.a(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                }
                try {
                    block33: {
                        try {
                            try {
                                if (bj_03 != bj_0.PAIZURI_CUM) break block32;
                                if (bj_02 == bj_0.PAIZURI_SLOW) break block33;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ck_0.a(runtimeException);
                            }
                            if (bj_02 != bj_0.PAIZURI_FAST) break block32;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ck_0.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
            }
            try {
                try {
                    super.b(bj_02);
                    if (bj_03 == bj_0.STARTBLOWJOB || bj_03 == bj_0.PAIZURI_START) break block34;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ck_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ck_0.a(runtimeException);
        }
        Vec3d vec3d = b1.a(new Vec3d(0.0, 0.0, 0.2), this.d().floatValue() + 180.0f);
        entityPlayer.func_70634_a(entityPlayer.field_70165_t + vec3d.field_72450_a, entityPlayer.field_70163_u, entityPlayer.field_70161_v + vec3d.field_72449_c);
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
                            throw ck_0.a(runtimeException);
                        }
                        this.a(0.0, 0.0, 0.0, 0.0f, 70.0f);
                        return bj_0.CUMBLOWJOB;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.DOGGYSLOW && bj_02 != bj_0.DOGGYFAST) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ck_0.a(runtimeException);
                    }
                    return bj_0.DOGGYCUM;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.PAIZURI_FAST && bj_02 != bj_0.PAIZURI_SLOW) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw ck_0.a(runtimeException);
                }
                return bj_0.PAIZURI_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw ck_0.a(runtimeException);
            }
        }
        return null;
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
    public void b() {
        this.W = true;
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
    protected void t() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[SWITCH]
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
            throw ck_0.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 42[SWITCH]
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

