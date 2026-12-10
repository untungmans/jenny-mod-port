/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$KeyInputEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.a8;
import com.schnurritv.sexmod.am_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bQ;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bt_0;
import com.schnurritv.sexmod.c8;
import com.schnurritv.sexmod.k_0;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class a4
extends GuiScreen {
    public static final ResourceLocation r = new ResourceLocation("sexmod", "textures/gui/clothing_icons.png");
    static final int i = 20;
    static final float g = 0.25f;
    int p = 0;
    int b = 0;
    float m = 0.0f;
    public static float l = 0.0f;
    protected static List<Integer> k = new ArrayList<Integer>();
    protected static int c = 0;
    protected static int t = 0;
    bi q;
    boolean h = false;
    bt_0 a;
    public static List<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> j = new ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>>();
    final UUID s;
    int d;
    int n;
    public boolean f = false;
    int e = 0;
    int o = 1;

    public a4(@Nonnull bi bi2) {
        Object object;
        this.field_146297_k = Minecraft.func_71410_x();
        this.s = bi2.A();
        k_0 k_02 = k_0.a((Entity)bi2);
        if (k_02 == null) {
            k_02 = k_0.JENNY;
        }
        try {
            object = k_02.npcClass.getConstructor(World.class);
            this.q = (bi)((Constructor)object).newInstance(this.field_146297_k.field_71441_e);
            this.q.j = true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.c();
        object = bi2.M();
        this.q.func_184212_Q().func_187227_b(bi.c, object);
        int n2 = 0;
        for (String string : this.q.K()) {
            Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry;
            block15: {
                bQ bQ2;
                block14: {
                    bQ2 = bk.g(string);
                    try {
                        if (bQ.CUSTOM_BONE.equals((Object)bQ2)) {
                            ++n2;
                        }
                    }
                    catch (Exception exception) {
                        throw a4.a(exception);
                    }
                    entry = null;
                    try {
                        if (!bQ.CUSTOM_BONE.equals((Object)bQ2) || n2 <= 1) break block14;
                    }
                    catch (Exception exception) {
                        throw a4.a(exception);
                    }
                    entry = a4.b(this.q);
                    break block15;
                }
                for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry2 : j) {
                    if (!entry2.getKey().equals((Object)bQ2)) continue;
                    entry = entry2;
                }
            }
            try {
                if (entry == null) {
                    continue;
                }
            }
            catch (Exception exception) {
                throw a4.a(exception);
            }
            j.remove(entry);
            int n3 = entry.getValue().getKey().indexOf(string);
            if (n3 == -1) {
                n3 = 0;
            }
            entry.getValue().setValue(n3);
            j.add(entry);
        }
    }

    public void func_146274_d() throws IOException {
        super.func_146274_d();
        this.a.func_178039_p();
    }

    public static HashSet<String> d() {
        HashSet<String> hashSet = new HashSet<String>();
        for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry : j) {
            try {
                if (entry.getValue().getKey().size() == 1) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
            Map.Entry<List<String>, Integer> entry2 = entry.getValue();
            List<String> list = entry2.getKey();
            Integer n2 = entry2.getValue();
            hashSet.add(list.get(n2));
        }
        return hashSet;
    }

    public static Map.Entry<bQ, Map.Entry<List<String>, Integer>> b(bi bi2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("cross");
        arrayList.addAll((Collection)bk.a(bi2).get((Object)bQ.CUSTOM_BONE));
        return new AbstractMap.SimpleEntry<bQ, Map.Entry<List<String>, Integer>>(bQ.CUSTOM_BONE, new AbstractMap.SimpleEntry(arrayList, 0));
    }

    void c() {
        j.clear();
        List<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> list = this.q.a(this.s);
        this.d = list.size();
        j.addAll(list);
        for (bQ bQ2 : bQ.values()) {
            try {
                if (bQ2 == bQ.GIRL_SPECIFIC) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
            ArrayList<String> object2 = new ArrayList<String>();
            object2.add("cross");
            j.add(new AbstractMap.SimpleEntry(bQ2, new AbstractMap.SimpleEntry(object2, 0)));
        }
        for (Map.Entry entry : bk.a(this.q).entrySet()) {
            Map.Entry<bQ, Map.Entry<List<String>, Integer>> object = null;
            for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry2 : j) {
                if (!((bQ)((Object)entry.getKey())).equals((Object)entry2.getKey())) continue;
                object = entry2;
            }
            try {
                if (object == null) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
            int n2 = j.indexOf(object);
            j.remove(object);
            object.getValue().getKey().addAll((Collection)entry.getValue());
            j.add(n2, object);
        }
    }

    public void func_73866_w_() {
        this.a = new bt_0(this.field_146297_k, this);
    }

    public void func_146280_a(Minecraft minecraft, int n2, int n3) {
        super.func_146280_a(minecraft, n2, n3);
        this.p = this.b(76.0f);
        this.b = this.a(89.0f);
        this.m = 90.0f;
    }

    boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        try {
            if (n2 < n4) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            if (n2 > n6) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            if (n3 < n5) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            if (n3 > n7) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        return true;
    }

    public void func_73863_a(int n2, int n3, float f2) {
        int n4;
        int n5;
        int n6;
        int n7;
        a4 a42;
        try {
            super.func_73863_a(n2, n3, f2);
            if (this.h) {
                l += b1.a(t, (float)c, f2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        this.b();
        this.field_146297_k.field_71446_o.func_110577_a(r);
        int n8 = this.p - this.b(15.0f);
        int n9 = this.b - 20;
        try {
            a42 = this;
            n7 = n8;
            n6 = n9;
            n5 = 100;
            n4 = this.a(n2, n3, n8, n9, n8 + 20, n9 + 20) ? 40 : 20;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            a42.func_73729_b(n7, n6, n5, n4, 20, 20);
            if (this.field_146297_k.func_147104_D() == null) {
                this.b(n8, n2, n3);
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        this.a(this.p, this.b, this.m, (EntityLivingBase)this.q, 1.2345679f);
        this.q.func_70071_h_();
        this.a.func_148128_a(n2, n3, f2);
    }

    void b(int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        a4 a42;
        int n9;
        int n10;
        int n11;
        int n12;
        a4 a43;
        int n13;
        int n14;
        int n15;
        int n16;
        a4 a44;
        int n17 = this.b - 40;
        try {
            a44 = this;
            n16 = n2;
            n15 = n17;
            n14 = 120;
            n13 = this.a(n3, n4, n2, n17, n2 + 20, n17 + 20) ? 40 : 20;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            a44.func_73729_b(n16, n15, n14, n13, 20, 20);
            a43 = this;
            n12 = n2;
            n11 = n17 -= 20;
            n10 = 20;
            n9 = this.a(n3, n4, n2, n17, n2 + 20, n17 + 20) ? 170 : 150;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            a43.func_73729_b(n12, n11, n10, n9, 20, 20);
            a42 = this;
            n8 = n2;
            n7 = n17 -= 20;
            n6 = 0;
            n5 = this.a(n3, n4, n2, n17, n2 + 20, n17 + 20) ? 170 : 150;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        a42.func_73729_b(n8, n7, n6, n5, 20, 20);
    }

    public boolean func_73868_f() {
        return false;
    }

    void a() {
        this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
        HashSet<String> hashSet = new HashSet<String>();
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry : j) {
            try {
                if (entry.getKey() == bQ.GIRL_SPECIFIC) {
                    arrayList.add(entry.getValue().getValue());
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
            Map.Entry<List<String>, Integer> entry2 = entry.getValue();
            Integer n2 = entry2.getValue();
            try {
                if (n2 == 0) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
            String string = entry2.getKey().get(n2);
            hashSet.add(string);
        }
        at_0.a.sendToServer((IMessage)new c8(bi.a(hashSet), this.s, arrayList));
        this.field_146297_k.field_71439_g.func_71053_j();
    }

    public void a(bQ bQ2, boolean bl2, int n2) {
        int n3;
        int n4;
        Object object;
        block20: {
            int n5;
            block19: {
                block22: {
                    int n6;
                    ArrayList<Integer> arrayList;
                    ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> arrayList2;
                    block23: {
                        block18: {
                            block21: {
                                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
                                arrayList2 = new ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>>();
                                arrayList = new ArrayList<Integer>();
                                int n7 = 0;
                                for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry : j) {
                                    try {
                                        if (entry.getKey().equals((Object)bQ2)) {
                                            arrayList2.add(entry);
                                            arrayList.add(n7);
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw a4.a(runtimeException);
                                    }
                                    ++n7;
                                }
                                try {
                                    if (arrayList2.size() == 0) {
                                        return;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw a4.a(runtimeException);
                                }
                                if (arrayList2.size() != 1) break block21;
                                object = (Map.Entry)arrayList2.get(0);
                                n4 = (Integer)arrayList.get(0);
                                break block22;
                            }
                            try {
                                if (this.d != 0 && n2 <= this.d - 1 + bQ.a()) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw a4.a(runtimeException);
                            }
                            n6 = n2 - (this.d + bQ.a());
                            break block23;
                        }
                        n6 = n2;
                    }
                    object = (Map.Entry)arrayList2.get(n6);
                    n4 = (Integer)arrayList.get(n6);
                }
                try {
                    if (object == null) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw a4.a(runtimeException);
                }
                Map.Entry entry = (Map.Entry)object.getValue();
                n3 = (Integer)entry.getValue();
                n5 = ((List)entry.getKey()).size();
                try {
                    if (!bl2) break block19;
                    if (++n3 < n5) break block20;
                }
                catch (RuntimeException runtimeException) {
                    throw a4.a(runtimeException);
                }
                n3 = 0;
                break block20;
            }
            if (--n3 < 0) {
                n3 = n5 - 1;
            }
        }
        j.set(n4, new AbstractMap.SimpleEntry(object.getKey(), new AbstractMap.SimpleEntry(((Map.Entry)object.getValue()).getKey(), n3)));
        ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> arrayList = new ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>>();
        for (Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry : j) {
            try {
                if (entry.getKey() != bQ.GIRL_SPECIFIC) continue;
                arrayList.add(entry);
            }
            catch (RuntimeException runtimeException) {
                throw a4.a(runtimeException);
            }
        }
        this.q.a(arrayList);
    }

    public void a(int n2, int n3, float f2, a8 a82) {
        this.a(n2, n3, f2, a82, 1.876945f);
    }

    public void a(a8 a82) {
        int n2;
        float f2;
        a8 a83;
        float f3;
        int n3;
        int n4;
        a4 a42;
        try {
            a42 = this;
            n4 = this.p;
            n3 = this.b;
            f3 = this.m;
            a83 = a82;
            f2 = 2.876945f;
            n2 = a82.d ? 1 : 0;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        a42.a(n4, n3, f3, a83, f2, n2);
    }

    public void a(String string, int n2, int n3) {
        this.func_146279_a(string, n2, n3);
    }

    protected void func_146273_a(int n2, int n3, int n4, long l2) {
        try {
            super.func_146273_a(n2, n3, n4, l2);
            if (n4 != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            if (n2 < this.field_146294_l / 2) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        int n5 = n2 - this.n;
        k.add(n5);
        this.n = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void func_73864_a(int n2, int n3, int n4) throws IOException {
        try {
            super.func_73864_a(n2, n3, n4);
            this.a.func_148179_a(n2, n3, n4);
            if (n4 != 0) {
                return;
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            throw a4.a(uRISyntaxException);
        }
        this.f = true;
        this.h = true;
        this.n = n2;
        int n5 = this.p - this.b(15.0f);
        int n6 = this.b - 20;
        try {
            if (this.a(n2, n3, n5, n6, n5 + 20, n6 + 20)) {
                this.a();
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            throw a4.a(uRISyntaxException);
        }
        try {
            if (this.field_146297_k.func_147104_D() != null) {
                return;
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            throw a4.a(uRISyntaxException);
        }
        n6 = this.b - 40;
        if (this.a(n2, n3, n5, n6, n5 + 20, n6 + 20)) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
            this.field_146297_k.field_71439_g.func_71053_j();
            int n7 = bk.a(true);
            try {
                if (n7 != 0) {
                    bk.c = true;
                    return;
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                throw a4.a(uRISyntaxException);
            }
            bi bi2 = bi.f(this.s);
            try {
                if (bi2 == null) return;
                a4.a(bi2);
                return;
            }
            catch (URISyntaxException uRISyntaxException) {
                throw a4.a(uRISyntaxException);
            }
        }
        try {
            if (this.a(n2, n3, n5, n6 -= 20, n5 + 20, n6 + 20)) {
                System.out.println("folder");
                Desktop.getDesktop().open(new File(bk.b()));
                return;
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            throw a4.a(uRISyntaxException);
        }
        try {
            if (!this.a(n2, n3, n5, n6 -= 20, n5 + 20, n6 + 20)) return;
            System.out.println("info");
            try {
                Desktop.getDesktop().browse(new URI("https://www.schnurritv.com/devlogs/1.9.mp4"));
                return;
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new RuntimeException(uRISyntaxException);
            }
        }
        catch (IOException iOException) {
            throw a4.a(iOException);
        }
    }

    protected void func_146286_b(int n2, int n3, int n4) {
        try {
            super.func_146286_b(n2, n3, n4);
            if (n4 == 0) {
                this.h = false;
                this.f = false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        this.e = t;
    }

    int b(float f2) {
        return Math.round((float)this.field_146294_l * (f2 / 100.0f));
    }

    int a(float f2) {
        return Math.round((float)this.field_146295_m * (f2 / 100.0f));
    }

    public void func_146281_b() {
        super.func_146281_b();
        this.q.field_70170_p.func_72973_f((Entity)this.q);
        k.clear();
        j.clear();
    }

    public bi e() {
        return this.q;
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.field_146297_k.field_71446_o.func_110577_a(r);
        this.func_73729_b(n2, n3, n4, n5, 20, 20);
    }

    public void a(int n2, int n3, int n4) {
        this.a(n2, n3, n4, 0);
    }

    public void a(int n2, int n3, am_0 am_02) {
        this.a(n2, n3, am_02.b, am_02.c);
    }

    void a(int n2, int n3, float f2, EntityLivingBase entityLivingBase, float f3) {
        this.a(n2, n3, f2, entityLivingBase, f3, 0);
    }

    void a(int n2, int n3, float f2, EntityLivingBase entityLivingBase, float f3, int n4) {
        float f4 = entityLivingBase.field_70761_aq;
        float f5 = entityLivingBase.field_70177_z;
        float f6 = entityLivingBase.field_70125_A;
        float f7 = entityLivingBase.field_70758_at;
        float f8 = entityLivingBase.field_70759_as;
        entityLivingBase.field_70761_aq = 0.0f;
        entityLivingBase.field_70177_z = 0.0f;
        entityLivingBase.field_70125_A = 0.0f;
        entityLivingBase.field_70758_at = 0.0f;
        entityLivingBase.field_70759_as = 0.0f;
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)n2, (float)n3, (float)50.0f);
        GlStateManager.func_179152_a((float)(-f2), (float)f2, (float)f2);
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179114_b((float)135.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b((float)-135.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)n4);
        GlStateManager.func_179114_b((float)l, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)0.25f, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)0.0f);
        RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
        renderManager.func_178631_a(180.0f);
        renderManager.func_178633_a(false);
        renderManager.func_188391_a((Entity)entityLivingBase, 0.0, 0.0, 0.0, 0.0f, f3, false);
        renderManager.func_178633_a(true);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77478_a);
        entityLivingBase.field_70761_aq = f4;
        entityLivingBase.field_70177_z = f5;
        entityLivingBase.field_70125_A = f6;
        entityLivingBase.field_70758_at = f7;
        entityLivingBase.field_70759_as = f8;
    }

    void b() {
        int n2;
        try {
            if (this.h) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        float f2 = Minecraft.func_175610_ah();
        if (f2 == 0.0f) {
            f2 = 0.1f;
        }
        try {
            if (this.e == 0) {
                l += (float)(this.o * 10) / f2;
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            l += (float)this.e / f2;
            this.e = (int)((float)this.e * (1.0f - 0.25f / f2));
            if (Math.abs(this.e) > 10) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        try {
            a4 a42 = this;
            n2 = this.e > 0 ? 1 : -1;
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        a42.o = n2;
        this.e = 0;
    }

    @SideOnly(value=Side.CLIENT)
    public static void a(@Nonnull bi bi2) {
        boolean bl2;
        Minecraft minecraft;
        block11: {
            block10: {
                minecraft = Minecraft.func_71410_x();
                try {
                    if (minecraft.field_71462_r instanceof a4) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw a4.a(runtimeException);
                }
                try {
                    try {
                        if (minecraft.func_147104_D() != null && !bk.h()) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw a4.a(runtimeException);
                    }
                    bl2 = true;
                    break block11;
                }
                catch (RuntimeException runtimeException) {
                    throw a4.a(runtimeException);
                }
            }
            bl2 = false;
        }
        boolean bl3 = bl2;
        try {
            if (!bl3) {
                minecraft.field_71439_g.func_146105_b((ITextComponent)new TextComponentString("You have to whitelist the server to use its custom models. " + TextFormatting.YELLOW + "/whitelistserver"), true);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a4.a(runtimeException);
        }
        minecraft.func_152344_a(() -> minecraft.func_147108_a((GuiScreen)new a4(bi2)));
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    public static class a {
        @SubscribeEvent
        @SideOnly(value=Side.CLIENT)
        public void a(InputEvent.KeyInputEvent keyInputEvent) {
            block13: {
                boolean bl2;
                block15: {
                    block14: {
                        try {
                            if (!ClientProxy.keyBindings[1].func_151468_f()) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.a4$a.a(runtimeException);
                        }
                        try {
                            try {
                                if (!bk.c) break block13;
                                if (0 == bk.a(true)) break block14;
                            }
                            catch (RuntimeException runtimeException) {
                                throw com.schnurritv.sexmod.a4$a.a(runtimeException);
                            }
                            bl2 = true;
                            break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.a4$a.a(runtimeException);
                        }
                    }
                    bl2 = false;
                }
                try {
                    bk.c = bl2;
                    if (bk.c) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.a4$a.a(runtimeException);
                }
            }
            Minecraft minecraft = Minecraft.func_71410_x();
            bg bg2 = bg.e(minecraft.field_71439_g.getPersistentID());
            try {
                if (bg2 == null) {
                    minecraft.field_71439_g.func_146105_b((ITextComponent)new TextComponentString("You have to turn into the girl you want to customize"), true);
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.a4$a.a(runtimeException);
            }
            a4.a(bg2);
        }

        @SubscribeEvent
        @SideOnly(value=Side.CLIENT)
        public void a(TickEvent.ClientTickEvent clientTickEvent) {
            t = c;
            c = 0;
            for (Integer n2 : k) {
                c += n2.intValue();
            }
            k.clear();
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

