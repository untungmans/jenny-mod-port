/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.c7;
import java.awt.Color;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

/*
 * Renamed from com.schnurritv.sexmod.bF
 */
public class bf_0
extends GeoEntityRenderer<c7> {
    public static final Color b = new Color(223, 206, 155);
    c7 a;

    public bf_0(RenderManager renderManager, AnimatedGeoModel<c7> animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    public void a(GeoModel geoModel, c7 c72, float f2, float f3, float f4, float f5, float f6) {
        this.a = c72;
        super.render(geoModel, (Object)c72, f2, f3, f4, f5, f6);
    }

    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        String string = geoBone.getName();
        if ("shell".equals(string)) {
            f2 = (float)b.getRed() / 255.0f;
            f3 = (float)b.getGreen() / 255.0f;
            f4 = (float)b.getBlue() / 255.0f;
        }
        if ("colorSpots".equals(string)) {
            Vec3i vec3i = EyeAndKoboldColor.safeValueOf((String)this.a.func_184212_Q().func_187225_a(c7.c)).getMainColor();
            f2 = (float)vec3i.func_177958_n() / 255.0f;
            f3 = (float)vec3i.func_177956_o() / 255.0f;
            f4 = (float)vec3i.func_177952_p() / 255.0f;
        }
        super.renderRecursively(bufferBuilder, geoBone, f2, f3, f4, f5);
    }
}

