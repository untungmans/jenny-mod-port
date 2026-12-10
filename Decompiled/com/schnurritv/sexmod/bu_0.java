/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Vector4f
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.bf;
import com.schnurritv.sexmod.bn_0;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.cn;
import javax.vecmath.Vector4f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bu
 */
public class bu_0
extends bn_0 {
    public bu_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    @Override
    protected Vec3i c(String string) {
        block10: {
            EntityDataManager entityDataManager = this.g.func_184212_Q();
            EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ca_0.G));
            BlockPos blockPos = (BlockPos)entityDataManager.func_187225_a(ca_0.H);
            try {
                if (bf.A.contains(string)) {
                    return eyeAndKoboldColor.getMainColor();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bu_0.a(runtimeException);
            }
            try {
                if (bf.z.contains(string)) {
                    return eyeAndKoboldColor.getSecondaryColor();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bu_0.a(runtimeException);
            }
            try {
                try {
                    if (!"irisR".equals(string) && !"irisL".equals(string)) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw bu_0.a(runtimeException);
                }
                return blockPos;
            }
            catch (RuntimeException runtimeException) {
                throw bu_0.a(runtimeException);
            }
        }
        return E;
    }

    @Override
    protected Vector4f a(String string, float f2, float f3, float f4) {
        if ("mouth".equals(string)) {
            String[] stringArray = cC.a(this.g);
            int n = Integer.parseInt(stringArray[7]);
            try {
                if (n == 1) {
                    return new Vector4f(f2, f3, f4, -0.078125f);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bu_0.a(runtimeException);
            }
        }
        return super.a(string, f2, f3, f4);
    }

    @Override
    protected void d() {
        float f2 = 0.25f - ((Float)this.g.func_184212_Q().func_187225_a(cn.ax)).floatValue();
        GlStateManager.func_179152_a((float)(1.0f - f2), (float)(1.0f - f2), (float)(1.0f - f2));
    }

    @Override
    protected void f() {
        float f2 = 0.25f - ((Float)this.g.func_184212_Q().func_187225_a(cn.ax)).floatValue();
        double d2 = 1.0 / (1.0 - (double)f2);
        GlStateManager.func_179139_a((double)d2, (double)d2, (double)d2);
    }

    @Override
    protected void a() {
        GlStateManager.func_179137_b((double)0.0, (double)-0.8f, (double)0.05);
        GlStateManager.func_179139_a((double)0.5, (double)0.5, (double)0.5);
    }

    @Override
    protected void a(boolean bl2, ItemStack itemStack) {
        float f2;
        block9: {
            block10: {
                try {
                    try {
                        super.a(bl2, itemStack);
                        if (itemStack.func_77973_b().func_77661_b(itemStack) != EnumAction.BOW) break block9;
                        if (bl2) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bu_0.a(runtimeException);
                    }
                    GlStateManager.func_179114_b((float)170.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                }
                catch (RuntimeException runtimeException) {
                    throw bu_0.a(runtimeException);
                }
            }
            try {
                if (bl2) {
                    GlStateManager.func_179109_b((float)0.1f, (float)0.0f, (float)0.0f);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bu_0.a(runtimeException);
            }
            return;
        }
        try {
            f2 = bl2 ? 80.0f : 180.0f;
        }
        catch (RuntimeException runtimeException) {
            throw bu_0.a(runtimeException);
        }
        GlStateManager.func_179114_b((float)f2, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    @Override
    protected void a(boolean bl2, boolean bl3) {
        block8: {
            block9: {
                block6: {
                    block7: {
                        try {
                            try {
                                super.a(bl2, bl3);
                                if (!bl2) break block6;
                                if (!bl3) break block7;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bu_0.a(runtimeException);
                            }
                            GlStateManager.func_179137_b((double)0.06, (double)0.0, (double)-0.13);
                            GlStateManager.func_179114_b((float)60.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                            GlStateManager.func_179114_b((float)38.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                            break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bu_0.a(runtimeException);
                        }
                    }
                    GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179137_b((double)0.0, (double)-0.3f, (double)-0.13);
                    break block8;
                }
                try {
                    if (!bl3) break block9;
                    GlStateManager.func_179114_b((float)150.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                    GlStateManager.func_179137_b((double)0.0, (double)-0.35, (double)0.0);
                    break block8;
                }
                catch (RuntimeException runtimeException) {
                    throw bu_0.a(runtimeException);
                }
            }
            GlStateManager.func_179137_b((double)0.0, (double)-0.1, (double)-0.083f);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

