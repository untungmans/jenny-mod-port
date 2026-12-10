/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.aJ;
import com.schnurritv.sexmod.bf_0;
import com.schnurritv.sexmod.g_0;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;

/*
 * Renamed from com.schnurritv.sexmod.bR
 */
public class br_0
extends GeoItemRenderer<g_0> {
    ItemStack a = null;

    public br_0() {
        super(new aJ());
    }

    public void a(g_0 g_02, ItemStack itemStack) {
        this.a = itemStack;
        super.render(g_02, itemStack);
    }

    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        String string = geoBone.getName();
        if ("shell".equals(string)) {
            f2 = (float)bf_0.b.getRed() / 255.0f;
            f3 = (float)bf_0.b.getGreen() / 255.0f;
            f4 = (float)bf_0.b.getBlue() / 255.0f;
        }
        if ("colorSpots".equals(string)) {
            Vec3i vec3i = this.a(this.a).getMainColor();
            f2 = (float)vec3i.func_177958_n() / 255.0f;
            f3 = (float)vec3i.func_177956_o() / 255.0f;
            f4 = (float)vec3i.func_177952_p() / 255.0f;
        }
        super.renderRecursively(bufferBuilder, geoBone, f2, f3, f4, f5);
    }

    EyeAndKoboldColor a(ItemStack itemStack) {
        return EyeAndKoboldColor.getColorByWoolId(itemStack.func_77960_j());
    }
}

