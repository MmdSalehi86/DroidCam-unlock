package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.inmobi.media.ads.network.common.model.InlineParams;

/* JADX INFO: loaded from: classes3.dex */
public final class Bi {
    public final C3178w0 a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final boolean h;
    public final int i;
    public final C3049r1 j;
    public final Gi k;
    public final String l;
    public final InlineParams m;

    public Bi(C3178w0 c3178w0, String str, String str2, String str3, int i, String str4, String str5, boolean z, int i2, C3049r1 c3049r1, Gi gi, String str6, InlineParams inlineParams) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "placement");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "markupType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "impressionId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "telemetryMetadataBlob");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "creativeType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str5, "creativeId");
        this.a = c3178w0;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = str4;
        this.g = str5;
        this.h = z;
        this.i = i2;
        this.j = c3049r1;
        this.k = gi;
        this.l = str6;
        this.m = inlineParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bi)) {
            return false;
        }
        Bi bi = (Bi) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, bi.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, bi.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, bi.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, bi.d) && this.e == bi.e && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, bi.f) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.g, bi.g) && this.h == bi.h && this.i == bi.i && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.j, bi.j) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.k, bi.k) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l, bi.l) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.m, bi.m);
    }

    public final int hashCode() {
        int iA = Ai.a(this.i, (AbstractC1606lCixm.m22674zyhKqkFVOX(this.h) + ((this.g.hashCode() + ((this.f.hashCode() + Ai.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31, 31);
        C3049r1 c3049r1 = this.j;
        int iHashCode = (iA + (c3049r1 == null ? 0 : c3049r1.hashCode())) * 31;
        Gi gi = this.k;
        int i = (iHashCode + (gi == null ? 0 : gi.a)) * 31;
        String str = this.l;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        InlineParams inlineParams = this.m;
        return iHashCode2 + (inlineParams != null ? inlineParams.hashCode() : 0);
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.a + ", markupType=" + this.b + ", impressionId=" + this.c + ", telemetryMetadataBlob=" + this.d + ", internetAvailabilityAdRetryCount=" + this.e + ", creativeType=" + this.f + ", creativeId=" + this.g + ", isRewarded=" + this.h + ", adIndex=" + this.i + ", adUnitTelemetryData=" + this.j + ", renderViewTelemetryData=" + this.k + ", renderViewId=" + this.l + ", inlineParams=" + this.m + ")";
    }
}
