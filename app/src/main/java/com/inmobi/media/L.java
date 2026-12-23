package com.inmobi.media;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public final class L {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final RectF d;

    public L(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4) {
        this.a = rectF;
        this.b = rectF2;
        this.c = rectF3;
        this.d = rectF4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, l.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, l.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, l.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, l.d);
    }

    public final int hashCode() {
        RectF rectF = this.a;
        int iHashCode = (rectF == null ? 0 : rectF.hashCode()) * 31;
        RectF rectF2 = this.b;
        int iHashCode2 = (iHashCode + (rectF2 == null ? 0 : rectF2.hashCode())) * 31;
        RectF rectF3 = this.c;
        int iHashCode3 = (iHashCode2 + (rectF3 == null ? 0 : rectF3.hashCode())) * 31;
        RectF rectF4 = this.d;
        return iHashCode3 + (rectF4 != null ? rectF4.hashCode() : 0);
    }

    public final String toString() {
        return "CurvedEdges(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
