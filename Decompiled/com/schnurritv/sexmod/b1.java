/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Sets
 *  com.google.common.collect.UnmodifiableIterator
 *  javax.vecmath.Vector3f
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBed$EnumPartType
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ClientChatEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.b;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.schnurritv.sexmod.bb;
import com.schnurritv.sexmod.bf;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bu_0;
import com.schnurritv.sexmod.f;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.vecmath.Vector3f;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class b1 {
    public static float[] a = new float[60];

    public static Vec3d a(Vec3d vec3d, Vec3d vec3d2, int n2) {
        try {
            if (n2 == 0) {
                return vec3d2;
            }
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        Vec3d vec3d3 = vec3d2.func_178788_d(vec3d);
        return vec3d.func_72441_c(vec3d3.field_72450_a / (double)n2, vec3d3.field_72448_b / (double)n2, vec3d3.field_72449_c / (double)n2);
    }

    public static double a(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    public static float a(float f2, float f3, float f4) {
        return f2 + (f3 - f2) * f4;
    }

    public static Vec3d a(Vec3d vec3d, Vec3d vec3d2, double d2) {
        Vec3d vec3d3 = vec3d2.func_178788_d(vec3d);
        return vec3d.func_178787_e(new Vec3d(vec3d3.field_72450_a * d2, vec3d3.field_72448_b * d2, vec3d3.field_72449_c * d2));
    }

    public static Vec3i a(Vec3i vec3i, Vec3i vec3i2, double d2) {
        Vec3d vec3d = new Vec3d((double)(vec3i2.func_177958_n() - vec3i.func_177958_n()), (double)(vec3i2.func_177956_o() - vec3i.func_177956_o()), (double)(vec3i2.func_177952_p() - vec3i.func_177952_p()));
        return new Vec3i((double)vec3i.func_177958_n() + vec3d.field_72450_a * d2, (double)vec3i.func_177956_o() + vec3d.field_72448_b * d2, (double)vec3i.func_177952_p() + vec3d.field_72449_c * d2);
    }

    public static void b(String string) {
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        StringSelection stringSelection = new StringSelection(string);
        clipboard.setContents(stringSelection, null);
    }

    public static String a(String string) {
        block4: {
            try {
                try {
                    if (string != null && !string.isEmpty()) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw b1.a(runtimeException);
                }
                return string;
            }
            catch (RuntimeException runtimeException) {
                throw b1.a(runtimeException);
            }
        }
        return Character.toUpperCase(string.charAt(0)) + string.substring(1).toLowerCase();
    }

    public static Vec3d a(EntityLivingBase entityLivingBase, float f2) {
        World world = entityLivingBase.field_70170_p;
        try {
            if (world instanceof b) {
                return new Vec3d(0.0, 1.0, 0.0);
            }
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        BlockPos blockPos = new BlockPos(Math.floor(entityLivingBase.field_70165_t), Math.floor(entityLivingBase.field_70163_u), Math.floor(entityLivingBase.field_70161_v));
        HashMap<Vec3d, Integer> hashMap = new HashMap<Vec3d, Integer>();
        int n2 = 0;
        for (int j = -1; j < 2; ++j) {
            for (int k = -1; k < 2; ++k) {
                for (int i2 = -1; i2 < 2; ++i2) {
                    int n3 = world.func_175721_c(blockPos.func_177982_a(j, k, i2), false);
                    hashMap.put(new Vec3d((double)j, (double)k, (double)i2), n3);
                    if (n3 <= n2) continue;
                    n2 = n3;
                }
            }
        }
        Vec3d vec3d = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            try {
                if ((Integer)entry.getValue() != n2) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw b1.a(runtimeException);
            }
            if (vec3d == null) {
                vec3d = (Vec3d)entry.getKey();
                continue;
            }
            vec3d = null;
            break;
        }
        if (vec3d == null) {
            vec3d = new Vec3d(0.2, 0.8, 0.0);
        } else {
            vec3d = new Vec3d(vec3d.field_72450_a, vec3d.field_72448_b, -vec3d.field_72449_c);
            float f3 = -b1.a(entityLivingBase.field_70760_ar, entityLivingBase.field_70761_aq, f2);
            vec3d = b1.a(vec3d, f3);
        }
        return vec3d.func_72432_b();
    }

    public static double a(Vector3f vector3f, Vec3d vec3d) {
        return (double)vector3f.x * vec3d.field_72450_a + (double)vector3f.y * vec3d.field_72448_b + (double)vector3f.z * vec3d.field_72449_c;
    }

    public static double d(double d2) {
        return 1.0 - Math.pow(1.0 - d2, 4.0);
    }

    public static double e(double d2) {
        return -(Math.cos(Math.PI * d2) - 1.0) / 2.0;
    }

    public static double c(double d2) {
        return 1.0 - Math.cos(Math.PI * d2 / 2.0);
    }

    public static float a(float f2) {
        float f3;
        f2 %= 360.0f;
        try {
            float f4;
            f3 = f4 >= 0.0f ? f2 : f2 + 360.0f;
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        return f3;
    }

    public static double b(double d2) {
        double d3;
        d2 %= 360.0;
        try {
            double d4;
            d3 = d4 >= 0.0 ? d2 : d2 + 360.0;
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        return d3;
    }

    public static double c(double d2, double d3, double d4) {
        double d5 = (1.0 - Math.cos(d4 * Math.PI)) / 2.0;
        return d2 * (1.0 - d5) + d3 * d5;
    }

    public static float b(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    public static double b(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }

    public static float c(float f2, float f3, float f4) {
        block10: {
            block11: {
                try {
                    if (Math.abs(f2 - f3) <= f4) {
                        return f2;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw b1.a(runtimeException);
                }
                try {
                    try {
                        if (!(Math.abs(f2) < Math.abs(f3))) break block10;
                        if (!(f3 > 0.0f)) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    return f3 - f4;
                }
                catch (RuntimeException runtimeException) {
                    throw b1.a(runtimeException);
                }
            }
            return f3 + f4;
        }
        try {
            if (f2 > 0.0f) {
                return f2 - f4;
            }
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        return f2 + f4;
    }

    public static float b(float f2) {
        return (float)(Math.PI * 2 / (360.0 / (double)f2));
    }

    public static int a(double d2) {
        return Math.round((float)d2);
    }

    public static Vec3d a(double d2, double d3, double d4, float f2) {
        return b1.a(new Vec3d(d2, d3, d4), f2);
    }

    public static Vec3d a(Vec3d vec3d, float f2) {
        return b1.a(vec3d, 0.0f, f2);
    }

    public static Vec3d a(Vec3d vec3d, float f2, float f3) {
        Vec3d vec3d2 = new Vec3d(vec3d.field_72450_a, vec3d.field_72448_b * Math.cos((double)f2 * (Math.PI / 180)) - vec3d.field_72449_c * Math.sin((double)f2 * (Math.PI / 180)), vec3d.field_72448_b * Math.sin((double)f2 * (Math.PI / 180)) + vec3d.field_72449_c * Math.cos((double)f2 * (Math.PI / 180)));
        Vec3d vec3d3 = new Vec3d(-Math.sin((double)(f3 + 90.0f) * (Math.PI / 180)) * vec3d2.field_72450_a - Math.sin((double)f3 * (Math.PI / 180)) * vec3d2.field_72449_c, vec3d2.field_72448_b, Math.cos((double)(f3 + 90.0f) * (Math.PI / 180)) * vec3d2.field_72450_a + Math.cos((double)f3 * (Math.PI / 180)) * vec3d2.field_72449_c);
        return vec3d3;
    }

    public static int a(World world, int n2, int n3) {
        HashSet hashSet = Sets.newHashSet((Object[])new Block[]{Blocks.field_150349_c, Blocks.field_150354_m, Blocks.field_180395_cM, Blocks.field_150355_j, Blocks.field_150348_b, Blocks.field_150347_e});
        int n4 = world.func_72800_K();
        boolean bl2 = false;
        while (true) {
            try {
                if (bl2 || n4-- < 0) break;
            }
            catch (RuntimeException runtimeException) {
                throw b1.a(runtimeException);
            }
            Block block = world.func_180495_p(new BlockPos(n2, n4, n3)).func_177230_c();
            bl2 = hashSet.contains(block);
        }
        return n4;
    }

    public static boolean a(World world, BlockPos blockPos) {
        return b1.a(world, blockPos, null, null, null);
    }

    public static boolean a(World world, BlockPos blockPos, Vec3d vec3d, EnumFacing enumFacing, EntityPlayer entityPlayer) {
        block21: {
            Object object;
            Block block;
            IBlockState iBlockState;
            block20: {
                block18: {
                    iBlockState = world.func_180495_p(blockPos);
                    block = iBlockState.func_177230_c();
                    try {
                        if (block.isBed(iBlockState, (IBlockAccess)world, blockPos, null)) {
                            return true;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    TileEntity tileEntity = world.func_175625_s(blockPos);
                    if (tileEntity != null) {
                        object = tileEntity.func_145748_c_();
                        try {
                            block19: {
                                try {
                                    try {
                                        if (object == null) break block18;
                                        if (object.toString().contains(" bed")) break block19;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw b1.a(runtimeException);
                                    }
                                    if (!object.toString().contains("bed ")) break block18;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw b1.a(runtimeException);
                                }
                            }
                            return true;
                        }
                        catch (RuntimeException runtimeException) {
                            throw b1.a(runtimeException);
                        }
                    }
                }
                try {
                    try {
                        if (enumFacing != null && vec3d != null) break block20;
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    return false;
                }
                catch (RuntimeException runtimeException) {
                    throw b1.a(runtimeException);
                }
            }
            object = block.getPickBlock(iBlockState, new RayTraceResult(vec3d, enumFacing), world, blockPos, entityPlayer).func_82833_r().toLowerCase();
            try {
                try {
                    if (!((String)object).contains(" bed") && !((String)object).contains("bed ")) break block21;
                }
                catch (RuntimeException runtimeException) {
                    throw b1.a(runtimeException);
                }
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw b1.a(runtimeException);
            }
        }
        return false;
    }

    public static void a(World world, EnumParticleTypes enumParticleTypes, Vec3d vec3d, int n2, double d2, double d3) {
        for (int j = 0; j < n2; ++j) {
            float f2 = (float)j / (float)n2;
            double d4 = Math.PI * 2 * (double)f2;
            double d5 = Math.sin(d4);
            double d6 = Math.cos(d4);
            world.func_175688_a(enumParticleTypes, vec3d.field_72450_a + (d5 *= d2), vec3d.field_72448_b, vec3d.field_72449_c + (d6 *= d2), 0.0, (double)f.a.nextFloat() * d3, 0.0, new int[0]);
        }
    }

    public static BlockPos a(BlockPos blockPos, IBlockState iBlockState) {
        UnmodifiableIterator unmodifiableIterator;
        block22: {
            EnumFacing enumFacing;
            block20: {
                block21: {
                    ImmutableMap immutableMap = iBlockState.func_177228_b();
                    enumFacing = null;
                    BlockBed.EnumPartType enumPartType = null;
                    for (Map.Entry entry : immutableMap.entrySet()) {
                        if (entry.getKey() instanceof PropertyDirection) {
                            enumFacing = (EnumFacing)entry.getValue();
                            continue;
                        }
                        if (!(entry.getKey() instanceof PropertyEnum)) continue;
                        enumPartType = (BlockBed.EnumPartType)entry.getValue();
                    }
                    try {
                        if (enumFacing == null) {
                            System.out.println("bed is fucked up - it has no facing value");
                            return null;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    try {
                        if (enumPartType == null) {
                            System.out.println("bed is fucked up - it has no partType value");
                            return null;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    unmodifiableIterator = null;
                    try {
                        if (enumPartType != BlockBed.EnumPartType.FOOT) break block20;
                        if (enumFacing != EnumFacing.NORTH) break block21;
                    }
                    catch (RuntimeException runtimeException) {
                        throw b1.a(runtimeException);
                    }
                    unmodifiableIterator = blockPos.func_177978_c();
                }
                if (enumFacing == EnumFacing.EAST) {
                    unmodifiableIterator = blockPos.func_177974_f();
                }
                if (enumFacing == EnumFacing.SOUTH) {
                    unmodifiableIterator = blockPos.func_177968_d();
                }
                if (enumFacing == EnumFacing.WEST) {
                    unmodifiableIterator = blockPos.func_177976_e();
                }
                break block22;
            }
            if (enumFacing == EnumFacing.NORTH) {
                unmodifiableIterator = blockPos.func_177968_d();
            }
            if (enumFacing == EnumFacing.EAST) {
                unmodifiableIterator = blockPos.func_177976_e();
            }
            if (enumFacing == EnumFacing.SOUTH) {
                unmodifiableIterator = blockPos.func_177978_c();
            }
            if (enumFacing == EnumFacing.WEST) {
                unmodifiableIterator = blockPos.func_177974_f();
            }
        }
        try {
            if (unmodifiableIterator == null) {
                System.out.println("bed is fucked up - it appears to be positioned vertically (wtf?)");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw b1.a(runtimeException);
        }
        return unmodifiableIterator;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static class a {
        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void c(ClientChatEvent clientChatEvent) {
            try {
                if (!((Boolean)Launch.blackboard.get("fml.deobfuscatedEnvironment")).booleanValue()) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b1$a.a(runtimeException);
            }
            try {
                if (!"resetcolor".equalsIgnoreCase(clientChatEvent.getMessage())) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw com.schnurritv.sexmod.b1$a.a(runtimeException);
            }
            bf.a();
            bu_0.b();
            bg_0.a();
            bb.b();
        }

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void b(ClientChatEvent clientChatEvent) {
            float f2;
            int n2;
            try {
                if (!((Boolean)Launch.blackboard.get("fml.deobfuscatedEnvironment")).booleanValue()) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            String string = clientChatEvent.getOriginalMessage();
            String[] stringArray = string.split(" ");
            try {
                if (stringArray.length != 3) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            try {
                if (!"set".equalsIgnoreCase(stringArray[0])) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            try {
                n2 = Integer.parseInt(stringArray[1]);
                f2 = Float.parseFloat(stringArray[2]);
                if (a.length - 1 < n2) {
                    return;
                }
            }
            catch (Exception exception) {
                return;
            }
            Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString(String.format("%sSet dev float N.%s from %s to %s", TextFormatting.GRAY, n2, Float.valueOf(a[n2]), Float.valueOf(f2))));
            b1.a[n2] = f2;
            clientChatEvent.setCanceled(true);
        }

        @SideOnly(value=Side.CLIENT)
        @SubscribeEvent
        public void a(ClientChatEvent clientChatEvent) {
            int n2;
            try {
                if (!((Boolean)Launch.blackboard.get("fml.deobfuscatedEnvironment")).booleanValue()) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            String string = clientChatEvent.getOriginalMessage();
            String[] stringArray = string.split(" ");
            try {
                if (stringArray.length != 2) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            try {
                if (!"get".equalsIgnoreCase(stringArray[0])) {
                    return;
                }
            }
            catch (Exception exception) {
                throw com.schnurritv.sexmod.b1$a.a(exception);
            }
            try {
                n2 = Integer.parseInt(stringArray[1]);
                if (a.length - 1 < n2) {
                    return;
                }
            }
            catch (Exception exception) {
                return;
            }
            Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString(String.format("%sdev float N.%s is %s", TextFormatting.YELLOW, n2, Float.valueOf(a[n2]))));
            clientChatEvent.setCanceled(true);
        }

        private static Exception a(Exception exception) {
            return exception;
        }
    }
}

