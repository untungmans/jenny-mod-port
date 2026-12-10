/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.N;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b9;
import com.schnurritv.sexmod.b_;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.c;
import com.schnurritv.sexmod.cc_0;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class b8
extends GuiScreen {
    cc_0 b;
    EntityPlayer d;
    boolean c;
    static final ResourceLocation a = new ResourceLocation("sexmod", "textures/gui/girlinventory.png");
    double e = 0.0;

    public b8(cc_0 cc_02, EntityPlayer entityPlayer) {
        this.b = cc_02;
        this.d = entityPlayer;
        this.c = !"".equals(cc_02.func_184212_Q().func_187225_a(bi.h));
    }

    public boolean func_73868_f() {
        return false;
    }

    public void func_73863_a(int n2, int n3, float f2) {
        String string;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        GuiButton guiButton;
        GuiButton guiButton2;
        List list;
        super.func_73863_a(n2, n3, f2);
        this.field_146292_n.clear();
        ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
        int n9 = scaledResolution.func_78326_a();
        try {
            GuiButton guiButton3;
            this.e = Math.min(1.0, this.e + (double)(this.field_146297_k.func_193989_ak() / 5.0f));
            list = this.field_146292_n;
            guiButton2 = guiButton3;
            guiButton = guiButton3;
            n8 = 0;
            n7 = n9 / 2 - 119 + (int)(100.0 - 100.0 * this.e);
            n6 = 30;
            n5 = (int)(this.e * 100.0);
            n4 = 20;
            string = this.c ? I18n.func_135052_a((String)"action.names.stopfollowme", (Object[])new Object[0]) : I18n.func_135052_a((String)"action.names.followme", (Object[])new Object[0]);
        }
        catch (RuntimeException runtimeException) {
            throw b8.a(runtimeException);
        }
        guiButton2(n8, n7, n6, n5, n4, string);
        list.add(guiButton);
        this.field_146292_n.add(new GuiButton(1, n9 / 2 + 19, 30, (int)(this.e * 100.0), 20, I18n.func_135052_a((String)"action.names.gohome", (Object[])new Object[0])));
        this.field_146297_k.field_71446_o.func_110577_a(a);
        this.func_73729_b(n9 / 2 - 7, 61 - (int)(15.0 - this.e * 15.0), 32, 0, 15, 15);
        this.field_146292_n.add(new GuiButton(2, n9 / 2 - 10, 59 - (int)(15.0 - this.e * 15.0), 20, 20, ""));
        this.func_73729_b(n9 / 2 - 20, 20, (Boolean)this.b.func_184212_Q().func_187225_a(cc_0.H) != false ? 0 : 40, 130, 40, 40);
    }

    protected void func_73864_a(int n2, int n3, int n4) throws IOException {
        block10: {
            ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
            int n5 = scaledResolution.func_78326_a();
            try {
                try {
                    try {
                        try {
                            try {
                                if (!((Boolean)this.b.func_184212_Q().func_187225_a(cc_0.H)).booleanValue() || n2 < n5 / 2 - 20) break block10;
                            }
                            catch (IOException iOException) {
                                throw b8.a(iOException);
                            }
                            if (n2 > n5 / 2 + 20) break block10;
                        }
                        catch (IOException iOException) {
                            throw b8.a(iOException);
                        }
                        if (n3 < 20) break block10;
                    }
                    catch (IOException iOException) {
                        throw b8.a(iOException);
                    }
                    if (n3 > 60) break block10;
                }
                catch (IOException iOException) {
                    throw b8.a(iOException);
                }
                at_0.a.sendToServer((IMessage)new b_(this.b.A(), this.d.getPersistentID()));
                this.func_146281_b();
            }
            catch (IOException iOException) {
                throw b8.a(iOException);
            }
        }
        super.func_73864_a(n2, n3, n4);
    }

    protected void func_146284_a(GuiButton guiButton) throws IOException {
        block12: {
            boolean bl2;
            block14: {
                block13: {
                    try {
                        try {
                            super.func_146284_a(guiButton);
                            if (guiButton.field_146127_k != 0) break block12;
                            if (!this.c) break block13;
                        }
                        catch (IOException iOException) {
                            throw b8.a(iOException);
                        }
                        at_0.a.sendToServer((IMessage)new c(this.b.A(), "master", ""));
                        this.d.func_145747_a((ITextComponent)new TextComponentString(I18n.func_135052_a((String)"bee.dialogue.sad", (Object[])new Object[0])));
                        break block14;
                    }
                    catch (IOException iOException) {
                        throw b8.a(iOException);
                    }
                }
                at_0.a.sendToServer((IMessage)new c(this.b.A(), "master", this.d.getPersistentID().toString()));
                this.d.func_145747_a((ITextComponent)new TextComponentString(I18n.func_135052_a((String)"bee.dialogue.exited", (Object[])new Object[0])));
            }
            try {
                b8 b82 = this;
                bl2 = !this.c;
            }
            catch (IOException iOException) {
                throw b8.a(iOException);
            }
            b82.c = bl2;
            this.d.func_71053_j();
        }
        try {
            if (guiButton.field_146127_k == 1) {
                at_0.a.sendToServer((IMessage)new N(this.b.A()));
                this.d.func_71053_j();
            }
        }
        catch (IOException iOException) {
            throw b8.a(iOException);
        }
        try {
            if (guiButton.field_146127_k == 2) {
                at_0.a.sendToServer((IMessage)new b9(this.b.A(), new Vec3d(this.b.field_70165_t, this.b.field_70163_u, this.b.field_70161_v)));
                this.d.func_71053_j();
                this.d.func_145747_a((ITextComponent)new TextComponentString(I18n.func_135052_a((String)"bee.dialogue.home", (Object[])new Object[0])));
            }
        }
        catch (IOException iOException) {
            throw b8.a(iOException);
        }
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

