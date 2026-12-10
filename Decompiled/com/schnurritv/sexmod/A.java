/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.aU;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.z;
import java.util.Arrays;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.model.provider.data.EntityModelData;

public abstract class A<T extends bi>
extends z<T>
implements aU {
    public static boolean a = true;
    protected ResourceLocation[] b = this.c();

    protected A() {
    }

    protected abstract ResourceLocation[] c();

    public abstract ResourceLocation a();

    public abstract ResourceLocation b();

    public ResourceLocation a(bi bi2) {
        return this.b();
    }

    public ResourceLocation b(bi bi2) {
        try {
            if (bi2.field_70170_p instanceof b) {
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            if ((Integer)bi2.func_184212_Q().func_187225_a(bi.t) > this.b.length) {
                System.out.println("Girl doesn't have an outfit Nr." + bi2.func_184212_Q().func_187225_a(bi.t) + " so im just making her nude lol");
                return this.b[0];
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        return this.b[(Integer)bi2.func_184212_Q().func_187225_a(bi.t)];
    }

    public ResourceLocation c(bi bi2) {
        return this.a();
    }

    @Override
    public void setMolangQueries(IAnimatable iAnimatable, double d2) {
        try {
            if (Minecraft.func_71410_x().field_71441_e != null) {
                super.setMolangQueries(iAnimatable, d2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
    }

    public void a(T t, Integer n, AnimationEvent animationEvent) {
        block24: {
            AnimationProcessor animationProcessor;
            block23: {
                block18: {
                    double d2;
                    block21: {
                        block20: {
                            super.setLivingAnimations(t, n, animationEvent);
                            animationProcessor = this.getAnimationProcessor();
                            try {
                                this.a(t, animationProcessor);
                                if (((bi)t).field_70170_p instanceof b) {
                                    return;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw A.b(runtimeException);
                            }
                            try {
                                if (((Boolean)t.func_184212_Q().func_187225_a(bi.z)).booleanValue()) {
                                    t.func_180426_a(((bi)t).o().field_72450_a, ((bi)t).o().field_72448_b, ((bi)t).o().field_72449_c, ((bi)t).d().floatValue(), 0.0f, 3, true);
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw A.b(runtimeException);
                            }
                            try {
                                block19: {
                                    try {
                                        try {
                                            if (((bi)t).g == null) break block18;
                                            AnimationController animationController = ((bi)t).g;
                                            if (((bi)t).field_70170_p instanceof b) break block19;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw A.b(runtimeException);
                                        }
                                        if (((bi)t).D() != null) break block20;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw A.b(runtimeException);
                                    }
                                }
                                d2 = 5.0;
                                break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw A.b(runtimeException);
                            }
                        }
                        d2 = ((bi)t).D().transitionTick;
                    }
                    animationController.transitionLengthTicks = d2;
                }
                try {
                    block22: {
                        try {
                            try {
                                this.a(t, animationProcessor, animationEvent);
                                if (!(t instanceof bs) || ((bi)t).j) break block22;
                            }
                            catch (RuntimeException runtimeException) {
                                throw A.b(runtimeException);
                            }
                            if (((bi)t).L() != 0) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw A.b(runtimeException);
                        }
                    }
                    this.a(animationProcessor);
                    break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw A.b(runtimeException);
                }
            }
            this.a(animationProcessor, (ItemStack)((bi)t).D.func_187225_a(bs.G), (ItemStack)((bi)t).D.func_187225_a(bs.T), (ItemStack)((bi)t).D.func_187225_a(bs.Q), (ItemStack)((bi)t).D.func_187225_a(bs.S));
        }
    }

    void a(AnimationProcessor<T> animationProcessor, ItemStack itemStack, ItemStack itemStack2, ItemStack itemStack3, ItemStack itemStack4) {
        boolean bl2;
        AnimationProcessor<T> animationProcessor2;
        A a10;
        boolean bl3;
        AnimationProcessor<T> animationProcessor3;
        A a11;
        boolean bl4;
        AnimationProcessor<T> animationProcessor4;
        A a12;
        try {
            a12 = this;
            animationProcessor4 = animationProcessor;
            bl4 = !itemStack.func_190926_b();
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            a12.d(animationProcessor4, bl4);
            this.a(animationProcessor, itemStack2.func_77973_b() instanceof ItemArmor);
            a11 = this;
            animationProcessor3 = animationProcessor;
            bl3 = !itemStack3.func_190926_b();
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            a11.c(animationProcessor3, bl3);
            a10 = this;
            animationProcessor2 = animationProcessor;
            bl2 = !itemStack4.func_190926_b();
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        a10.b(animationProcessor2, bl2);
    }

    protected void a(AnimationProcessor<T> animationProcessor) {
        this.d(animationProcessor, false);
        this.a(animationProcessor, false);
        this.c(animationProcessor, false);
        this.b(animationProcessor, false);
    }

    void d(AnimationProcessor animationProcessor, boolean bl2) {
        boolean bl3;
        String[] stringArray;
        A a10;
        try {
            this.a(this.d(), bl2, animationProcessor);
            a10 = this;
            stringArray = this.g();
            bl3 = !bl2;
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        a10.a(stringArray, bl3, animationProcessor);
    }

    void a(AnimationProcessor<T> animationProcessor, boolean bl2) {
        boolean bl3;
        String[] stringArray;
        A a10;
        try {
            this.a(this.a(), bl2, animationProcessor);
            a10 = this;
            stringArray = this.c();
            bl3 = !bl2;
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        a10.a(stringArray, bl3, animationProcessor);
    }

    void c(AnimationProcessor<T> animationProcessor, boolean bl2) {
        boolean bl3;
        String[] stringArray;
        A a10;
        try {
            this.a(this.e(), bl2, animationProcessor);
            a10 = this;
            stringArray = this.f();
            bl3 = !bl2;
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        a10.a(stringArray, bl3, animationProcessor);
    }

    void b(AnimationProcessor<T> animationProcessor, boolean bl2) {
        boolean bl3;
        String[] stringArray;
        A a10;
        try {
            this.a(this.h(), bl2, animationProcessor);
            a10 = this;
            stringArray = this.b();
            bl3 = !bl2;
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        a10.a(stringArray, bl3, animationProcessor);
    }

    void a(String[] stringArray, boolean bl2, AnimationProcessor<T> animationProcessor) {
        for (String string : stringArray) {
            this.a(string, bl2, animationProcessor);
        }
    }

    void a(String string, boolean bl2, AnimationProcessor<T> animationProcessor) {
        boolean bl3;
        IBone iBone;
        try {
            if (animationProcessor.getBone(string) == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            iBone = animationProcessor.getBone(string);
            bl3 = !bl2;
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        iBone.setHidden(bl3);
    }

    protected boolean d(T t) {
        UUID uUID = ((bi)t).r();
        try {
            if (uUID == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        World world = ((bi)t).field_70170_p;
        AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)world.func_152378_a(uUID);
        try {
            if (abstractClientPlayer == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        return "default".equals(abstractClientPlayer.func_175154_l());
    }

    void a(T t, AnimationProcessor<T> animationProcessor) {
        block12: {
            boolean bl2;
            IBone iBone;
            block14: {
                block13: {
                    boolean bl3;
                    IBone iBone2;
                    boolean bl4;
                    IBone iBone3;
                    boolean bl5;
                    IBone iBone4;
                    boolean bl6;
                    IBone iBone5;
                    boolean bl7 = this.d(t);
                    try {
                        animationProcessor.getBone("rightArmAlex").setHidden(bl7);
                        animationProcessor.getBone("rightLowerArmAlex").setHidden(bl7);
                        iBone5 = animationProcessor.getBone("rightArmSteve");
                        bl6 = !bl7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                    try {
                        iBone5.setHidden(bl6);
                        iBone4 = animationProcessor.getBone("rightLowerArmSteve");
                        bl5 = !bl7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                    try {
                        iBone4.setHidden(bl5);
                        animationProcessor.getBone("leftArmAlex").setHidden(bl7);
                        animationProcessor.getBone("leftLowerArmAlex").setHidden(bl7);
                        iBone3 = animationProcessor.getBone("leftArmSteve");
                        bl4 = !bl7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                    try {
                        iBone3.setHidden(bl4);
                        iBone2 = animationProcessor.getBone("leftLowerArmSteve");
                        bl3 = !bl7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                    iBone2.setHidden(bl3);
                    IBone iBone6 = animationProcessor.getBone("steve");
                    try {
                        try {
                            if (iBone6 == null) break block12;
                            iBone = iBone6;
                            if (((bi)t).D().hasPlayer) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            throw A.b(runtimeException);
                        }
                        bl2 = true;
                        break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                }
                bl2 = false;
            }
            iBone.setHidden(bl2);
        }
    }

    protected void a(T t, AnimationProcessor<T> animationProcessor, AnimationEvent animationEvent) {
        IBone iBone;
        block11: {
            try {
                if (((bi)t).field_70170_p instanceof b) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw A.b(runtimeException);
            }
            try {
                try {
                    try {
                        if (((bi)t).D() == bj_0.NULL || ((bi)t).D() == bj_0.ATTACK) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw A.b(runtimeException);
                    }
                    if (((bi)t).D() == bj_0.BOW) break block11;
                }
                catch (RuntimeException runtimeException) {
                    throw A.b(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw A.b(runtimeException);
            }
        }
        EntityModelData entityModelData = animationEvent.getExtraDataOfType(EntityModelData.class).get(0);
        IBone iBone2 = animationProcessor.getBone("neck");
        iBone2.setRotationY(entityModelData.netHeadYaw * 0.5f * ((float)Math.PI / 180));
        IBone iBone3 = animationProcessor.getBone("head");
        try {
            iBone3.setRotationY(entityModelData.netHeadYaw * ((float)Math.PI / 180));
            iBone3.setRotationX(entityModelData.headPitch * ((float)Math.PI / 180));
            iBone = animationProcessor.getBone("body") == null ? animationProcessor.getBone("dd") : animationProcessor.getBone("body");
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        IBone iBone4 = iBone;
        iBone4.setRotationY(0.0f);
    }

    public ItemStack a(bi bi2, String string) {
        try {
            if (Arrays.asList(this.d()).contains(string)) {
                return (ItemStack)bi2.D.func_187225_a(bs.G);
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            if (Arrays.asList(this.a()).contains(string)) {
                return (ItemStack)bi2.D.func_187225_a(bs.T);
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            if (Arrays.asList(this.e()).contains(string)) {
                return (ItemStack)bi2.D.func_187225_a(bs.Q);
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        try {
            if (Arrays.asList(this.h()).contains(string)) {
                return (ItemStack)bi2.D.func_187225_a(bs.S);
            }
        }
        catch (RuntimeException runtimeException) {
            throw A.b(runtimeException);
        }
        return ItemStack.field_190927_a;
    }

    private static RuntimeException b(RuntimeException runtimeException) {
        return runtimeException;
    }
}

