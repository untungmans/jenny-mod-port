/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aV;
import com.schnurritv.sexmod.aa_0;
import com.schnurritv.sexmod.ao_0;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;

/*
 * Renamed from com.schnurritv.sexmod.bL
 */
public class bl_0
extends RenderLiving<aV> {
    private static final ResourceLocation a = new ResourceLocation("textures/entity/slime/slime.png");

    public bl_0(RenderManager renderManager) {
        super(renderManager, (ModelBase)new ao_0(), 0.25f);
        this.func_177094_a(new aa_0(this));
    }

    public void a(aV aV2, double d2, double d3, double d4, float f2, float f3) {
        this.field_76989_e = 0.25f * (float)aV2.i();
        super.func_76986_a((EntityLiving)aV2, d2, d3, d4, f2, f3);
    }

    protected void a(aV aV2, float f2) {
        float f3 = 0.999f;
        GlStateManager.func_179152_a((float)0.999f, (float)0.999f, (float)0.999f);
        float f4 = aV2.i();
        float f5 = (aV2.c + (aV2.b - aV2.c) * f2) / (f4 * 0.5f + 1.0f);
        float f6 = 1.0f / (f5 + 1.0f);
        GlStateManager.func_179152_a((float)(f6 * f4), (float)(1.0f / f6 * f4), (float)(f6 * f4));
    }

    protected ResourceLocation a(aV aV2) {
        return a;
    }
}

