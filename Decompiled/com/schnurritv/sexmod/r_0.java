/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.fml.common.registry.EntityRegistry
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.a8;
import com.schnurritv.sexmod.aV;
import com.schnurritv.sexmod.bH;
import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bm;
import com.schnurritv.sexmod.br;
import com.schnurritv.sexmod.c2;
import com.schnurritv.sexmod.c4;
import com.schnurritv.sexmod.c7;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cQ;
import com.schnurritv.sexmod.cR;
import com.schnurritv.sexmod.cU;
import com.schnurritv.sexmod.cZ;
import com.schnurritv.sexmod.ca;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.ck_0;
import com.schnurritv.sexmod.cn;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.ct_0;
import com.schnurritv.sexmod.cw;
import com.schnurritv.sexmod.k_0;
import com.schnurritv.sexmod.n_0;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityRegistry;

/*
 * Renamed from com.schnurritv.sexmod.r
 */
public class r_0 {
    public static void a() {
        r_0.a("jenny", ck_0.class, k_0.JENNY.npcID, 3286592, 12655237);
        r_0.a("ellie", ca.class, k_0.ELLIE.npcID, 0x161616, 0x980000);
        r_0.a("slime", cZ.class, k_0.SLIME.npcID, 13167780, 8244330);
        r_0.a("bia", bH.class, k_0.BIA.npcID, 7488816, 7254603);
        r_0.a("bee", c4.class, k_0.BEE.npcID, 16701032, 4400155);
        r_0.a("luna", c9.class, k_0.LUNA.npcID, 7881787, 7940422);
        r_0.a("allie", bO.class, k_0.ALLIE.npcID);
        r_0.a("kobold", ca_0.class, k_0.KOBOLD.npcID);
        r_0.a("kobold_egg", c7.class, 4674237);
        r_0.a("goblin", ct.class, k_0.GOBLIN.npcID, 39424, 19456);
        r_0.a("custom_model", a8.class, 6281823);
        r_0.b("player_jenny", cQ.class, k_0.JENNY.playerID);
        r_0.b("player_ellie", cw.class, k_0.ELLIE.playerID);
        r_0.b("player_slime", ct_0.class, k_0.SLIME.playerID);
        r_0.b("player_bia", cR.class, k_0.BIA.playerID);
        r_0.b("player_bee", bm.class, k_0.BEE.playerID);
        r_0.b("player_allie", br.class, k_0.ALLIE.playerID);
        r_0.b("player_luna", c2.class, k_0.LUNA.playerID);
        r_0.b("player_kobold", cn.class, k_0.KOBOLD.playerID);
        r_0.b("player_goblin", cU.class, k_0.GOBLIN.playerID);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation("sexmod:friendly_slime"), aV.class, (String)"friendly_slime", (int)5548484, (Object)Main.instance, (int)50, (int)1, (boolean)true);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation("sexmod:luna_hook"), n_0.class, (String)"luna_hook", (int)4768742, (Object)Main.instance, (int)50, (int)1, (boolean)true);
        EntityRegistry.addSpawn(cZ.class, (int)10, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76780_h, Biomes.field_150599_m});
        EntityRegistry.addSpawn(c4.class, (int)5, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76767_f, Biomes.field_76785_t});
    }

    private static void b(String string, Class<? extends Entity> clazz, int n2) {
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation("sexmod:" + string), clazz, (String)string, (int)n2, (Object)Main.instance, (int)100, (int)1, (boolean)false);
    }

    private static void a(String string, Class<? extends Entity> clazz, int n2, int n3, int n4) {
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation("sexmod:" + string), clazz, (String)string, (int)n2, (Object)Main.instance, (int)50, (int)1, (boolean)true, (int)n3, (int)n4);
    }

    private static void a(String string, Class<? extends Entity> clazz, int n2) {
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation("sexmod:" + string), clazz, (String)"allie", (int)n2, (Object)Main.instance, (int)50, (int)1, (boolean)true);
    }
}

