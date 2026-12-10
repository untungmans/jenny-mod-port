/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a8;
import com.schnurritv.sexmod.bk;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.aG
 */
public class ag_0
extends AnimatedGeoModel<a8> {
    public ResourceLocation a(a8 a82) {
        try {
            if (a82.d) {
                return new ResourceLocation("sexmod", "geo/cross.geo.json");
            }
        }
        catch (RuntimeException runtimeException) {
            throw ag_0.a(runtimeException);
        }
        return bk.h(a82.b());
    }

    public ResourceLocation b(a8 a82) {
        try {
            if (a82.d) {
                return new ResourceLocation("sexmod", "textures/cross.png");
            }
        }
        catch (RuntimeException runtimeException) {
            throw ag_0.a(runtimeException);
        }
        return bk.c(a82.b());
    }

    public ResourceLocation c(a8 a82) {
        return new ResourceLocation("sexmod", "animations/slime/slime.animation.json");
    }

    public void a(a8 a82, Integer n, @Nullable AnimationEvent animationEvent) {
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

