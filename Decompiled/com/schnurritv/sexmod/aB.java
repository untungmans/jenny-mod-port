/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.BlockChest
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.L;
import com.schnurritv.sexmod.aF;
import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.ac_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bU;
import com.schnurritv.sexmod.bs_0;
import com.schnurritv.sexmod.o_0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockLog;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.lwjgl.opengl.GL11;

public class aB
extends GuiScreen {
    static final float g = 100.0f;
    static final float h = 15.0f;
    static final float n = 0.5f;
    static final ResourceLocation c = new ResourceLocation("sexmod", "textures/gui/command.png");
    static final HashSet<Material> f = new HashSet<Material>(Arrays.asList(Material.field_151571_B, Material.field_151576_e, Material.field_151595_p, Material.field_151578_c));
    public static boolean b = false;
    float l = 0.0f;
    float d = 0.0f;
    float i = 0.0f;
    float a = 0.0f;
    float e = 0.0f;
    IBlockState k;
    BlockPos m;
    EnumFacing j;

    public aB() {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            this.m = minecraft.field_71476_x.func_178782_a();
            this.j = minecraft.field_71476_x.field_178784_b == null ? EnumFacing.NORTH : minecraft.field_71476_x.field_178784_b.func_176734_d();
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (this.m == null) {
                this.m = BlockPos.field_177992_a;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        this.k = minecraft.field_71441_e.func_180495_p(this.m);
    }

    public void func_146281_b() {
        super.func_146281_b();
        List<Float> list = Arrays.asList(Float.valueOf(this.d), Float.valueOf(this.i), Float.valueOf(this.a), Float.valueOf(this.e));
        float f2 = Collections.max(list).floatValue();
        try {
            if (f2 == 0.0f) {
                return;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (this.d == f2) {
                this.a();
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (this.i == f2) {
                this.e();
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (this.a == f2) {
                this.c();
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (this.e == f2) {
                this.b();
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
    }

    void a() {
        block6: {
            boolean bl2;
            BlockPos blockPos;
            aR aR2;
            aR aR3;
            SimpleNetworkWrapper simpleNetworkWrapper;
            block8: {
                block7: {
                    IBlockState iBlockState = this.field_146297_k.field_71441_e.func_180495_p(this.m);
                    try {
                        try {
                            aR aR4;
                            try {
                                if (!(iBlockState.func_177230_c() instanceof BlockBed) && !(iBlockState.func_177230_c() instanceof BlockChest)) break block6;
                            }
                            catch (NullPointerException nullPointerException) {
                                throw aB.a(nullPointerException);
                            }
                            simpleNetworkWrapper = at_0.a;
                            aR3 = aR4;
                            aR2 = aR4;
                            blockPos = this.m;
                            if (ac_0.b(this.m)) break block7;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                        bl2 = true;
                        break block8;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw aB.a(nullPointerException);
                    }
                }
                bl2 = false;
            }
            aR3(blockPos, bl2);
            simpleNetworkWrapper.sendToServer((IMessage)aR2);
        }
    }

    void e() {
        boolean bl2;
        aF aF2;
        aF aF3;
        SimpleNetworkWrapper simpleNetworkWrapper;
        try {
            aF aF4;
            simpleNetworkWrapper = at_0.a;
            aF3 = aF4;
            aF2 = aF4;
            bl2 = !b;
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        aF3(bl2);
        simpleNetworkWrapper.sendToServer((IMessage)aF2);
    }

    void c() {
        bs_0.a();
    }

    void b() {
        block10: {
            Object[] objectArray;
            block11: {
                block8: {
                    block9: {
                        Block block = this.k.func_177230_c();
                        try {
                            try {
                                if (!(block instanceof BlockLog)) break block8;
                                if (!ac_0.b(this.m)) break block9;
                            }
                            catch (NullPointerException nullPointerException) {
                                throw aB.a(nullPointerException);
                            }
                            at_0.a.sendToServer((IMessage)new L(this.m));
                            return;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                    }
                    at_0.a.sendToServer((IMessage)new o_0(this.m));
                }
                objectArray = this.d();
                try {
                    try {
                        if (objectArray == null) break block10;
                        if (!ac_0.b(this.m)) break block11;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw aB.a(nullPointerException);
                    }
                    at_0.a.sendToServer((IMessage)new L(this.m));
                    return;
                }
                catch (NullPointerException nullPointerException) {
                    throw aB.a(nullPointerException);
                }
            }
            at_0.a.sendToServer((IMessage)new bU((BlockPos)objectArray[0], (EnumFacing)objectArray[1]));
        }
    }

    @Nullable
    Object[] d() {
        Material material = this.field_146297_k.field_71441_e.func_180495_p(this.m).func_185904_a();
        EntityPlayerSP entityPlayerSP = this.field_146297_k.field_71439_g;
        try {
            if (!f.contains(material)) {
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        try {
            if (entityPlayerSP.func_180425_c().func_177956_o() > this.m.func_177956_o()) {
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        BlockPos blockPos = this.m;
        while (this.field_146297_k.field_71441_e.func_180495_p(blockPos.func_177977_b().func_177971_a(this.j.func_176734_d().func_176730_m())).func_177230_c() == Blocks.field_150350_a) {
            blockPos = blockPos.func_177977_b();
        }
        try {
            if (this.m.func_177956_o() - blockPos.func_177956_o() > 3) {
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw aB.a(nullPointerException);
        }
        return new Object[]{blockPos, this.j};
    }

    public void func_73863_a(int n2, int n3, float f2) {
        block60: {
            boolean bl2;
            float f3;
            block61: {
                boolean bl3;
                Block block;
                block58: {
                    boolean bl4;
                    block59: {
                        int n4;
                        float f4;
                        float f5;
                        block57: {
                            block56: {
                                int n5;
                                float f6;
                                block55: {
                                    block54: {
                                        int n6;
                                        float f7;
                                        block53: {
                                            block52: {
                                                int n7;
                                                float f8;
                                                block51: {
                                                    block50: {
                                                        super.func_73863_a(n2, n3, f2);
                                                        GL11.glEnable((int)3042);
                                                        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
                                                        GL11.glBlendFunc((int)770, (int)771);
                                                        try {
                                                            this.l = Math.min(1.0f, this.l + this.field_146297_k.func_193989_ak() / 5.0f);
                                                        }
                                                        catch (NullPointerException nullPointerException) {
                                                            // empty catch block
                                                        }
                                                        f5 = (float)this.a((double)this.l);
                                                        f3 = (1.0f - f5) * 100.0f;
                                                        try {
                                                            try {
                                                                aB aB2 = this;
                                                                aB aB3 = aB2;
                                                                f8 = aB2.d;
                                                                if (n2 >= this.field_146294_l / 2 || n3 <= this.field_146295_m / 2) break block50;
                                                            }
                                                            catch (NullPointerException nullPointerException) {
                                                                throw aB.a(nullPointerException);
                                                            }
                                                            n7 = 1;
                                                            break block51;
                                                        }
                                                        catch (NullPointerException nullPointerException) {
                                                            throw aB.a(nullPointerException);
                                                        }
                                                    }
                                                    n7 = -1;
                                                }
                                                try {
                                                    try {
                                                        aB3.d = f8 + (float)n7 * this.field_146297_k.func_193989_ak();
                                                        aB aB4 = this;
                                                        aB aB5 = aB4;
                                                        f7 = aB4.i;
                                                        if (n2 >= this.field_146294_l / 2 || n3 >= this.field_146295_m / 2) break block52;
                                                    }
                                                    catch (NullPointerException nullPointerException) {
                                                        throw aB.a(nullPointerException);
                                                    }
                                                    n6 = 1;
                                                    break block53;
                                                }
                                                catch (NullPointerException nullPointerException) {
                                                    throw aB.a(nullPointerException);
                                                }
                                            }
                                            n6 = -1;
                                        }
                                        try {
                                            try {
                                                aB5.i = f7 + (float)n6 * this.field_146297_k.func_193989_ak();
                                                aB aB6 = this;
                                                aB aB7 = aB6;
                                                f6 = aB6.a;
                                                if (n2 <= this.field_146294_l / 2 || n3 <= this.field_146295_m / 2) break block54;
                                            }
                                            catch (NullPointerException nullPointerException) {
                                                throw aB.a(nullPointerException);
                                            }
                                            n5 = 1;
                                            break block55;
                                        }
                                        catch (NullPointerException nullPointerException) {
                                            throw aB.a(nullPointerException);
                                        }
                                    }
                                    n5 = -1;
                                }
                                try {
                                    try {
                                        aB7.a = f6 + (float)n5 * this.field_146297_k.func_193989_ak();
                                        aB aB8 = this;
                                        aB aB9 = aB8;
                                        f4 = aB8.e;
                                        if (n2 <= this.field_146294_l / 2 || n3 >= this.field_146295_m / 2) break block56;
                                    }
                                    catch (NullPointerException nullPointerException) {
                                        throw aB.a(nullPointerException);
                                    }
                                    n4 = 1;
                                    break block57;
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw aB.a(nullPointerException);
                                }
                            }
                            n4 = -1;
                        }
                        try {
                            aB9.e = f4 + (float)n4 * this.field_146297_k.func_193989_ak();
                            this.d = b1.b(this.d, 0.0f, 1.0f);
                            this.i = b1.b(this.i, 0.0f, 1.0f);
                            this.a = b1.b(this.a, 0.0f, 1.0f);
                            this.e = b1.b(this.e, 0.0f, 1.0f);
                            GlStateManager.func_179094_E();
                            GlStateManager.func_179109_b((float)((float)this.field_146294_l / 2.0f), (float)((float)this.field_146295_m / 2.0f), (float)0.0f);
                            GlStateManager.func_179152_a((float)f5, (float)f5, (float)f5);
                            this.field_146297_k.field_71446_o.func_110577_a(c);
                            GlStateManager.func_179094_E();
                            GlStateManager.func_179152_a((float)(1.0f + this.i * 0.5f), (float)(1.0f + this.i * 0.5f), (float)1.0f);
                            this.func_175174_a(-62.0f + f3 - this.i * 15.0f, -62.0f + f3 - this.i * 15.0f, 0, 0, 64, 64);
                            this.b(f3);
                            if (b) {
                                this.func_175174_a(-62.0f + f3 - this.i * 15.0f, -62.0f + f3 - this.i * 15.0f, 128, 64, 64, 64);
                            }
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                        try {
                            GlStateManager.func_179121_F();
                            GlStateManager.func_179094_E();
                            GlStateManager.func_179152_a((float)(1.0f + this.a * 0.5f), (float)(1.0f + this.a * 0.5f), (float)1.0f);
                            this.func_175174_a(-2.0f - f3 + this.a * 15.0f, -2.0f - f3 + this.a * 15.0f, 0, 0, 64, 64);
                            this.f(f3);
                            if (bs_0.b()) {
                                this.func_175174_a(-2.0f - f3 + this.a * 15.0f, -2.0f - f3 + this.a * 15.0f, 128, 64, 64, 64);
                            }
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                        GlStateManager.func_179121_F();
                        block = this.k.func_177230_c();
                        boolean bl5 = block instanceof BlockChest;
                        bl4 = block instanceof BlockBed;
                        try {
                            try {
                                try {
                                    if (!bl5 && !bl4) break block58;
                                }
                                catch (NullPointerException nullPointerException) {
                                    throw aB.a(nullPointerException);
                                }
                                GlStateManager.func_179094_E();
                                GlStateManager.func_179152_a((float)(1.0f + this.d * 0.5f), (float)(1.0f + this.d * 0.5f), (float)1.0f);
                                this.func_175174_a(-62.0f + f3 - this.d * 15.0f, -2.0f - f3 + this.d * 15.0f, 0, 0, 64, 64);
                                if (!bl5) break block59;
                            }
                            catch (NullPointerException nullPointerException) {
                                throw aB.a(nullPointerException);
                            }
                            this.d(f3);
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                    }
                    try {
                        if (bl4) {
                            this.c(f3);
                        }
                    }
                    catch (NullPointerException nullPointerException) {
                        throw aB.a(nullPointerException);
                    }
                    try {
                        if (ac_0.b(this.m)) {
                            this.func_175174_a(-62.0f + f3 - this.d * 15.0f, -2.0f - f3 + this.d * 15.0f, 128, 64, 64, 64);
                        }
                    }
                    catch (NullPointerException nullPointerException) {
                        throw aB.a(nullPointerException);
                    }
                    GlStateManager.func_179121_F();
                }
                boolean bl6 = block instanceof BlockLog;
                try {
                    bl3 = this.d() != null;
                }
                catch (NullPointerException nullPointerException) {
                    throw aB.a(nullPointerException);
                }
                bl2 = bl3;
                try {
                    try {
                        try {
                            if (!bl6 && !bl2) break block60;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw aB.a(nullPointerException);
                        }
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179152_a((float)(1.0f + this.e * 0.5f), (float)(1.0f + this.e * 0.5f), (float)1.0f);
                        this.func_175174_a(-2.0f - f3 + this.e * 15.0f, -62.0f + f3 - this.e * 15.0f, 0, 0, 64, 64);
                        if (!bl6) break block61;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw aB.a(nullPointerException);
                    }
                    this.a(f3);
                }
                catch (NullPointerException nullPointerException) {
                    throw aB.a(nullPointerException);
                }
            }
            try {
                if (bl2) {
                    this.e(f3);
                }
            }
            catch (NullPointerException nullPointerException) {
                throw aB.a(nullPointerException);
            }
            try {
                if (ac_0.b(this.m)) {
                    this.func_175174_a(-2.0f - f3 + this.e * 15.0f, -62.0f + f3 - this.e * 15.0f, 128, 64, 64, 64);
                }
            }
            catch (NullPointerException nullPointerException) {
                throw aB.a(nullPointerException);
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
        GL11.glDisable((int)3042);
    }

    void f(float f2) {
        this.func_175174_a(-2.0f - f2 + this.a * 15.0f, -2.0f - f2 + this.a * 15.0f, 192, 64, 64, 64);
    }

    void b(float f2) {
        this.func_175174_a(-62.0f + f2 - this.i * 15.0f, -62.0f + f2 - this.i * 15.0f, 64, 64, 64, 64);
    }

    void a(float f2) {
        this.func_175174_a(-2.0f - f2 + this.e * 15.0f, -62.0f + f2 - this.e * 15.0f, 64, 0, 64, 64);
    }

    void e(float f2) {
        this.func_175174_a(-2.0f - f2 + this.e * 15.0f, -62.0f + f2 - this.e * 15.0f, 128, 0, 64, 64);
    }

    void c(float f2) {
        this.func_175174_a(-62.0f + f2 - this.d * 15.0f, -2.0f - f2 + this.d * 15.0f, 0, 64, 64, 64);
    }

    void d(float f2) {
        this.func_175174_a(-62.0f + f2 - this.d * 15.0f, -2.0f - f2 + this.d * 15.0f, 192, 0, 64, 64);
    }

    double a(double d2) {
        double d3 = 1.70158;
        double d4 = d3 + 1.0;
        return 1.0 + d4 * Math.pow(d2 - 1.0, 3.0) + d3 * Math.pow(d2 - 1.0, 2.0);
    }

    protected void func_146286_b(int n2, int n3, int n4) {
        this.field_146297_k.field_71439_g.func_71053_j();
        super.func_146286_b(n2, n3, n4);
    }

    public boolean func_73868_f() {
        return false;
    }

    private static NullPointerException a(NullPointerException nullPointerException) {
        return nullPointerException;
    }
}

