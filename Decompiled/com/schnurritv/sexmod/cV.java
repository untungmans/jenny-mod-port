/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBox
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.p;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class cV
extends ModelBase
implements p {
    private final ModelRenderer c;
    private final ModelRenderer b;
    private final ModelRenderer a;

    public cV() {
        this.field_78090_t = 16;
        this.field_78089_u = 16;
        this.c = new ModelRenderer((ModelBase)this);
        this.c.func_78793_a(-5.0f, 1.5708f, 0.0f);
        this.b = new ModelRenderer((ModelBase)this);
        this.b.func_78793_a(-1.0f, -3.0f, 1.0f);
        this.c.func_78792_a(this.b);
        this.a(this.b, 0.0f, 1.5708f, 0.0f);
        this.b.field_78804_l.add(new ModelBox(this.b, 0, 0, -1.0f, -3.0f, -1.0f, 2, 6, 2, 0.0f, false));
        this.a = new ModelRenderer((ModelBase)this);
        this.a.func_78793_a(0.0f, 0.0f, 0.0f);
    }

    public void func_78088_a(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.c.func_78785_a(f7);
        this.a.func_78785_a(f7);
    }

    public void a(ModelRenderer modelRenderer, float f2, float f3, float f4) {
        modelRenderer.field_78795_f = f2;
        modelRenderer.field_78796_g = f3;
        modelRenderer.field_78808_h = f4;
    }

    @Override
    public ModelRenderer a() {
        return this.c;
    }
}

