/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.f;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class cC
extends bi {
    public static final DataParameter<String> G = EntityDataManager.func_187226_a(cC.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(119);
    public static final DataParameter<BlockPos> H = EntityDataManager.func_187226_a(cC.class, (DataSerializer)DataSerializers.field_187200_j).func_187156_b().func_187161_a(120);
    public static final DataParameter<String> K = EntityDataManager.func_187226_a(cC.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(121);
    String L = null;
    String J = null;
    BlockPos I = null;

    protected cC(World world) {
        super(world);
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
                    throw cC.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cC.a(runtimeException);
            }
        }
        this.D.func_187214_a(K, (Object)this.a(new StringBuilder()));
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        this.a();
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
                throw cC.a(runtimeException);
            }
            string2 = (String)this.D.func_187225_a(G);
            string = (String)this.D.func_187225_a(K);
            blockPos = (BlockPos)this.D.func_187225_a(H);
            try {
                if (this.L == null) {
                    this.L = string2;
                    this.J = string;
                    this.I = blockPos;
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw cC.a(runtimeException);
            }
            try {
                block12: {
                    try {
                        try {
                            if (!this.J.equals(string) || !this.L.equals(string2)) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cC.a(runtimeException);
                        }
                        if (this.I.equals((Object)blockPos)) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cC.a(runtimeException);
                    }
                }
                this.d();
            }
            catch (RuntimeException runtimeException) {
                throw cC.a(runtimeException);
            }
        }
        this.L = string2;
        this.J = string;
        this.I = blockPos;
    }

    protected abstract void d();

    protected abstract String a(StringBuilder var1);

    public static void c(StringBuilder stringBuilder, int n) {
        try {
            if (n < 10) {
                stringBuilder.append(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cC.a(runtimeException);
        }
        stringBuilder.append(n);
        stringBuilder.append("-");
    }

    public static void b(StringBuilder stringBuilder, int n) {
        int n2 = com.schnurritv.sexmod.f.a.nextInt(n + 1);
        try {
            if (n2 < 10) {
                stringBuilder.append(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cC.a(runtimeException);
        }
        stringBuilder.append(n2);
        stringBuilder.append("-");
    }

    public static void b(StringBuilder stringBuilder) {
        double d2 = com.schnurritv.sexmod.f.a.nextDouble();
        double d3 = Math.pow(Math.E, -Math.pow(-2.5 + 5.0 * d2, 2.0));
        String string = String.format("%.2f", d3);
        String[] stringArray = string.split("\\.");
        if (stringArray.length < 2) {
            stringArray = string.split(",");
        }
        string = stringArray[1];
        stringBuilder.append(string).append("-");
    }

    public static void a(StringBuilder stringBuilder, int n) {
        int n2 = com.schnurritv.sexmod.f.a.nextInt(n);
        try {
            if (n2 < 10) {
                stringBuilder.append(0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cC.a(runtimeException);
        }
        stringBuilder.append(n2);
        stringBuilder.append("-");
    }

    public static String[] a(bi bi2) {
        return ((String)bi2.func_184212_Q().func_187225_a(K)).split("-");
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

