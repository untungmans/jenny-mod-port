/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.v;
import net.minecraft.entity.Entity;

public class x
extends v {
    int i = 0;
    int j = 0;

    public x(bi bi2) {
        super(bi2);
    }

    @Override
    public void func_75251_c() {
        super.func_75251_c();
        this.e.field_70747_aH = 0.02f;
    }

    @Override
    protected v.a b() {
        boolean bl2;
        block11: {
            block12: {
                boolean bl3;
                float f2 = this.e.func_70032_d((Entity)this.h);
                try {
                    bl3 = f2 > 5.0f;
                }
                catch (RuntimeException runtimeException) {
                    throw x.a(runtimeException);
                }
                bl2 = bl3;
                try {
                    try {
                        try {
                            if (this.e.r() != null || bl2) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw x.a(runtimeException);
                        }
                        if (this.f != v.a.FOLLOW) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw x.a(runtimeException);
                    }
                    if (++this.i <= 60) break block12;
                }
                catch (RuntimeException runtimeException) {
                    throw x.a(runtimeException);
                }
                bl2 = false;
                this.i = 0;
                break block11;
            }
            bl2 = true;
        }
        try {
            if (bl2) {
                return v.a.FOLLOW;
            }
        }
        catch (RuntimeException runtimeException) {
            throw x.a(runtimeException);
        }
        return v.a.IDLE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void a(v.a var1_1) {
        switch (com.schnurritv.sexmod.x$a.a[var1_1.ordinal()]) {
            case 1: {
                var2_2 = this.e.func_70032_d((Entity)this.h);
                try {
                    if (!((double)this.b.func_111269_d() > var2_2)) ** GOTO lbl12
                    this.b.func_75499_g();
                    this.b.func_75497_a((Entity)this.h, 0.5);
                    ** GOTO lbl13
                }
                catch (RuntimeException v0) {
                    throw x.a(v0);
                }
lbl12:
                // 1 sources

                this.c();
lbl13:
                // 2 sources

                this.j = 300;
                this.a();
                break;
            }
            case 2: {
                this.a();
            }
        }
    }

    @Override
    protected double a() {
        float f2 = this.e.func_70032_d((Entity)this.h);
        float f3 = 0.02f;
        double d2 = Math.min(0.7, Math.floor(f2 / 3.0f) * 0.05);
        this.e.field_70747_aH = f3 = (float)((double)f3 + d2);
        return f3;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

