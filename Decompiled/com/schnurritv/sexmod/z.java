/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aw_0;
import java.lang.reflect.Field;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.geo.exception.GeoModelException;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public abstract class z<T extends IAnimatable>
extends AnimatedGeoModel<T> {
    protected z() {
        try {
            Field field = Class.forName("software.bernie.geckolib3.model.AnimatedGeoModel").getDeclaredField("animationProcessor");
            field.setAccessible(true);
            field.set(this, new aw_0(this));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public GeoModel getModel(ResourceLocation resourceLocation) {
        GeoModel geoModel = super.getModel(resourceLocation);
        try {
            if (geoModel == null) {
                throw new GeoModelException(resourceLocation, "Could not find model.");
            }
        }
        catch (GeoModelException geoModelException) {
            throw z.a(geoModelException);
        }
        this.getAnimationProcessor().clearModelRendererList();
        for (GeoBone geoBone : geoModel.topLevelBones) {
            this.registerBone(geoBone);
        }
        return geoModel;
    }

    private static GeoModelException a(GeoModelException geoModelException) {
        return geoModelException;
    }
}

