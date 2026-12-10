/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ar_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.av_0;
import com.schnurritv.sexmod.c9;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class cB
extends GuiContainer {
    static final ResourceLocation c = new ResourceLocation("sexmod", "textures/gui/girlinventory.png");
    UUID d;
    c9 b;
    UUID a;

    public cB(c9 c92, InventoryPlayer inventoryPlayer, UUID uUID) {
        super((Container)new av_0(c92, inventoryPlayer, uUID));
        this.d = uUID;
        this.b = c92;
        this.a = inventoryPlayer.field_70458_d.getPersistentID();
    }

    public void func_73863_a(int n2, int n3, float f2) {
        this.func_146276_q_();
        super.func_73863_a(n2, n3, f2);
        this.func_191948_b(n2, n3);
    }

    public void func_146281_b() {
        super.func_146281_b();
        for (av_0 av_02 : av_0.c) {
            if (!av_02.a.equals(this.d)) continue;
            Object[] objectArray = new ItemStack[43];
            Minecraft.func_71410_x().field_71439_g.field_71071_by.field_70462_a.toArray(objectArray);
            objectArray[36] = av_02.func_75139_a(0).func_75211_c();
            objectArray[37] = av_02.func_75139_a(1).func_75211_c();
            objectArray[38] = av_02.func_75139_a(2).func_75211_c();
            objectArray[39] = av_02.func_75139_a(3).func_75211_c();
            objectArray[40] = av_02.func_75139_a(4).func_75211_c();
            objectArray[41] = av_02.func_75139_a(5).func_75211_c();
            objectArray[42] = av_02.func_75139_a(6).func_75211_c();
            at_0.a.sendToServer((IMessage)new ar_0(this.b.A(), this.a, (ItemStack[])objectArray));
        }
    }

    protected void func_146976_a(float f2, int n2, int n3) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(c);
        this.func_73729_b(this.field_146294_l / 2 - 88, this.field_146295_m / 2 - 7 - 24, 80, 142, 176, 114);
    }
}

