/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.K;
import com.schnurritv.sexmod.bY;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Base64;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;

public class Y
extends GeoItemRenderer<K> {
    Minecraft b = Minecraft.func_71410_x();
    static ResourceLocation a = null;

    public Y() {
        super(new bY());
    }

    ResourceLocation a() {
        if (a == null) {
            try {
                URL uRL = new URL("https://sessionserver.mojang.com/session/minecraft/profile/" + Minecraft.func_71410_x().field_71439_g.getPersistentID().toString().replace("-", ""));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRL.openStream()));
                String string = bufferedReader.lines().collect(Collectors.joining());
                int n = string.indexOf("\"value\" : ");
                int n2 = n + 11;
                StringBuilder stringBuilder = new StringBuilder();
                int n3 = 0;
                try {
                    while (string.charAt(n2 + n3) != '\"') {
                        stringBuilder.append(string.charAt(n2 + n3));
                        ++n3;
                    }
                }
                catch (Exception exception) {
                    throw Y.a(exception);
                }
                String string2 = new String(Base64.getDecoder().decode(stringBuilder.toString()));
                int n4 = string2.indexOf("\"url\" : ");
                int n5 = n4 + 9;
                StringBuilder stringBuilder2 = new StringBuilder();
                int n6 = 0;
                try {
                    while (string2.charAt(n5 + n6) != '\"') {
                        stringBuilder2.append(string2.charAt(n5 + n6));
                        ++n6;
                    }
                }
                catch (Exception exception) {
                    throw Y.a(exception);
                }
                URL uRL2 = new URL(stringBuilder2.toString());
                BufferedImage bufferedImage = ImageIO.read(uRL2);
                BufferedImage bufferedImage2 = ImageIO.read(this.b.func_110442_L().func_110536_a(new bY().c(new K())).func_110527_b());
                for (int j = 0; j < bufferedImage2.getWidth(); ++j) {
                    for (int k = 0; k < bufferedImage2.getHeight(); ++k) {
                        int n7 = bufferedImage.getRGB(j, k);
                        try {
                            if (n7 == 0) continue;
                            bufferedImage2.setRGB(j, k, n7);
                            continue;
                        }
                        catch (Exception exception) {
                            throw Y.a(exception);
                        }
                    }
                }
                a = Minecraft.func_71410_x().func_175598_ae().field_78724_e.func_110578_a("lamptex", new DynamicTexture(bufferedImage2));
            }
            catch (Exception exception) {
                a = new bY().c(new K());
            }
        }
        return a;
    }

    public void a(GeoModel geoModel, K k, float f2, float f3, float f4, float f5, float f6) {
        GlStateManager.func_179129_p();
        GlStateManager.func_179091_B();
        this.renderEarly(k, f2, f3, f4, f5, f6);
        this.renderLate(k, f2, f3, f4, f5, f6);
        BufferBuilder bufferBuilder = Tessellator.func_178181_a().func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        for (GeoBone geoBone : geoModel.topLevelBones) {
            this.b(bufferBuilder, k, geoBone, f3, f4, f5, f6);
        }
        Tessellator.func_178181_a().func_78381_a();
        this.renderAfter(k, f2, f3, f4, f5, f6);
        GlStateManager.func_179101_C();
        GlStateManager.func_179089_o();
    }

    public void b(BufferBuilder bufferBuilder, K k, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        try {
            MATRIX_STACK.push();
            MATRIX_STACK.translate(geoBone);
            MATRIX_STACK.moveToPivot(geoBone);
            MATRIX_STACK.rotate(geoBone);
            MATRIX_STACK.scale(geoBone);
            MATRIX_STACK.moveBackFromPivot(geoBone);
            this.b.field_71446_o.func_110577_a(this.a());
            if (this.a(geoBone.getName())) {
                this.a(bufferBuilder, k, geoBone, f2, f3, f4, f5);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Y.a(runtimeException);
        }
        MATRIX_STACK.pop();
    }

    boolean a(String string) {
        boolean bl2;
        block10: {
            block9: {
                block8: {
                    try {
                        try {
                            if (string.equals("leftArm") || string.equals("rightArm")) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Y.a(runtimeException);
                        }
                        return true;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Y.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (!this.b.field_71439_g.getEntityData().func_74767_n("sexmodAllieInUse") || this.b.field_71474_y.field_74320_O != 0) break block9;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Y.a(runtimeException);
                    }
                    bl2 = true;
                    break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw Y.a(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    void a(BufferBuilder bufferBuilder, K k, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        if (!geoBone.isHidden) {
            for (GeoCube object : geoBone.childCubes) {
                MATRIX_STACK.push();
                GlStateManager.func_179094_E();
                this.renderCube(bufferBuilder, object, f2, f3, f4, f5);
                GlStateManager.func_179121_F();
                MATRIX_STACK.pop();
            }
            for (GeoBone geoBone2 : geoBone.childBones) {
                this.b(bufferBuilder, k, geoBone2, f2, f3, f4, f5);
            }
        }
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

