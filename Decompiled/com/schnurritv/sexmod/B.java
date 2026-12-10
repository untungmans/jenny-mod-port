/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.br;
import net.minecraft.util.ResourceLocation;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class B
extends A {
    @Override
    protected ResourceLocation[] c() {
        return new ResourceLocation[]{new ResourceLocation("sexmod", "geo/allie/allie.geo.json"), new ResourceLocation("sexmod", "geo/allie/armored.geo.json"), new ResourceLocation("sexmod", "geo/allie/allie.geo.json")};
    }

    @Override
    public ResourceLocation b(bi bi2) {
        try {
            if (bi2.field_70170_p instanceof b) {
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw B.a(runtimeException);
        }
        try {
            if ((Integer)bi2.func_184212_Q().func_187225_a(bi.t) > this.b.length) {
                System.out.println("Girl doesn't have an outfit Nr." + bi2.func_184212_Q().func_187225_a(bi.t) + " so im just making her nude lol");
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw B.a(runtimeException);
        }
        try {
            if (bi2 instanceof br) {
                return this.b[(Integer)bi2.func_184212_Q().func_187225_a(bi.t)];
            }
        }
        catch (RuntimeException runtimeException) {
            throw B.a(runtimeException);
        }
        try {
            if ((Integer)bi2.func_184212_Q().func_187225_a(bi.t) == 1) {
                return this.b[2];
            }
        }
        catch (RuntimeException runtimeException) {
            throw B.a(runtimeException);
        }
        return this.b[0];
    }

    @Override
    public ResourceLocation a() {
        return new ResourceLocation("sexmod", "textures/entity/allie/allie.png");
    }

    @Override
    public ResourceLocation b() {
        return new ResourceLocation("sexmod", "animations/allie/allie.animation.json");
    }

    @Override
    public String[] d() {
        return new String[]{"armorHelmet"};
    }

    @Override
    public String[] a() {
        return new String[]{"armorShoulderR", "armorShoulderL", "armorChest", "armorBoobs"};
    }

    @Override
    public String[] c() {
        return new String[]{"boobsFlesh", "clothes", "clothesR", "clothesL"};
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

