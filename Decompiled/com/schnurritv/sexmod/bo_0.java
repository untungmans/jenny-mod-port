/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.item.ItemStack
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bm_0;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bo
 */
public class bo_0
extends bm_0 {
    public bo_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    @Override
    protected void a(boolean bl2, ItemStack itemStack) {
        float f2;
        try {
            f2 = bl2 ? 290.0f : 90.0f;
        }
        catch (RuntimeException runtimeException) {
            throw bo_0.a(runtimeException);
        }
        GlStateManager.func_179114_b((float)f2, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    @Override
    protected void a() {
        GlStateManager.func_179109_b((float)0.0f, (float)-0.6f, (float)0.0f);
        GlStateManager.func_179152_a((float)0.4f, (float)0.4f, (float)0.4f);
    }

    @Override
    protected void a(boolean bl2) {
        try {
            super.a(bl2);
            if (bl2) {
                GlStateManager.func_179137_b((double)0.1, (double)0.0, (double)0.0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bo_0.a(runtimeException);
        }
    }

    @Override
    protected void a(boolean bl2, boolean bl3) {
        block8: {
            block7: {
                try {
                    try {
                        if (!bl2) break block7;
                        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                        GlStateManager.func_179109_b((float)0.0f, (float)-0.14f, (float)-0.17f);
                        if (!bl3) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bo_0.a(runtimeException);
                    }
                    GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179137_b((double)0.067, (double)0.0, (double)0.0);
                    break block8;
                }
                catch (RuntimeException runtimeException) {
                    throw bo_0.a(runtimeException);
                }
            }
            try {
                if (bl3) {
                    GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179114_b((float)-90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179109_b((float)0.0f, (float)0.165f, (float)0.0f);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bo_0.a(runtimeException);
            }
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

