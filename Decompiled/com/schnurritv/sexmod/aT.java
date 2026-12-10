/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.RenderGameOverlayEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

public class aT
extends Gui {
    static ResourceLocation f = new ResourceLocation("sexmod", "textures/gui/buttons.png");
    static ResourceLocation b = new ResourceLocation("sexmod", "textures/gui/hornymeter.png");
    public static boolean h = false;
    public static double e;
    static double g;
    static float d;
    static float a;
    static boolean c;

    public static void c() {
        try {
            if (h) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw aT.a(runtimeException);
        }
        aT.a();
        h = true;
    }

    public static void d() {
        aT.a();
        h = false;
    }

    public static boolean b() {
        return h;
    }

    @SubscribeEvent
    public void a(RenderGameOverlayEvent renderGameOverlayEvent) {
        block16: {
            block25: {
                Minecraft minecraft;
                block24: {
                    int n2;
                    block21: {
                        int n3;
                        block23: {
                            block22: {
                                block19: {
                                    int n4;
                                    block20: {
                                        block18: {
                                            block17: {
                                                try {
                                                    if (!h || renderGameOverlayEvent.getType() != RenderGameOverlayEvent.ElementType.TEXT) break block16;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw aT.a(runtimeException);
                                                }
                                                minecraft = Minecraft.func_71410_x();
                                                try {
                                                    if (!(d < 1.0f)) break block17;
                                                    d += minecraft.func_193989_ak() / 25.0f;
                                                    break block18;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw aT.a(runtimeException);
                                                }
                                            }
                                            d = 1.0f;
                                        }
                                        try {
                                            try {
                                                GL11.glPushMatrix();
                                                minecraft.field_71446_o.func_110577_a(f);
                                                GL11.glScalef((float)0.35f, (float)0.35f, (float)0.35f);
                                                if (!(e >= 1.0)) break block19;
                                                if (!bE.c) break block20;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw aT.a(runtimeException);
                                            }
                                            c = true;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw aT.a(runtimeException);
                                        }
                                    }
                                    try {
                                        n4 = c ? 54 : 0;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw aT.a(runtimeException);
                                    }
                                    n2 = n4;
                                    this.func_73729_b(240, 160, 0, 108 + n2, 256, 52);
                                }
                                try {
                                    try {
                                        if (c) break block21;
                                        if (!bE.b) break block22;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw aT.a(runtimeException);
                                    }
                                    n3 = 54;
                                    break block23;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw aT.a(runtimeException);
                                }
                            }
                            n3 = 0;
                        }
                        n2 = n3;
                        this.func_73729_b((int)b1.a(-200.0f, 98.0f, d), 405, 0, n2, 158, 54);
                    }
                    GL11.glScalef((float)2.857143f, (float)2.857143f, (float)2.857143f);
                    minecraft.field_71446_o.func_110577_a(b);
                    GL11.glScalef((float)0.75f, (float)0.75f, (float)0.75f);
                    this.func_73729_b(10, (int)b1.a(-200.0f, 10.0f, d), 0, 0, 146, 175);
                    g = b1.a(g, e, (double)minecraft.func_193989_ak());
                    n2 = (int)b1.a(0.0, 160.0, g);
                    int n5 = (int)b1.a(167.0, 8.0, g);
                    double d2 = b1.a(178.0, 18.0, g);
                    try {
                        if (c) break block24;
                        this.func_73729_b(67, (int)b1.a(-45.0, d2, (double)d), 159, n5, 32, n2);
                        this.func_73729_b(120, (int)b1.a(-58.0, b1.a(178.0, 149.0, 1.0 - g), (double)d), 212, (int)b1.a(169.0, 141.0, 1.0 - g), 28, (int)b1.a(1.0, 29.0, 1.0 - g));
                        this.func_73729_b(18, (int)b1.a(-58.0, b1.a(178.0, 149.0, 1.0 - g), (double)d), 212, (int)b1.a(169.0, 141.0, 1.0 - g), 28, (int)b1.a(1.0, 29.0, 1.0 - g));
                        break block25;
                    }
                    catch (RuntimeException runtimeException) {
                        throw aT.a(runtimeException);
                    }
                }
                this.func_73729_b(67, (int)b1.a(18.0f, -300.0f, a += minecraft.func_193989_ak() / 15.0f), 159, 8, 32, 160);
            }
            GL11.glPopMatrix();
        }
    }

    public static void a(double d2) {
        double d3;
        try {
            d3 = e > 1.0 ? 1.0 : (e += d2);
        }
        catch (RuntimeException runtimeException) {
            throw aT.a(runtimeException);
        }
        e = d3;
    }

    public static void a() {
        e = 0.0;
        c = false;
    }

    static {
        g = e = 0.0;
        d = 0.0f;
        a = 0.0f;
        c = false;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

