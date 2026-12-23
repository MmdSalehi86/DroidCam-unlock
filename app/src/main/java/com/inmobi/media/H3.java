package com.inmobi.media;

import android.graphics.Color;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H3 {
    public static final int a(int[] iArr) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr, "<this>");
        if (iArr.length != 4) {
            return -16777216;
        }
        return Color.argb(iArr[0], iArr[1], iArr[2], iArr[3]);
    }
}
