/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aM;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bs;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/*
 * Renamed from com.schnurritv.sexmod.a
 */
public class a_0
extends GuiScreen {
    final bi n;
    final EntityPlayer f;
    final String[] k;
    @Nullable
    final ItemStack[] h;
    static final ResourceLocation m = new ResourceLocation("sexmod", "textures/gui/girlinventory.png");
    EntityDataManager a;
    final boolean l;
    float c = 0.0f;
    float b = 0.0f;
    String[] i = new String[]{"action.names.followme", "action.names.stopfollowme", "action.names.gohome", "action.names.setnewhome", "action.names.equipment"};
    int[] e = new int[]{0, 0, 0, 0, 0};
    int[] d = new int[]{64, 80, 47, 32, 96};
    int[] j = new int[]{4, 4, 5, 5, 4};
    int[] g = new int[]{50, 90, 50, 80, 60};

    public a_0(bi bi2, EntityPlayer entityPlayer) {
        this.n = bi2;
        this.f = entityPlayer;
        this.k = new String[0];
        this.h = new ItemStack[0];
        this.l = true;
        this.a = bi2.func_184212_Q();
    }

    public a_0(bi bi2, EntityPlayer entityPlayer, String[] stringArray, @Nullable ItemStack[] itemStackArray, boolean bl2) {
        this.n = bi2;
        this.f = entityPlayer;
        this.k = stringArray;
        this.h = itemStackArray;
        this.l = bl2;
        this.a = bi2.func_184212_Q();
    }

    public boolean func_73868_f() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_146281_b() {
        super.func_146281_b();
        this.n.y();
    }

    protected void func_146284_a(GuiButton guiButton) {
        block16: {
            try {
                block15: {
                    try {
                        try {
                            try {
                                if (guiButton.field_146127_k < 5 || this.h == null) break block15;
                            }
                            catch (RuntimeException runtimeException) {
                                throw a_0.a(runtimeException);
                            }
                            if (this.h[guiButton.field_146127_k - 5] == null) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw a_0.a(runtimeException);
                        }
                        if (!this.f.field_71075_bZ.field_75098_d) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        throw a_0.a(runtimeException);
                    }
                }
                this.a(guiButton);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw a_0.a(runtimeException);
            }
        }
        for (ItemStack itemStack : this.f.field_71071_by.field_70462_a) {
            try {
                try {
                    try {
                        if (!itemStack.func_77973_b().equals(this.h[guiButton.field_146127_k - 5].func_77973_b()) || itemStack.func_190916_E() < this.h[guiButton.field_146127_k - 5].func_190916_E()) continue;
                    }
                    catch (RuntimeException runtimeException) {
                        throw a_0.a(runtimeException);
                    }
                    if (itemStack.func_77960_j() != this.h[guiButton.field_146127_k - 5].func_77960_j()) continue;
                }
                catch (RuntimeException runtimeException) {
                    throw a_0.a(runtimeException);
                }
                at_0.a.sendToServer((IMessage)new aM(this.f.getPersistentID(), this.h[guiButton.field_146127_k - 5]));
                this.a(guiButton);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw a_0.a(runtimeException);
            }
        }
        this.f.func_145747_a((ITextComponent)new TextComponentString("<" + this.n.func_70005_c_() + "> you cannot afford that..."));
        this.n.a(az_0.GIRLS_JENNY_SADOH[1]);
    }

    void a(GuiButton guiButton) {
        String string = guiButton.field_146127_k < 5 ? this.i[guiButton.field_146127_k] : this.k[guiButton.field_146127_k - 5];
        this.n.a(string, this.f.getPersistentID());
        Minecraft.func_71410_x().field_71439_g.func_71053_j();
    }

    public void func_73863_a(int n2, int n3, float f2) {
        super.func_73863_a(n2, n3, f2);
        this.field_146292_n.clear();
        ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
        int n4 = scaledResolution.func_78326_a();
        int n5 = scaledResolution.func_78328_b();
        try {
            this.c = Math.min(1.0f, this.c + this.field_146297_k.func_193989_ak() / 5.0f);
            if (this.c == 1.0f) {
                this.b = Math.min(1.0f, this.b + this.field_146297_k.func_193989_ak() / 5.0f);
            }
        }
        catch (RuntimeException runtimeException) {
            throw a_0.a(runtimeException);
        }
        int n6 = (int)b1.a(115.0f, 161.0f, this.b);
        int n7 = (int)b1.a(91.0f, 137.0f, this.b);
        int n8 = (int)b1.a(-30.0f, 120.0f, this.c);
        int n9 = 70;
        int n10 = 52;
        int n11 = 68;
        int n12 = 5;
        while (true) {
            block17: {
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (n12 >= this.k.length + 5) break;
                                    if (!(this.b > 0.0f)) break block17;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw a_0.a(runtimeException);
                                }
                                if (this.h == null) break block17;
                            }
                            catch (RuntimeException runtimeException) {
                                throw a_0.a(runtimeException);
                            }
                            if (this.h[n12 - 5] == null) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw a_0.a(runtimeException);
                        }
                        if (this.h[n12 - 5].func_190916_E() == 0) break block17;
                    }
                    catch (RuntimeException runtimeException) {
                        throw a_0.a(runtimeException);
                    }
                    this.field_73735_i = -300.0f;
                    this.field_146296_j.field_77023_b = -300.0f;
                    this.a(Arrays.asList(this.h[n12 - 5].func_190916_E() + "x    "), n4 - n6, n5 - n10, this.field_146289_q);
                    this.field_146296_j.func_175042_a(this.h[n12 - 5], n4 - n7, n5 - n11);
                    this.field_73735_i = 0.0f;
                    this.field_146296_j.field_77023_b = 0.0f;
                }
                catch (RuntimeException runtimeException) {
                    throw a_0.a(runtimeException);
                }
            }
            this.field_146292_n.add(new GuiButton(n12, n4 - n8, n5 - n9, 100, 20, I18n.func_135052_a((String)this.k[n12 - 5], (Object[])new Object[0])));
            n9 += 30;
            n10 += 30;
            n11 += 30;
            ++n12;
        }
        try {
            if (this.l) {
                this.a(n2, n3);
            }
        }
        catch (RuntimeException runtimeException) {
            throw a_0.a(runtimeException);
        }
    }

    void a(int n2, int n3) {
        boolean bl2;
        int n4 = (int)b1.a(-30.0f, 120.0f, this.c);
        try {
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.K), n4 - 105, 68);
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.N), n4 - 105, 87);
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.G), n4 - 105, 109);
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.T), n4 - 105, 127);
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.Q), n4 - 105, 146);
            this.field_146296_j.func_175042_a((ItemStack)this.a.func_187225_a(bs.S), n4 - 105, 166);
            if (this.b == 0.0f) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a_0.a(runtimeException);
        }
        try {
            bl2 = !((String)this.a.func_187225_a(bi.h)).equals("");
        }
        catch (RuntimeException runtimeException) {
            throw a_0.a(runtimeException);
        }
        boolean bl3 = bl2;
        int n5 = 35;
        int n6 = 70;
        int n7 = 0;
        while (true) {
            String string;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12;
            GuiButton guiButton;
            GuiButton guiButton2;
            List list;
            block28: {
                block27: {
                    block26: {
                        block25: {
                            try {
                                try {
                                    if (n7 >= 5) break;
                                    if (n7 != 0) break block25;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw a_0.a(runtimeException);
                                }
                                if (!bl3) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw a_0.a(runtimeException);
                            }
                            n7 = 1;
                            break block26;
                        }
                        try {
                            if (n7 != 1 || bl3) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw a_0.a(runtimeException);
                        }
                        n7 = 2;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (n2 < n5 || n2 > n5 + 23 + this.e[n7]) break block27;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw a_0.a(runtimeException);
                                }
                                if (n3 < n6) break block27;
                            }
                            catch (RuntimeException runtimeException) {
                                throw a_0.a(runtimeException);
                            }
                            if (n3 > n6 + 20) break block27;
                        }
                        catch (RuntimeException runtimeException) {
                            throw a_0.a(runtimeException);
                        }
                        this.e[n7] = Math.min(this.g[n7], this.e[n7] + 7);
                        break block28;
                    }
                    catch (RuntimeException runtimeException) {
                        throw a_0.a(runtimeException);
                    }
                }
                this.e[n7] = Math.max(0, this.e[n7] - 7);
            }
            StringBuilder stringBuilder = new StringBuilder(I18n.func_135052_a((String)this.i[n7], (Object[])new Object[0]));
            try {
                for (int j = 0; j < this.j[n7]; ++j) {
                    stringBuilder.append(" ");
                }
            }
            catch (RuntimeException runtimeException) {
                throw a_0.a(runtimeException);
            }
            try {
                GuiButton guiButton3;
                this.field_146297_k.field_71446_o.func_110577_a(m);
                this.func_73729_b(this.e[n7] + n5 - 18 + (int)b1.a(0.0f, 23.0f, this.b), n6 + 2, this.d[n7], 0, 16, 16);
                list = this.field_146292_n;
                guiButton2 = guiButton3;
                guiButton = guiButton3;
                n12 = n7;
                n11 = n5 + 1;
                n10 = n6;
                n9 = (int)(b1.a(0.0f, 23.0f, this.b) + (float)this.e[n7]);
                n8 = 20;
                string = this.e[n7] <= 14 ? "" : stringBuilder.toString();
            }
            catch (RuntimeException runtimeException) {
                throw a_0.a(runtimeException);
            }
            guiButton2(n12, n11, n10, n9, n8, string);
            list.add(guiButton);
            n6 += 30;
            ++n7;
        }
        this.field_146297_k.field_71446_o.func_110577_a(m);
        this.func_73729_b(n4 - 113, 60, 0, 0, 32, 130);
    }

    void a(List<String> list, int n2, int n3, FontRenderer fontRenderer) {
        int n4;
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        int n5 = 0;
        for (String string : list) {
            n4 = this.field_146289_q.func_78256_a(string);
            if (n4 <= n5) continue;
            n5 = n4;
        }
        int n6 = n2 + 12;
        int n7 = n3 - 12;
        n4 = 8;
        if (list.size() > 1) {
            n4 += 2 + (list.size() - 1) * 10;
        }
        if (n6 + n5 > this.field_146294_l) {
            n6 -= 28 + n5;
        }
        if (n7 + n4 + 6 > this.field_146295_m) {
            n7 = this.field_146295_m - n4 - 6;
        }
        this.func_73733_a(n6 - 3, n7 - 4, n6 + n5 + 3, n7 - 3, -267386864, -267386864);
        this.func_73733_a(n6 - 3, n7 + n4 + 3, n6 + n5 + 3, n7 + n4 + 4, -267386864, -267386864);
        this.func_73733_a(n6 - 3, n7 - 3, n6 + n5 + 3, n7 + n4 + 3, -267386864, -267386864);
        this.func_73733_a(n6 - 4, n7 - 3, n6 - 3, n7 + n4 + 3, -267386864, -267386864);
        this.func_73733_a(n6 + n5 + 3, n7 - 3, n6 + n5 + 4, n7 + n4 + 3, -267386864, -267386864);
        this.func_73733_a(n6 - 3, n7 - 3 + 1, n6 - 3 + 1, n7 + n4 + 3 - 1, 0x505000FF, 1344798847);
        this.func_73733_a(n6 + n5 + 2, n7 - 3 + 1, n6 + n5 + 3, n7 + n4 + 3 - 1, 0x505000FF, 1344798847);
        this.func_73733_a(n6 - 3, n7 - 3, n6 + n5 + 3, n7 - 3 + 1, 0x505000FF, 0x505000FF);
        this.func_73733_a(n6 - 3, n7 + n4 + 2, n6 + n5 + 3, n7 + n4 + 3, 1344798847, 1344798847);
        for (int j = 0; j < list.size(); ++j) {
            String string = list.get(j);
            try {
                this.field_146289_q.func_175063_a(string, (float)n6, (float)n7, -1);
                if (j == 0) {
                    n7 += 2;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a_0.a(runtimeException);
            }
            n7 += 10;
        }
        GlStateManager.func_179145_e();
        RenderHelper.func_74519_b();
        GlStateManager.func_179091_B();
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

