/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import net.minecraft.util.math.Vec3i;

/*
 * Renamed from com.schnurritv.sexmod.W
 */
public enum w_0 {
    RED(255, 0, 0),
    VIOLET(132, 30, 156),
    YELLOW(243, 247, 0),
    BROWN(105, 60, 9),
    TURKEY(0, 206, 217),
    BLUE(0, 0, 255);

    private final Vec3i b;

    private w_0(int n2, int n3, int n4) {
        this.b = new Vec3i(n2, n3, n4);
    }

    public Vec3i a() {
        return this.b;
    }

    public static w_0 a(Vec3i vec3i) {
        for (w_0 w_02 : w_0.values()) {
            try {
                if (!vec3i.equals((Object)w_02.a())) continue;
                return w_02;
            }
            catch (RuntimeException runtimeException) {
                throw w_0.a(runtimeException);
            }
        }
        return RED;
    }

    public static int a(w_0 w_02) {
        int n = 0;
        for (w_0 w_03 : w_0.values()) {
            try {
                if (w_02 == w_03) {
                    return n;
                }
            }
            catch (RuntimeException runtimeException) {
                throw w_0.a(runtimeException);
            }
            ++n;
        }
        return n;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

