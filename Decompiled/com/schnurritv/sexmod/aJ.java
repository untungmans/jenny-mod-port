/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.g_0;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class aJ
extends AnimatedGeoModel<g_0> {
    public ResourceLocation a(g_0 g_02) {
        return new ResourceLocation("sexmod", "geo/kobold/koboldegg.geo.json");
    }

    public ResourceLocation b(g_0 g_02) {
        return new ResourceLocation("sexmod", "textures/entity/kobold/koboldegg.png");
    }

    public ResourceLocation c(g_0 g_02) {
        return new ResourceLocation("sexmod", "animations/kobold/egg.animation.json");
    }
}

