package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class M {
    public final RectF a;
    public final ArrayList b;
    public final int c;
    public final int d;

    public M(RectF rectF, ArrayList arrayList, int i, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rectF, "visibleRect");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "obstructions");
        this.a = rectF;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, m.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, m.b) && this.c == m.c && this.d == m.d;
    }

    public final int hashCode() {
        return this.d + Ai.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ExposureInputData(visibleRect=" + this.a + ", obstructions=" + this.b + ", screenWidth=" + this.c + ", screenHeight=" + this.d + ")";
    }
}
