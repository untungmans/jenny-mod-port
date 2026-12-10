/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.google.common.base.Optional;
import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.cF;
import com.schnurritv.sexmod.cV;
import com.schnurritv.sexmod.p;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class cw
extends bg {
    boolean al = false;
    boolean am = false;
    int an = 1;

    protected cw(World world) {
        super(world);
    }

    public cw(World world, UUID uUID) {
        super(world, uUID);
    }

    @Override
    public float s() {
        return 2.05f;
    }

    public float func_70047_e() {
        float f2;
        try {
            f2 = this.a() ? 1.53f : 1.9f;
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        return f2;
    }

    @Override
    public void r() {
        this.b(bj_0.SITDOWN);
    }

    @Override
    public void b(String string, UUID uUID) {
        try {
            if ("Face fuck".equals(string)) {
                this.a(uUID);
                this.b(bj_0.CARRY_INTRO);
                this.a(this.L(), bj_0.CARRY_INTRO);
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
    }

    @Override
    public p b(int n) {
        return new cV();
    }

    @Override
    public String c(int n) {
        try {
            if (n == 0) {
                return "textures/entity/ellie/hand_nude.png";
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        return "textures/entity/ellie/hand.png";
    }

    @Override
    public boolean k() {
        return true;
    }

    @Override
    public void a(String string, UUID uUID) {
        try {
            if ("action.names.cowgirl".equals(string)) {
                this.a("animationFollowUp", "Cowgirl");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        try {
            if ("action.names.missionary".equals(string)) {
                this.a("animationFollowUp", "Missionary");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        try {
            if (!((Optional)this.D.func_187225_a(aa)).isPresent()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        at_0.a.sendToServer((IMessage)new cF(string, uUID, (UUID)((Optional)this.D.func_187225_a(aa)).get(), this.ai));
        this.ai = true;
    }

    @Override
    public boolean b(EntityPlayer entityPlayer) {
        cw.a(entityPlayer, this, new String[]{"Face fuck"}, false);
        return true;
    }

    void a(EntityPlayer entityPlayer) {
        cw.a(entityPlayer, this, new String[]{"action.names.cowgirl", "action.names.missionary"}, false);
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public void b(bj_0 bj_02) {
        block14: {
            bj_0 bj_03;
            block12: {
                bj_03 = this.D();
                try {
                    block13: {
                        try {
                            try {
                                if (bj_03 != bj_0.MISSIONARY_CUM) break block12;
                                if (bj_02 == bj_0.MISSIONARY_FAST) break block13;
                            }
                            catch (RuntimeException runtimeException) {
                                throw cw.a(runtimeException);
                            }
                            if (bj_02 != bj_0.MISSIONARY_SLOW) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cw.a(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cw.a(runtimeException);
                }
            }
            try {
                block15: {
                    try {
                        try {
                            if (bj_03 != bj_0.COWGIRLCUM) break block14;
                            if (bj_02 == bj_0.COWGIRLSLOW) break block15;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cw.a(runtimeException);
                        }
                        if (bj_02 != bj_0.COWGIRLFAST) break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cw.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw cw.a(runtimeException);
            }
        }
        super.b(bj_02);
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.COWGIRLSLOW) {
                return bj_0.COWGIRLFAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.MISSIONARY_SLOW) {
                return bj_0.MISSIONARY_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        try {
            if (bj_02 == bj_0.CARRY_SLOW) {
                return bj_0.CARRY_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            if (bj_02 != bj_0.COWGIRLFAST && bj_02 != bj_0.COWGIRLSLOW) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cw.a(runtimeException);
                        }
                        return bj_0.COWGIRLCUM;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cw.a(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.MISSIONARY_FAST && bj_02 != bj_0.MISSIONARY_SLOW) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cw.a(runtimeException);
                    }
                    return bj_0.MISSIONARY_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw cw.a(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.CARRY_SLOW && bj_02 != bj_0.CARRY_FAST) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw cw.a(runtimeException);
                }
                return bj_0.CARRY_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw cw.a(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void func_70619_bc() {
        super.func_70619_bc();
        if (this.D() == bj_0.SITDOWNIDLE) {
            EntityPlayer entityPlayer;
            String string;
            block12: {
                block11: {
                    string = (String)this.D.func_187225_a(bi.n);
                    try {
                        try {
                            if ("Missionary".equals(string) || "Cowgirl".equals(string)) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw cw.a(runtimeException);
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cw.a(runtimeException);
                    }
                }
                entityPlayer = this.l();
                try {
                    try {
                        if (entityPlayer != null && !(entityPlayer.func_70011_f(this.t().field_72450_a, this.t().field_72448_b, this.t().field_72449_c) > 1.0)) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw cw.a(runtimeException);
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw cw.a(runtimeException);
                }
            }
            this.D.func_187227_b(bi.n, (Object)"");
            this.D.func_187227_b(bi.t, (Object)0);
            this.g(entityPlayer.getPersistentID());
            EntityPlayerMP entityPlayerMP = (EntityPlayerMP)this.field_70170_p.func_152378_a((UUID)((Optional)this.D.func_187225_a(aa)).get());
            at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
            at_0.a.sendTo((IMessage)new a5(false), entityPlayerMP);
            entityPlayer.func_191958_b(0.0f, 0.0f, 0.0f, 0.0f);
            entityPlayerMP.field_71075_bZ.field_75100_b = true;
            entityPlayer.field_71075_bZ.field_75100_b = true;
            entityPlayerMP.field_70145_X = true;
            entityPlayer.field_70145_X = true;
            entityPlayerMP.func_189654_d(true);
            entityPlayer.func_189654_d(true);
            if ("Missionary".equals(string)) {
                this.b(bj_0.MISSIONARY_START);
                Vec3d vec3d = this.t().func_178786_a(0.0, 0.1, 0.0);
                entityPlayer.func_70080_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, this.d().floatValue(), 60.0f);
                entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
            } else {
                this.b(bj_0.COWGIRLSTART);
                Vec3d vec3d = this.t().func_178787_e(new Vec3d(-Math.sin((double)this.d().floatValue() * (Math.PI / 180)) * 1.8, -0.65, Math.cos((double)this.d().floatValue() * (Math.PI / 180)) * 1.8));
                entityPlayer.func_70080_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 180.0f + this.d().floatValue(), -30.0f);
                entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
            }
        }
    }

    boolean a() {
        boolean bl2;
        try {
            bl2 = this.field_70170_p.func_180495_p(new BlockPos(this.t().func_72441_c(0.0, 2.0, 0.0))).func_177230_c() != Blocks.field_150350_a;
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        return bl2;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 20[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
        try {
            super.registerControllers(animationData);
            if (this.g == null) {
                this.E();
            }
        }
        catch (RuntimeException runtimeException) {
            throw cw.a(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 37[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        };
        this.g.registerSoundListener(iSoundListener);
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

