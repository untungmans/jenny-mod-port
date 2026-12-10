/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelElytra
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bs;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelElytra;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.util.Color;
import software.bernie.geckolib3.renderers.geo.GeoLayerRenderer;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public class ao
extends GeoLayerRenderer {
    private static final ResourceLocation a = new ResourceLocation("textures/entity/elytra.png");
    private final ModelElytra b = new ModelElytra();

    public ao(IGeoRenderer iGeoRenderer) {
        super(iGeoRenderer);
    }

    public void render(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, Color color) {
        Object object;
        ModelElytra modelElytra;
        Object object2;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        ModelElytra modelElytra2;
        UUID uUID;
        try {
            if (!(entityLivingBase instanceof bs)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ao.a(runtimeException);
        }
        bs bs2 = (bs)entityLivingBase;
        ItemStack itemStack = (ItemStack)bs2.func_184212_Q().func_187225_a(bs.T);
        EntityPlayer entityPlayer = null;
        if (bs2 instanceof bg && (uUID = ((bg)bs2).q()) != null) {
            entityPlayer = entityLivingBase.field_70170_p.func_152378_a(uUID);
        }
        try {
            if (itemStack.func_77973_b() != Items.field_185160_cR) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ao.a(runtimeException);
        }
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        Minecraft.func_71410_x().func_175598_ae().field_78724_e.func_110577_a(a);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)0.125f);
        float f14 = this.a();
        try {
            modelElytra2 = this.b;
            f13 = f2;
            f12 = f3;
            f11 = f5;
            f10 = f6;
            f9 = f7;
            f8 = f14;
            object2 = entityPlayer == null ? entityLivingBase : entityPlayer;
        }
        catch (RuntimeException runtimeException) {
            throw ao.a(runtimeException);
        }
        try {
            modelElytra2.func_78087_a(f13, f12, f11, f10, f9, f8, (Entity)object2);
            modelElytra = this.b;
            object = entityPlayer == null ? entityLivingBase : entityPlayer;
        }
        catch (RuntimeException runtimeException) {
            throw ao.a(runtimeException);
        }
        modelElytra.func_78088_a((Entity)object, f2, f3, f5, f6, f7, f14);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }

    public float a() {
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a((float)-1.0f, (float)-1.0f, (float)1.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)-1.501f, (float)0.0f);
        return 0.0625f;
    }

    public void func_177141_a(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
    }

    public boolean func_177142_b() {
        return false;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

