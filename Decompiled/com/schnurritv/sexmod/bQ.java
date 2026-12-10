/*
 * Decompiled with CFR 0.152.
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.f;

public enum bQ {
    GIRL_SPECIFIC,
    HEAD(0, "customHead"),
    FOOT_L(60, "customShoeL"),
    FOOT_R(80, "customShoeR"),
    HAND_L(100, "customHandL"),
    HAND_R(120, "customHandR"),
    CUSTOM_BONE(140);

    public static final String SEPARATOR = "#";
    public int buttonIDPlus;
    public int buttonIDMinus;
    public String boneName = null;
    public int iconXPos = 0;

    private bQ() {
    }

    private bQ(int n2) {
        this.iconXPos = n2;
    }

    private bQ(int n2, String string2) {
        this.iconXPos = n2;
        this.boneName = string2;
        ++f.h;
        this.buttonIDPlus = f.h++;
        this.buttonIDMinus = f.h;
    }

    public static int a() {
        return bQ.values().length - 2;
    }
}

