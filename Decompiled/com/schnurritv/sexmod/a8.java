/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bQ;
import java.util.ArrayList;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.manager.AnimationFactory;
import software.bernie.geckolib3.util.MatrixStack;

public class a8
extends EntityLivingBase
implements IAnimatable {
    static final float c = 11000.0f;
    public static final DataParameter<String> b = EntityDataManager.func_187226_a(a8.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(101);
    public static final DataParameter<String> e = EntityDataManager.func_187226_a(a8.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(102);
    AnimationFactory f = new AnimationFactory(this);
    public boolean d = false;
    public MatrixStack g = new MatrixStack();
    bQ a = null;

    public a8(World world) {
        super(world);
        this.field_70130_N = 0.1f;
        this.field_70131_O = 0.1f;
    }

    public a8(World world, UUID uUID, String string) {
        this(world);
        this.field_70180_af.func_187227_b(b, (Object)uUID.toString());
        this.field_70180_af.func_187227_b(e, (Object)string);
    }

    public static a8 a(World world, UUID uUID, bQ bQ2) {
        a8 a82 = new a8(world);
        a82.func_184212_Q().func_187227_b(b, (Object)uUID.toString());
        a82.d = true;
        a82.a = bQ2;
        return a82;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(b, (Object)"");
        this.field_70180_af.func_187214_a(e, (Object)"");
    }

    public AxisAlignedBB func_184177_bl() {
        BlockPos blockPos = this.func_180425_c();
        Vec3i vec3i = new Vec3i(0.5, 0.5, 0.5);
        return new AxisAlignedBB(blockPos.func_177973_b(vec3i), blockPos.func_177971_a(vec3i));
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_145770_h(double d2, double d3, double d4) {
        double d5 = this.field_70165_t - d2;
        double d6 = this.field_70163_u - d3;
        double d7 = this.field_70161_v - d4;
        double d8 = d5 * d5 + d6 * d6 + d7 * d7;
        return this.func_70112_a(d8);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double d2) {
        boolean bl2;
        try {
            bl2 = d2 < 11000.0;
        }
        catch (RuntimeException runtimeException) {
            throw a8.a(runtimeException);
        }
        return bl2;
    }

    @Nullable
    public UUID a() {
        String string = (String)this.field_70180_af.func_187225_a(b);
        try {
            if ("".equals(string)) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a8.a(runtimeException);
        }
        return UUID.fromString(string);
    }

    public boolean func_70097_a(DamageSource damageSource, float f2) {
        try {
            if (damageSource != DamageSource.field_76380_i) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a8.a(runtimeException);
        }
        return super.func_70097_a(damageSource, f2);
    }

    @Nullable
    public String b() {
        String string = (String)this.field_70180_af.func_187225_a(e);
        try {
            if ("".equals(string)) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw a8.a(runtimeException);
        }
        return string;
    }

    public boolean func_70104_M() {
        return false;
    }

    public boolean func_70067_L() {
        return false;
    }

    public void func_70645_a(DamageSource damageSource) {
        super.func_70645_a(damageSource);
    }

    @Override
    public AnimationFactory getFactory() {
        return this.f;
    }

    @Override
    public void registerControllers(AnimationData animationData) {
    }

    public Iterable<ItemStack> func_184193_aE() {
        return new ArrayList<ItemStack>();
    }

    public ItemStack func_184582_a(EntityEquipmentSlot entityEquipmentSlot) {
        return ItemStack.field_190927_a;
    }

    public void func_184201_a(EntityEquipmentSlot entityEquipmentSlot, ItemStack itemStack) {
    }

    public EnumHandSide func_184591_cq() {
        return EnumHandSide.LEFT;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

