/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.feature.WorldGenerator
 *  net.minecraftforge.fml.common.IWorldGenerator
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ab_0;
import com.schnurritv.sexmod.au_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bk_0;
import com.schnurritv.sexmod.ct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

/*
 * Renamed from com.schnurritv.sexmod.t
 */
public class t_0
implements IWorldGenerator {
    public static final int c = 6;
    static final double a = (double)0.004f;
    public static boolean b = true;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void generate(Random random, int n2, int n3, World world, IChunkGenerator iChunkGenerator, IChunkProvider iChunkProvider) {
        try {
            if (!b) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        try {
            if (world.func_175624_G() == WorldType.field_77138_c) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        try {
            switch (world.field_73011_w.getDimension()) {
                case 0: {
                    this.a(new ab_0("jenny"), world, random, n2, n3, new HashSet<Biome>(Arrays.asList(Biomes.field_76772_c, Biomes.field_76767_f)), new Vec3i(9, 4, 9), 1, true, true, 120);
                    this.a(new ab_0("ellie"), world, random, n2, n3, new HashSet<Biome>(Arrays.asList(Biomes.field_150578_U, Biomes.field_150584_S, Biomes.field_76768_g, Biomes.field_150585_R)), new Vec3i(30, 27, 26), 9, true, false, 150);
                    this.a(new au_0("bia"), world, random, n2, n3, new HashSet<Biome>(Arrays.asList(Biomes.field_150583_P, Biomes.field_185448_Z)), new Vec3i(11, 9, 15), 2, true, true, 4);
                    this.a(new ab_0("luna"), world, random, n2, n3, new HashSet<Biome>(Arrays.asList(Biomes.field_76771_b, Biomes.field_150575_M)), new Vec3i(3, 7, 10), 0, false, false, 350);
                    this.a(world, random, n2, n3);
                    this.b(world, random, n2, n3);
                    return;
                }
                case 1: {
                    return;
                }
            }
            return;
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
    }

    void b(World world, Random random, int n2, int n3) {
        Vec3d vec3d;
        Material material;
        BlockPos blockPos;
        ArrayList<BlockPos> arrayList;
        BlockPos blockPos2;
        int n4;
        int n5;
        int n6;
        block49: {
            n6 = 16 * n2 + 3;
            n5 = 16 * n3 + 3;
            n4 = random.nextInt(255);
            blockPos2 = new BlockPos(n6, n4, n5);
            arrayList = new ArrayList<BlockPos>();
            for (int j = 0; j <= ct.ad.func_177958_n(); ++j) {
                for (int k = -1; k <= ct.ad.func_177956_o(); ++k) {
                    for (int i2 = 0; i2 <= ct.ad.func_177952_p(); ++i2) {
                        block46: {
                            blockPos = blockPos2.func_177982_a(j, k, i2);
                            material = world.func_180495_p(blockPos).func_185904_a();
                            boolean bl2 = material.func_76220_a();
                            try {
                                block47: {
                                    try {
                                        try {
                                            if (bl2) break block46;
                                            if (k == -1) break block47;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw t_0.a(runtimeException);
                                        }
                                        if (k != ct.ad.func_177956_o()) break block46;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw t_0.a(runtimeException);
                                    }
                                }
                                return;
                            }
                            catch (RuntimeException runtimeException) {
                                throw t_0.a(runtimeException);
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        block48: {
                                            try {
                                                try {
                                                    try {
                                                        if (j == 0 || j == ct.ad.func_177958_n()) break block48;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw t_0.a(runtimeException);
                                                    }
                                                    if (i2 == 0) break block48;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw t_0.a(runtimeException);
                                                }
                                                if (i2 != ct.ad.func_177952_p()) continue;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw t_0.a(runtimeException);
                                            }
                                        }
                                        if (k != 0) continue;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw t_0.a(runtimeException);
                                    }
                                    if (!world.func_175623_d(blockPos)) continue;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw t_0.a(runtimeException);
                                }
                                if (!world.func_175623_d(blockPos.func_177984_a())) continue;
                            }
                            catch (RuntimeException runtimeException) {
                                throw t_0.a(runtimeException);
                            }
                            arrayList.add(blockPos);
                            continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw t_0.a(runtimeException);
                        }
                    }
                }
            }
            try {
                try {
                    if (arrayList.size() != 0 && arrayList.size() <= 4) break block49;
                }
                catch (RuntimeException runtimeException) {
                    throw t_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw t_0.a(runtimeException);
            }
        }
        BlockPos blockPos3 = null;
        Rotation rotation = arrayList.iterator();
        while (rotation.hasNext()) {
            BlockPos blockPos4;
            blockPos = blockPos4 = (BlockPos)rotation.next();
            material = blockPos2.func_177982_a(6, 0, 6);
            blockPos = blockPos.func_177973_b((Vec3i)material);
            try {
                if (Math.abs(blockPos.func_177958_n()) == Math.abs(blockPos.func_177952_p())) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw t_0.a(runtimeException);
            }
            try {
                if (Math.abs(blockPos.func_177958_n()) == Math.abs(blockPos.func_177952_p()) - 1) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw t_0.a(runtimeException);
            }
            try {
                if (Math.abs(blockPos.func_177958_n()) - 1 == Math.abs(blockPos.func_177952_p())) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw t_0.a(runtimeException);
            }
            blockPos3 = blockPos;
            break;
        }
        try {
            if (blockPos3 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        blockPos = new Vec3i(0, 0, 0);
        float f2 = 0.0f;
        if (blockPos3.func_177952_p() == -6) {
            rotation = Rotation.NONE;
            vec3d = ct.V;
            f2 = 180.0f;
        } else if (blockPos3.func_177958_n() == 5) {
            rotation = Rotation.CLOCKWISE_90;
            vec3d = ct.aj;
            blockPos = new Vec3i(ct.ad.func_177958_n() - 1, 0, 0);
            f2 = -90.0f;
        } else if (blockPos3.func_177952_p() == 5) {
            rotation = Rotation.CLOCKWISE_180;
            vec3d = ct.Z;
            blockPos = new Vec3i(ct.ad.func_177958_n() - 1, 0, ct.ad.func_177952_p() - 1);
        } else {
            rotation = Rotation.COUNTERCLOCKWISE_90;
            vec3d = ct.ao;
            blockPos = new Vec3i(0, 0, ct.ad.func_177952_p() - 1);
            f2 = 90.0f;
        }
        new ab_0("goblin").a(world, blockPos2.func_177982_a(0, -1, 0).func_177971_a((Vec3i)blockPos), rotation);
        vec3d.func_72441_c((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
        vec3d = new Vec3d((double)blockPos2.func_177958_n() + vec3d.field_72450_a + 0.5, (double)blockPos2.func_177956_o() + vec3d.field_72448_b, (double)blockPos2.func_177952_p() + vec3d.field_72449_c + 0.5);
        ct ct2 = new ct(world, true, f2, vec3d);
        ct2.field_98038_p = true;
        world.func_72838_d((Entity)ct2);
        System.out.println("generated @ " + n6 + " " + n4 + " " + n5);
        world.func_72964_e(n2, n3).func_76630_e();
    }

    void a(World world, Random random, int n2, int n3) {
        try {
            if (random.nextDouble() > (double)0.004f) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        int n4 = n2 * 16 + 8;
        int n5 = n3 * 16 + 8;
        int n6 = b1.a(world, n4, n5);
        try {
            if (world.func_180495_p(new BlockPos(n4, n6, n5)).func_185904_a().func_76224_d()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        bk_0.a(world, new Vec3d((double)n4, (double)n6, (double)n5));
    }

    private void a(WorldGenerator worldGenerator, World world, Random random, int n2, int n3, HashSet<Biome> hashSet, Vec3i vec3i, int n4, boolean bl2, boolean bl3, int n5) {
        int n6;
        int n7;
        int n8;
        try {
            if (random.nextInt(n5) != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        int n9 = n2 * 16 + (16 - vec3i.func_177958_n()) / 2;
        int n10 = n3 * 16 + (16 - vec3i.func_177952_p()) / 2;
        Biome biome = world.field_73011_w.getBiomeForCoords(new BlockPos(n9, 80, n10));
        try {
            if (!hashSet.contains(biome)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        int n11 = Integer.MIN_VALUE;
        int n12 = Integer.MAX_VALUE;
        for (n8 = n9; n8 < n9 + vec3i.func_177958_n(); ++n8) {
            for (n7 = n10; n7 < n10 + vec3i.func_177952_p(); ++n7) {
                block27: {
                    n6 = b1.a(world, n8, n7);
                    try {
                        try {
                            if (!bl3 || world.func_180495_p(new BlockPos(n8, n6, n7)).func_177230_c() != Blocks.field_150355_j) break block27;
                        }
                        catch (RuntimeException runtimeException) {
                            throw t_0.a(runtimeException);
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw t_0.a(runtimeException);
                    }
                }
                if (n6 > n11) {
                    n11 = n6;
                }
                if (n6 >= n12) continue;
                n12 = n6;
            }
        }
        try {
            if (n11 - n12 > n4) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        n8 = n11;
        try {
            worldGenerator.func_180709_b(world, random, new BlockPos(n9, n8, n10));
            if (!bl2) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw t_0.a(runtimeException);
        }
        n7 = 1;
        n6 = n8 - 1;
        while (n7 != 0) {
            n7 = 0;
            vec3i = new Vec3i(vec3i.func_177958_n() + 2, 0, vec3i.func_177952_p() + 2);
            --n10;
            for (int j = --n9; j < n9 + vec3i.func_177958_n(); ++j) {
                for (int k = n10; k < n10 + vec3i.func_177952_p(); ++k) {
                    IBlockState iBlockState;
                    BlockPos blockPos = new BlockPos(j, n6, k);
                    IBlockState iBlockState2 = world.func_180495_p(blockPos);
                    try {
                        if (!iBlockState2.func_177230_c().func_176205_b((IBlockAccess)world, blockPos)) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw t_0.a(runtimeException);
                    }
                    try {
                        iBlockState = world.func_175678_i(blockPos) ? Blocks.field_150349_c.func_176223_P() : Blocks.field_150346_d.func_176223_P();
                    }
                    catch (RuntimeException runtimeException) {
                        throw t_0.a(runtimeException);
                    }
                    iBlockState2 = iBlockState;
                    world.func_175656_a(blockPos, iBlockState2);
                    n7 = 1;
                }
            }
            --n6;
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

