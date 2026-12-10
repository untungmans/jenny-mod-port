/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Tuple3f
 *  javax.vecmath.Vector3f
 *  net.minecraft.util.ResourceLocation
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.ct_0;
import java.util.Arrays;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class J
extends A {
    bj_0[] c = new bj_0[]{bj_0.STARTDOGGY, bj_0.DOGGYCUM, bj_0.DOGGYSLOW, bj_0.DOGGYFAST, bj_0.DOGGYCUM, bj_0.DOGGYSTART, bj_0.WAITDOGGY};

    @Override
    protected ResourceLocation[] c() {
        return new ResourceLocation[]{new ResourceLocation("sexmod", "geo/slime/nude.geo.json"), new ResourceLocation("sexmod", "geo/slime/armored.geo.json"), new ResourceLocation("sexmod", "geo/slime/dressed.geo.json")};
    }

    @Override
    public ResourceLocation b(bi bi2) {
        try {
            if (bi2.field_70170_p instanceof b) {
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        try {
            if ((Integer)bi2.func_184212_Q().func_187225_a(bi.t) > this.b.length) {
                System.out.println("Girl doesn't have an outfit Nr." + bi2.func_184212_Q().func_187225_a(bi.t) + " so im just making her nude lol");
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        try {
            if (bi2 instanceof ct_0) {
                return this.b[(Integer)bi2.func_184212_Q().func_187225_a(bi.t)];
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        try {
            if ((Integer)bi2.func_184212_Q().func_187225_a(bi.t) == 1) {
                return this.b[2];
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        return this.b[0];
    }

    @Override
    public ResourceLocation a() {
        return new ResourceLocation("sexmod", "textures/entity/slime/slime.png");
    }

    @Override
    public ResourceLocation b() {
        return new ResourceLocation("sexmod", "animations/slime/slime.animation.json");
    }

    public void a(bi bi2, Integer n2, AnimationEvent animationEvent) {
        block13: {
            boolean bl2;
            IBone iBone;
            boolean bl3;
            IBone iBone2;
            AnimationProcessor animationProcessor;
            block15: {
                block14: {
                    super.a(bi2, n2, animationEvent);
                    animationProcessor = this.getAnimationProcessor();
                    try {
                        try {
                            try {
                                try {
                                    if (bi2.field_70170_p instanceof b || animationProcessor.getBone("bedSlime") == null) break block13;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw J.a(runtimeException);
                                }
                                if (animationProcessor.getBone("bedSlimeLayer") == null) break block13;
                            }
                            catch (RuntimeException runtimeException) {
                                throw J.a(runtimeException);
                            }
                            iBone2 = animationProcessor.getBone("bedSlime");
                            if (Arrays.asList(this.c).contains((Object)bi2.D())) break block14;
                        }
                        catch (RuntimeException runtimeException) {
                            throw J.a(runtimeException);
                        }
                        bl3 = true;
                        break block15;
                    }
                    catch (RuntimeException runtimeException) {
                        throw J.a(runtimeException);
                    }
                }
                bl3 = false;
            }
            try {
                iBone2.setHidden(bl3);
                iBone = animationProcessor.getBone("bedSlimeLayer");
                bl2 = !Arrays.asList(this.c).contains((Object)bi2.D());
            }
            catch (RuntimeException runtimeException) {
                throw J.a(runtimeException);
            }
            iBone.setHidden(bl2);
        }
        try {
            if (bi2 instanceof bg) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        this.a(new String[]{"head"}, "hat");
    }

    void a(String[] stringArray, String string) {
        AnimationProcessor animationProcessor = this.getAnimationProcessor();
        IBone iBone = animationProcessor.getBone(string);
        IBone[] iBoneArray = new IBone[stringArray.length];
        try {
            for (int j = 0; j < iBoneArray.length; ++j) {
                iBoneArray[j] = animationProcessor.getBone(stringArray[j]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw J.a(runtimeException);
        }
        Vector3f vector3f = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f vector3f2 = new Vector3f(0.0f, 0.0f, 0.0f);
        for (IBone iBone2 : iBoneArray) {
            vector3f.add((Tuple3f)new Vector3f(iBone2.getRotationX(), iBone2.getRotationY(), iBone2.getRotationZ()));
            vector3f2.add((Tuple3f)new Vector3f(iBone2.getPositionX(), iBone2.getPositionY(), iBone2.getPositionZ()));
        }
        iBone.setRotationX(vector3f.x);
        iBone.setRotationY(vector3f.y);
        iBone.setRotationZ(vector3f.z);
        iBone.setPositionX(vector3f2.x);
        iBone.setPositionY(vector3f2.y);
        iBone.setPositionZ(vector3f2.z);
        iBone.setPositionZ(vector3f2.z);
    }

    @Override
    public String[] d() {
        return new String[]{"armorHelmet"};
    }

    @Override
    public String[] g() {
        return new String[]{"bigblob"};
    }

    @Override
    public String[] a() {
        return new String[]{"armorShoulderR", "armorShoulderL", "armorChest", "armorBoobs"};
    }

    @Override
    public String[] c() {
        return new String[]{"boobsFlesh", "upperBodyL", "upperBodyR", "cloth"};
    }

    @Override
    public String[] e() {
        return new String[]{"armorBootyR", "armorBootyL", "armorPantsLowL", "armorPantsLowR", "armorPantsLowR", "armorPantsUpR", "armorPantsUpL", "armorHip"};
    }

    @Override
    public String[] f() {
        return new String[]{"fleshL", "fleshR", "vagina", "curvesL", "curvesR", "kneeL", "kneeR"};
    }

    @Override
    public String[] h() {
        return new String[]{"armorShoesL", "armorShoesR"};
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

