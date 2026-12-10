/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.k_0;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class cj
extends bg {
    public static final DataParameter<String> an = EntityDataManager.func_187226_a(cj.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(119);
    public static final DataParameter<BlockPos> aq = EntityDataManager.func_187226_a(cj.class, (DataSerializer)DataSerializers.field_187200_j).func_187156_b().func_187161_a(120);
    public static final DataParameter<String> ao = EntityDataManager.func_187226_a(cj.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(121);
    boolean ap = true;
    String al = null;
    String ar = null;
    BlockPos am = null;

    protected cj(World world) {
        super(world);
    }

    protected cj(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    protected void func_70088_a() {
        block4: {
            try {
                try {
                    super.func_70088_a();
                    if (!this.field_70170_p.field_72995_K || !(this.field_70170_p instanceof b)) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw cj.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cj.a(runtimeException);
            }
        }
        this.D.func_187214_a(ao, (Object)this.a(new StringBuilder()));
    }

    protected abstract String a(StringBuilder var1);

    public static String[] a(bi bi2) {
        return ((String)bi2.func_184212_Q().func_187225_a(ao)).split("-");
    }

    @Override
    public void func_70071_h_() {
        try {
            super.func_70071_h_();
            this.a();
            if (!this.ap) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cj.a(runtimeException);
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                this.b();
                this.ap = true;
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cj.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.w();
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cj.a(runtimeException);
        }
        String string = entityPlayer.getEntityData().func_74779_i("sexmod:GirlSpecific" + (Object)((Object)k_0.a((Entity)this)));
        try {
            this.ap = false;
            if (!"".equals(string)) {
                this.c(cj.e(string));
            }
        }
        catch (RuntimeException runtimeException) {
            throw cj.a(runtimeException);
        }
    }

    void a() {
        BlockPos blockPos;
        String string;
        String string2;
        block13: {
            try {
                if (!this.field_70170_p.field_72995_K) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw cj.a(runtimeException);
            }
            string2 = (String)this.D.func_187225_a(an);
            string = (String)this.D.func_187225_a(ao);
            blockPos = (BlockPos)this.D.func_187225_a(aq);
            try {
                if (this.al == null) {
                    this.al = string2;
                    this.ar = string;
                    this.am = blockPos;
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw cj.a(runtimeException);
            }
            try {
                block12: {
                    try {
                        try {
                            if (!this.ar.equals(string) || !this.al.equals(string2)) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cj.a(runtimeException);
                        }
                        if (this.am.equals((Object)blockPos)) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cj.a(runtimeException);
                    }
                }
                this.b();
            }
            catch (RuntimeException runtimeException) {
                throw cj.a(runtimeException);
            }
        }
        this.al = string2;
        this.ar = string;
        this.am = blockPos;
    }

    protected abstract void b();

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

