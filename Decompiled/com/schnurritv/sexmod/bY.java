/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.K;
import com.schnurritv.sexmod.ay_0;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class bY
extends AnimatedGeoModel<K> {
    ResourceLocation a = null;

    public ResourceLocation b(K k) {
        return new ResourceLocation("sexmod", "geo/allie/lamp.geo.json");
    }

    public ResourceLocation c(K k) {
        try {
            if (this.a != null) {
                return this.a;
            }
        }
        catch (IOException iOException) {
            throw bY.a(iOException);
        }
        try {
            Minecraft minecraft = Minecraft.func_71410_x();
            BufferedImage bufferedImage = ay_0.a(minecraft.field_71439_g.getPersistentID());
            Graphics graphics = bufferedImage.getGraphics();
            graphics.setColor(new Color(185, 254, 255));
            graphics.fillRect(0, 0, 2, 2);
            graphics.setColor(new Color(255, 255, 255));
            graphics.fillRect(2, 0, 1, 2);
            graphics.setColor(new Color(0, 0, 0));
            graphics.fillRect(3, 0, 1, 2);
            this.a = minecraft.field_71446_o.func_110578_a("alliesLamp", new DynamicTexture(bufferedImage));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            this.a = new ResourceLocation("sexmod", "textures/entity/allie/lamp.png");
        }
        return this.a;
    }

    public ResourceLocation a(K k) {
        return new ResourceLocation("sexmod", "animations/allie/lamp.animation.json");
    }

    private static IOException a(IOException iOException) {
        return iOException;
    }
}

