/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Enchantments
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSource
 *  net.minecraftforge.event.entity.living.LivingDamageEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.f;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.init.Enchantments;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class bV {
    public bV() {
        a.a(EntityEquipmentSlot.HEAD, ItemArmor.ArmorMaterial.LEATHER, 1, 0);
        a.a(EntityEquipmentSlot.HEAD, ItemArmor.ArmorMaterial.GOLD, 2, 0);
        a.a(EntityEquipmentSlot.HEAD, ItemArmor.ArmorMaterial.CHAIN, 2, 0);
        a.a(EntityEquipmentSlot.HEAD, ItemArmor.ArmorMaterial.IRON, 2, 0);
        a.a(EntityEquipmentSlot.HEAD, ItemArmor.ArmorMaterial.DIAMOND, 3, 3);
        a.a(EntityEquipmentSlot.CHEST, ItemArmor.ArmorMaterial.LEATHER, 3, 0);
        a.a(EntityEquipmentSlot.CHEST, ItemArmor.ArmorMaterial.GOLD, 5, 0);
        a.a(EntityEquipmentSlot.CHEST, ItemArmor.ArmorMaterial.CHAIN, 5, 0);
        a.a(EntityEquipmentSlot.CHEST, ItemArmor.ArmorMaterial.IRON, 6, 0);
        a.a(EntityEquipmentSlot.CHEST, ItemArmor.ArmorMaterial.DIAMOND, 8, 3);
        a.a(EntityEquipmentSlot.LEGS, ItemArmor.ArmorMaterial.LEATHER, 2, 0);
        a.a(EntityEquipmentSlot.LEGS, ItemArmor.ArmorMaterial.GOLD, 3, 0);
        a.a(EntityEquipmentSlot.LEGS, ItemArmor.ArmorMaterial.CHAIN, 4, 0);
        a.a(EntityEquipmentSlot.LEGS, ItemArmor.ArmorMaterial.IRON, 5, 0);
        a.a(EntityEquipmentSlot.LEGS, ItemArmor.ArmorMaterial.DIAMOND, 6, 3);
        a.a(EntityEquipmentSlot.FEET, ItemArmor.ArmorMaterial.LEATHER, 1, 0);
        a.a(EntityEquipmentSlot.FEET, ItemArmor.ArmorMaterial.GOLD, 1, 0);
        a.a(EntityEquipmentSlot.FEET, ItemArmor.ArmorMaterial.CHAIN, 1, 0);
        a.a(EntityEquipmentSlot.FEET, ItemArmor.ArmorMaterial.IRON, 2, 0);
        a.a(EntityEquipmentSlot.FEET, ItemArmor.ArmorMaterial.DIAMOND, 3, 3);
    }

    @SubscribeEvent
    public void a(LivingDamageEvent livingDamageEvent) {
        float f2;
        block22: {
            try {
                if (!(livingDamageEvent.getEntity() instanceof bs)) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bV.a(runtimeException);
            }
            bs bs2 = (bs)livingDamageEvent.getEntity();
            DamageSource damageSource = new DamageSource[]{bs2.H.getStackInSlot(2), bs2.H.getStackInSlot(3), bs2.H.getStackInSlot(4), bs2.H.getStackInSlot(5)};
            ArrayList<ItemArmor> arrayList = new ArrayList<ItemArmor>();
            ArrayList<ItemStack> arrayList2 = new ArrayList<ItemStack>();
            for (Object object : damageSource) {
                try {
                    if (!(object.func_77973_b() instanceof ItemArmor)) continue;
                    arrayList.add((ItemArmor)object.func_77973_b());
                    arrayList2.add((ItemStack)object);
                }
                catch (RuntimeException runtimeException) {
                    throw bV.a(runtimeException);
                }
            }
            try {
                if (arrayList.size() == 0) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bV.a(runtimeException);
            }
            DamageSource damageSource2 = livingDamageEvent.getSource();
            int n = 0;
            int n2 = 0;
            if (!damageSource2.func_76363_c()) {
                for (ItemArmor itemArmor : arrayList) {
                    n += a.b(itemArmor.field_77881_a, itemArmor.func_82812_d());
                    n2 += a.a(itemArmor.field_77881_a, itemArmor.func_82812_d());
                }
            }
            f2 = livingDamageEvent.getAmount();
            f2 *= 1.0f - Math.min(20.0f, Math.max((float)n / 5.0f, (float)n - 4.0f * f2 / ((float)n2 + 8.0f))) / 25.0f;
            float f3 = 0.0f;
            float f4 = f2;
            for (ItemStack itemStack : arrayList2) {
                int n3;
                float f5;
                float f6;
                int n4 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_180310_c, (ItemStack)itemStack);
                f2 -= (float)n4 * 0.04f * f2;
                int n5 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_92091_k, (ItemStack)itemStack);
                try {
                    f6 = f3;
                    f5 = f.a.nextFloat() < 0.15f * (float)n5 ? f.a.nextFloat() * 4.0f + 1.0f : 0.0f;
                }
                catch (RuntimeException runtimeException) {
                    throw bV.a(runtimeException);
                }
                f3 = f6 + f5;
                f3 = Math.min(4.0f, f3);
                if (damageSource2.func_76347_k()) {
                    n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_77329_d, (ItemStack)itemStack);
                    f2 -= (float)n3 * 0.08f * f2;
                }
                if (damageSource2.func_94541_c()) {
                    n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185297_d, (ItemStack)itemStack);
                    f2 -= (float)n3 * 0.08f * f2;
                }
                if (damageSource2.field_76373_n.equals("fall")) {
                    n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_180309_e, (ItemStack)itemStack);
                    f2 -= (float)n3 * 0.12f * f2;
                }
                if (!damageSource2.func_76352_a()) continue;
                n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_180308_g, (ItemStack)itemStack);
                f2 -= (float)n3 * 0.08f * f2;
            }
            try {
                if (!(f3 > 0.0f) || !(damageSource2 instanceof EntityDamageSource)) break block22;
            }
            catch (RuntimeException runtimeException) {
                throw bV.a(runtimeException);
            }
            EntityDamageSource entityDamageSource = (EntityDamageSource)damageSource2;
            try {
                if (entityDamageSource.func_76346_g() != null) {
                    entityDamageSource.func_76346_g().func_70097_a(DamageSource.func_92087_a((Entity)bs2), f3);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bV.a(runtimeException);
            }
        }
        livingDamageEvent.setAmount(f2);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    static class a {
        public static HashMap<String, Integer[]> a = new HashMap();

        a() {
        }

        public static int b(EntityEquipmentSlot entityEquipmentSlot, ItemArmor.ArmorMaterial armorMaterial) {
            try {
                return a.get(entityEquipmentSlot.toString() + armorMaterial.toString())[0];
            }
            catch (NullPointerException nullPointerException) {
                return 3;
            }
        }

        public static int a(EntityEquipmentSlot entityEquipmentSlot, ItemArmor.ArmorMaterial armorMaterial) {
            try {
                return a.get(entityEquipmentSlot.toString() + armorMaterial.toString())[1];
            }
            catch (NullPointerException nullPointerException) {
                return 0;
            }
        }

        public static void a(EntityEquipmentSlot entityEquipmentSlot, ItemArmor.ArmorMaterial armorMaterial, int n, int n2) {
            a.put(entityEquipmentSlot.toString() + armorMaterial.toString(), new Integer[]{n, n2});
        }
    }
}

