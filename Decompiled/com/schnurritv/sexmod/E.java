/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import java.util.HashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.IBone;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class E
extends A {
    HashMap<Integer, float[]> c = new HashMap<Integer, float[]>(){
        {
            this.put(0, new float[]{0.0f, -1.2f, 1.2f});
            this.put(-90, new float[]{2.0f, -71.56f, -68.0f});
            this.put(90, new float[]{-2.0f, 68.0f, 70.5f});
        }
    };

    public E() {
        this.b = this.c();
    }

    @Override
    protected ResourceLocation[] c() {
        return new ResourceLocation[]{new ResourceLocation("sexmod", "geo/ellie/nude.geo.json"), new ResourceLocation("sexmod", "geo/ellie/dressed.geo.json")};
    }

    @Override
    public ResourceLocation a() {
        return new ResourceLocation("sexmod", "textures/entity/ellie/ellie.png");
    }

    @Override
    public ResourceLocation b() {
        return new ResourceLocation("sexmod", "animations/ellie/ellie.animation.json");
    }

    public void a(bi bi2, Integer n, AnimationEvent animationEvent) {
        float f2;
        float f3;
        float f4;
        IBone iBone;
        EntityPlayer entityPlayer;
        block24: {
            int n2;
            Vec3d vec3d;
            block25: {
                block23: {
                    block22: {
                        try {
                            super.a(bi2, n, animationEvent);
                            if (bi2.field_70170_p instanceof b) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw E.a(runtimeException);
                        }
                        try {
                            if (bi2 instanceof bg) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw E.a(runtimeException);
                        }
                        try {
                            if (bi2.D() != bj_0.SITDOWNIDLE) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw E.a(runtimeException);
                        }
                        entityPlayer = bi2.field_70170_p.func_72890_a((Entity)bi2, 15.0);
                        try {
                            if (entityPlayer == null) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw E.a(runtimeException);
                        }
                        iBone = this.getAnimationProcessor().getBone("head");
                        vec3d = bi2.func_174791_d().func_178788_d(entityPlayer.func_174791_d());
                        n2 = Math.round(bi2.d().floatValue());
                        if (n2 != 180) break block25;
                        f4 = (float)Math.atan2(vec3d.field_72450_a, vec3d.field_72449_c) * 1.2f;
                        f4 = f4 > 0.0f ? Math.max(1.5f, Math.min(3.14f, f4)) : Math.max(-3.14f, Math.min(-1.5f, f4));
                        try {
                            try {
                                try {
                                    if (f4 == 1.5f || f4 == 3.14f) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw E.a(runtimeException);
                                }
                                if (f4 == -3.14f) break block22;
                            }
                            catch (RuntimeException runtimeException) {
                                throw E.a(runtimeException);
                            }
                            if (f4 != -1.5f) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw E.a(runtimeException);
                        }
                    }
                    f4 = 0.0f;
                    break block24;
                }
                f4 += 3.0f;
                break block24;
            }
            f3 = this.c.get(n2)[1];
            float f5 = this.c.get(n2)[2];
            f4 = ((float)(Math.atan2(vec3d.field_72450_a, vec3d.field_72449_c) + (double)this.c.get(n2)[0]) + bi2.d().floatValue()) * 0.8f;
            f4 = b1.b(f4, f3, f5);
            try {
                if (f4 != f3 && f4 != f5) break block24;
            }
            catch (RuntimeException runtimeException) {
                throw E.a(runtimeException);
            }
            f4 = 0.0f;
        }
        try {
            f2 = f4 == 0.0f ? 0.0f : b1.b((float)((entityPlayer.field_70163_u - bi2.field_70163_u) * 0.5), -0.75f, 0.75f);
        }
        catch (RuntimeException runtimeException) {
            throw E.a(runtimeException);
        }
        f3 = f2;
        iBone.setRotationY(f4);
        iBone.setRotationX(f3);
    }

    @Override
    public String[] d() {
        return new String[]{"armorHelmet"};
    }

    @Override
    public String[] g() {
        return new String[]{"headband"};
    }

    @Override
    public String[] a() {
        return new String[]{"armorShoulderR", "armorShoulderL", "armorChest", "armorBoobs"};
    }

    @Override
    public String[] c() {
        return new String[]{"boobsFlesh", "upperBodyL", "upperBodyR"};
    }

    @Override
    public String[] e() {
        return new String[]{"armorBootyR", "armorBootyL", "armorPantsLowL", "armorPantsLowR", "armorPantsLowR", "armorPantsUpR", "armorPantsUpL", "armorHip"};
    }

    @Override
    public String[] f() {
        return new String[]{"fleshL", "fleshR", "vagina", "hotpants", "slip", "curvesL", "curvesR", "kneeL", "kneeR"};
    }

    @Override
    public String[] h() {
        return new String[]{"armorShoesL", "armorShoesR"};
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

