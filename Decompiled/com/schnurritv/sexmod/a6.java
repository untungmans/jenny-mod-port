/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.ct;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class a6
extends GuiScreen {
    static final float g = 100.0f;
    static final float a = 15.0f;
    static final float j = 5.0f;
    static final float f = 0.5f;
    static final float h = 0.5f;
    static final ResourceLocation i = new ResourceLocation("sexmod", "textures/gui/command.png");
    float b = 0.0f;
    float k = 0.0f;
    float d = 0.0f;
    float e = 0.0f;
    float l = 0.0f;
    ct c;

    public a6(ct ct2) {
        this.c = ct2;
    }

    public void func_146281_b() {
        block13: {
            block12: {
                block11: {
                    try {
                        try {
                            try {
                                super.func_146281_b();
                                if (this.e != 0.0f || this.l != 0.0f) break block11;
                            }
                            catch (NullPointerException nullPointerException) {
                                throw a6.a(nullPointerException);
                            }
                            if (this.k != 0.0f) break block11;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw a6.a(nullPointerException);
                        }
                        return;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw a6.a(nullPointerException);
                    }
                }
                try {
                    if (this.k > 0.0f) {
                        this.c();
                        return;
                    }
                }
                catch (NullPointerException nullPointerException) {
                    throw a6.a(nullPointerException);
                }
                try {
                    if (!(this.e > this.l)) break block12;
                    this.b();
                    break block13;
                }
                catch (NullPointerException nullPointerException) {
                    throw a6.a(nullPointerException);
                }
            }
            this.d();
        }
    }

    void b() {
        this.c.b(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    void d() {
        this.c.a(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    void c() {
        try {
            if (this.c.r() != null) {
                return;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        this.c.b(bj_0.START_THROWING);
    }

    void a() {
        this.c.b(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    public void func_146282_l() throws IOException {
        block4: {
            try {
                try {
                    if (ClientProxy.keyBindings[0].func_151463_i() != Keyboard.getEventKey() || Keyboard.getEventKeyState()) break block4;
                }
                catch (IOException iOException) {
                    throw a6.a(iOException);
                }
                Minecraft.func_71410_x().field_71439_g.func_71053_j();
                return;
            }
            catch (IOException iOException) {
                throw a6.a(iOException);
            }
        }
        super.func_146282_l();
    }

    public void func_73863_a(int n2, int n3, float f2) {
        int n4;
        float f3;
        int n5;
        float f4;
        int n6;
        float f5;
        int n7;
        float f6;
        super.func_73863_a(n2, n3, f2);
        GL11.glEnable((int)3042);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glBlendFunc((int)770, (int)771);
        try {
            this.b = Math.min(1.0f, this.b + this.field_146297_k.func_193989_ak() / 5.0f);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        float f7 = (float)this.a(this.b);
        float f8 = (1.0f - f7) * 100.0f;
        try {
            a6 a62 = this;
            a6 a63 = a62;
            f6 = a62.k;
            n7 = n2 < this.field_146294_l / 2 ? 1 : -1;
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        try {
            a63.k = f6 + (float)n7 * this.field_146297_k.func_193989_ak();
            a6 a64 = this;
            a6 a65 = a64;
            f5 = a64.d;
            n6 = n2 > this.field_146294_l / 2 ? 1 : -1;
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        try {
            a65.d = f5 + (float)n6 * this.field_146297_k.func_193989_ak();
            a6 a66 = this;
            a6 a67 = a66;
            f4 = a66.e;
            n5 = n3 < this.field_146295_m / 2 - 1 ? 1 : -1;
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        try {
            a67.e = f4 + (float)n5 * this.field_146297_k.func_193989_ak();
            a6 a68 = this;
            a6 a69 = a68;
            f3 = a68.l;
            n4 = n3 > this.field_146295_m / 2 ? 1 : -1;
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        try {
            a69.l = f3 + (float)n4 * this.field_146297_k.func_193989_ak();
            this.k = b1.b(this.k, 0.0f, 1.0f);
            this.d = b1.b(this.d, 0.0f, 1.0f);
            this.e = b1.b(this.e, 0.0f, 1.0f);
            this.l = b1.b(this.l, 0.0f, 1.0f);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)((float)this.field_146294_l / 2.0f), (float)((float)this.field_146295_m / 2.0f), (float)0.0f);
            GlStateManager.func_179152_a((float)f7, (float)f7, (float)f7);
            this.field_146297_k.field_71446_o.func_110577_a(i);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)(1.0f + this.k * 0.5f), (float)(1.0f + this.k * 0.5f), (float)1.0f);
            this.func_175174_a(-62.0f + f8 - this.k * 15.0f, f8 - 32.0f, 0, 0, 64, 64);
            this.func_175174_a(-62.0f + f8 - this.k * 15.0f, f8 - 32.0f, 64, 128, 64, 64);
            GlStateManager.func_179121_F();
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)(1.0f - this.d), (float)(1.0f - this.d), (float)1.0f);
            this.func_175174_a(-2.0f - f8 + this.d * 32.0f, -f8 - 32.0f, 0, 0, 64, 64);
            this.func_175174_a(-2.0f - f8 + this.d * 32.0f, -f8 - 32.0f, 0, 128, 64, 64);
            GlStateManager.func_179121_F();
            if (this.d > 0.0f) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a((float)(-1.0f + this.d + 1.0f + this.e * 0.5f), (float)(-1.0f + this.d + 1.0f + this.e * 0.5f), (float)1.0f);
                this.func_175174_a(-2.0f - f8 + this.e * 5.0f, -f8 - 64.0f - this.e * 5.0f / 2.0f, 0, 0, 64, 64);
                this.func_175174_a(-2.0f - f8 + this.e * 5.0f, -f8 - 64.0f - this.e * 5.0f / 2.0f, 128, 128, 64, 64);
                GlStateManager.func_179121_F();
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a((float)(-1.0f + this.d + 1.0f + this.l * 0.5f), (float)(-1.0f + this.d + 1.0f + this.l * 0.5f), (float)1.0f);
                this.func_175174_a(-2.0f - f8 + this.l * 5.0f, -f8 + this.l * 5.0f / 2.0f, 0, 0, 64, 64);
                this.func_175174_a(-2.0f - f8 + this.l * 5.0f, -f8 + this.l * 5.0f / 2.0f, 192, 128, 64, 64);
                GlStateManager.func_179121_F();
            }
        }
        catch (NullPointerException nullPointerException) {
            throw a6.a(nullPointerException);
        }
        GlStateManager.func_179121_F();
        GL11.glDisable((int)3042);
    }

    double a(double d2) {
        double d3 = 1.70158;
        double d4 = d3 + 1.0;
        return 1.0 + d4 * Math.pow(d2 - 1.0, 3.0) + d3 * Math.pow(d2 - 1.0, 2.0);
    }

    public boolean func_73868_f() {
        return false;
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

