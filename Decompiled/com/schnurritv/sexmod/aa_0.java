/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelSlime
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aV;
import com.schnurritv.sexmod.bl_0;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;

/*
 * Renamed from com.schnurritv.sexmod.aA
 */
public class aa_0
implements LayerRenderer<aV> {
    private final bl_0 a;
    private final ModelBase b = new ModelSlime(0);

    public aa_0(bl_0 bl_02) {
        this.a = bl_02;
    }

    public void a(aV aV2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        try {
            if (!aV2.func_82150_aj()) {
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                GlStateManager.func_179108_z();
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                this.b.func_178686_a(this.a.func_177087_b());
                this.b.func_78088_a((Entity)aV2, f2, f3, f5, f6, f7, f8);
                GlStateManager.func_179084_k();
                GlStateManager.func_179133_A();
            }
        }
        catch (RuntimeException runtimeException) {
            throw aa_0.a(runtimeException);
        }
    }

    public boolean func_177142_b() {
        return true;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

