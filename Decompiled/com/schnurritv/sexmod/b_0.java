/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

/*
 * Renamed from com.schnurritv.sexmod.b
 */
public class b_0
extends ModelBase {
    private final ModelRenderer a;
    private final ModelRenderer b = new ModelRenderer((ModelBase)this, "glass");

    public b_0() {
        this.b.func_78784_a(0, 0).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        this.a = new ModelRenderer((ModelBase)this, "cube");
        this.a.func_78784_a(32, 0).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
    }

    public void func_78088_a(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a((float)2.0f, (float)2.0f, (float)2.0f);
        GlStateManager.func_179114_b((float)f3, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)60.0f, (float)0.7071f, (float)0.0f, (float)0.7071f);
        this.b.func_78785_a(f7);
        GlStateManager.func_179152_a((float)0.875f, (float)0.875f, (float)0.875f);
        GlStateManager.func_179114_b((float)60.0f, (float)0.7071f, (float)0.0f, (float)0.7071f);
        GlStateManager.func_179114_b((float)f3, (float)0.0f, (float)1.0f, (float)0.0f);
        this.b.func_78785_a(f7);
        GlStateManager.func_179152_a((float)0.875f, (float)0.875f, (float)0.875f);
        GlStateManager.func_179114_b((float)60.0f, (float)0.7071f, (float)0.0f, (float)0.7071f);
        GlStateManager.func_179114_b((float)f3, (float)0.0f, (float)1.0f, (float)0.0f);
        this.a.func_78785_a(f7);
        GlStateManager.func_179121_F();
    }
}

