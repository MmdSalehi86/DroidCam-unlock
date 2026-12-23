package com.inmobi.media;

import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class Z2 {
    public final int a;
    public final String b;
    public final Map c;
    public final boolean d;
    public final boolean e;
    public int f;
    public long g;
    public final long h;

    public Z2(int i, String str, Map map, boolean z, boolean z2, int i2, long j, long j2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = i;
        this.b = str;
        this.c = map;
        this.d = z;
        this.e = z2;
        this.f = i2;
        this.g = j;
        this.h = j2;
    }

    public /* synthetic */ Z2(String str, boolean z, boolean z2, int i, int i2) {
        this(new Random().nextInt() & Integer.MAX_VALUE, str, null, z, z2, i, System.currentTimeMillis(), System.currentTimeMillis());
    }
}
