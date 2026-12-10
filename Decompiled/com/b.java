/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.profiler.Profiler
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.DimensionType
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.GameType
 *  net.minecraft.world.MinecraftException
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldProvider
 *  net.minecraft.world.WorldSettings
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.BiomePlains
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraft.world.chunk.storage.IChunkLoader
 *  net.minecraft.world.gen.structure.template.TemplateManager
 *  net.minecraft.world.storage.IPlayerFileData
 *  net.minecraft.world.storage.ISaveHandler
 *  net.minecraft.world.storage.WorldInfo
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com;

import java.io.File;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.profiler.Profiler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameType;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomePlains;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class b
extends WorldClient {
    public Biome getBiomeForCoordsBody(BlockPos blockPos) {
        return new BiomePlains(false, new Biome.BiomeProperties("Plains").func_185398_c(0.125f).func_185400_d(0.05f).func_185400_d(0.8f).func_185395_b(0.4f));
    }

    public void func_175685_c(BlockPos blockPos, Block block, boolean bl2) {
        super.func_175685_c(blockPos, block, bl2);
    }

    public void markAndNotifyBlock(BlockPos blockPos, Chunk chunk, IBlockState iBlockState, IBlockState iBlockState2, int n) {
    }

    public float getSunBrightnessFactor(float f2) {
        return 1.0f;
    }

    @SideOnly(value=Side.CLIENT)
    public float getSunBrightnessBody(float f2) {
        return 1.0f;
    }

    public void updateWeatherBody() {
    }

    public boolean canBlockFreezeBody(BlockPos blockPos, boolean bl2) {
        return false;
    }

    public boolean canSnowAtBody(BlockPos blockPos, boolean bl2) {
        return false;
    }

    public b() {
        super((NetHandlerPlayClient)new com.c(Minecraft.func_71410_x()), new WorldSettings(0L, GameType.SURVIVAL, false, false, WorldType.field_77138_c), 0, EnumDifficulty.HARD, new Profiler());
        this.field_73011_w.func_76558_a((World)this);
    }

    public boolean canMineBlockBody(EntityPlayer entityPlayer, BlockPos blockPos) {
        return false;
    }

    public boolean isSideSolid(BlockPos blockPos, EnumFacing enumFacing) {
        boolean bl2;
        try {
            bl2 = blockPos.func_177956_o() <= 63;
        }
        catch (RuntimeException runtimeException) {
            throw b.a(runtimeException);
        }
        return bl2;
    }

    public boolean isSideSolid(BlockPos blockPos, EnumFacing enumFacing, boolean bl2) {
        boolean bl3;
        try {
            bl3 = blockPos.func_177956_o() <= 63;
        }
        catch (RuntimeException runtimeException) {
            throw b.a(runtimeException);
        }
        return bl3;
    }

    public int countEntities(EnumCreatureType enumCreatureType, boolean bl2) {
        return 0;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    protected static class a
    extends WorldProvider {
        protected a() {
        }

        public void setDimension(int n) {
        }

        public String getSaveFolder() {
            return null;
        }

        public BlockPos getRandomizedSpawnPoint() {
            return new BlockPos(0, 64, 0);
        }

        public boolean shouldMapSpin(String string, double d2, double d3, double d4) {
            return false;
        }

        public int getRespawnDimension(EntityPlayerMP entityPlayerMP) {
            return 0;
        }

        public Biome getBiomeForCoords(BlockPos blockPos) {
            return new BiomePlains(false, new Biome.BiomeProperties("Plains").func_185398_c(0.125f).func_185400_d(0.05f).func_185400_d(0.8f).func_185395_b(0.4f));
        }

        public boolean isDaytime() {
            return true;
        }

        public void setAllowedSpawnTypes(boolean bl2, boolean bl3) {
        }

        public void calculateInitialWeather() {
        }

        public void updateWeather() {
        }

        public boolean canBlockFreeze(BlockPos blockPos, boolean bl2) {
            return false;
        }

        public boolean canSnowAt(BlockPos blockPos, boolean bl2) {
            return false;
        }

        public long getSeed() {
            return 1L;
        }

        public long getWorldTime() {
            return 1L;
        }

        public void setWorldTime(long l) {
        }

        public boolean canMineBlock(EntityPlayer entityPlayer, BlockPos blockPos) {
            return false;
        }

        public boolean isBlockHighHumidity(BlockPos blockPos) {
            return false;
        }

        public int getHeight() {
            return 256;
        }

        public int getActualHeight() {
            return 256;
        }

        public void resetRainAndThunder() {
        }

        public boolean canDoLightning(Chunk chunk) {
            return false;
        }

        public boolean canDoRainSnowIce(Chunk chunk) {
            return false;
        }

        public DimensionType func_186058_p() {
            return DimensionType.OVERWORLD;
        }

        public BlockPos getSpawnPoint() {
            return new BlockPos(0, 64, 0);
        }
    }

    protected static class d
    implements ISaveHandler {
        protected d() {
        }

        @Nullable
        public WorldInfo func_75757_d() {
            return null;
        }

        public void func_75762_c() throws MinecraftException {
        }

        public IChunkLoader func_75763_a(WorldProvider worldProvider) {
            return null;
        }

        public void func_75755_a(WorldInfo worldInfo, NBTTagCompound nBTTagCompound) {
        }

        public void func_75761_a(WorldInfo worldInfo) {
        }

        public IPlayerFileData func_75756_e() {
            return null;
        }

        public void func_75759_a() {
        }

        public File func_75765_b() {
            return null;
        }

        public File func_75758_b(String string) {
            return null;
        }

        public TemplateManager func_186340_h() {
            return new TemplateManager("", Minecraft.func_71410_x().func_184126_aj());
        }
    }

    protected static class c
    implements IChunkProvider {
        protected c() {
        }

        @Nullable
        public Chunk func_186026_b(int n, int n2) {
            return null;
        }

        public Chunk func_186025_d(int n, int n2) {
            return null;
        }

        public boolean func_73156_b() {
            return false;
        }

        public String func_73148_d() {
            return null;
        }

        public boolean func_191062_e(int n, int n2) {
            return true;
        }
    }
}

