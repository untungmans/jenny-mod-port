/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bw_0;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.be
 */
public class be_0
extends bw_0 {
    public be_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel, d2);
    }

    public void a(GeoModel geoModel, bi bi2, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        bO bO2;
        block8: {
            bO2 = (bO)bi2;
            try {
                try {
                    if (bi2.D() != bj_0.NULL || bi2.j) break block8;
                }
                catch (RuntimeException runtimeException) {
                    throw be_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw be_0.a(runtimeException);
            }
        }
        try {
            bO bO3 = bO2;
            f9 = bO2.P == 1.0f ? bO2.P : bO2.P - 0.01f;
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        bO3.P = f9;
        f6 = bO2.P;
        try {
            GlStateManager.func_179152_a((float)f6, (float)f6, (float)f6);
            f8 = 0.0f;
            f7 = f6 == 1.0f ? 0.0f : 3.0f - f6 * 3.0f;
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        GlStateManager.func_179109_b((float)f8, (float)f7, (float)0.0f);
        super.a(geoModel, bi2, f2, f3, f4, f5, f6);
    }

    @Override
    protected void a(double d2, double d3, double d4) {
        try {
            if (this.g.D() == bj_0.NULL) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        try {
            if (this.g.j) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        try {
            if (this.g.D().hideNameTag) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        try {
            if (this.n.func_175598_ae().field_78734_h == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw be_0.a(runtimeException);
        }
        this.func_147906_a((Entity)this.g, this.g.P(), d2, d3 + (double)this.g.s(), d4, 300);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

