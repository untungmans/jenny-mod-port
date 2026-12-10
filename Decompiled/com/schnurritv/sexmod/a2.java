/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a7;
import com.schnurritv.sexmod.ar_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b4;
import com.schnurritv.sexmod.bi;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class a2
extends GuiContainer {
    private static final ResourceLocation e = new ResourceLocation("textures/gui/container/generic_54.png");
    private final IInventory f;
    private final IInventory g;
    private final int c;
    UUID a;
    bi d;
    UUID b;

    public a2(EntityPlayer entityPlayer, bi bi2, UUID uUID) {
        super((Container)new b4((IInventory)entityPlayer.field_71071_by, (IInventory)bi2, entityPlayer, uUID));
        this.a = uUID;
        this.d = bi2;
        this.b = entityPlayer.getPersistentID();
        this.f = entityPlayer.field_71071_by;
        this.g = (IInventory)bi2;
        this.field_146291_p = false;
        this.c = ((IInventory)bi2).func_70302_i_() / 9;
        this.field_147000_g = 114 + this.c * 18;
    }

    public void func_73863_a(int n2, int n3, float f2) {
        this.func_146276_q_();
        super.func_73863_a(n2, n3, f2);
        this.func_191948_b(n2, n3);
    }

    protected void func_146979_b(int n2, int n3) {
        this.field_146289_q.func_78276_b(this.d.P(), 8, 6, 0x404040);
        this.field_146289_q.func_78276_b(this.f.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_146976_a(float f2, int n2, int n3) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(e);
        int n4 = (this.field_146294_l - this.field_146999_f) / 2;
        int n5 = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(n4, n5, 0, 0, this.field_146999_f, this.c * 18 + 17);
        this.func_73729_b(n4, n5 + this.c * 18 + 17, 0, 126, this.field_146999_f, 96);
    }

    public void func_146281_b() {
        super.func_146281_b();
        for (a7 a72 : a7.b) {
            if (!a72.d.equals(this.a)) continue;
            Object[] objectArray = new ItemStack[63];
            Minecraft.func_71410_x().field_71439_g.field_71071_by.field_70462_a.toArray(objectArray);
            try {
                for (int j = 0; j < 27; ++j) {
                    objectArray[j + 36] = a72.func_75139_a(j).func_75211_c();
                }
            }
            catch (RuntimeException runtimeException) {
                throw a2.a(runtimeException);
            }
            at_0.a.sendToServer((IMessage)new ar_0(this.d.A(), this.b, (ItemStack[])objectArray));
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

