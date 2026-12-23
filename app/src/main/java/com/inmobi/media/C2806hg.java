package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2806hg {
    public final String a;
    public final String b;
    public final Map c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final int g;
    public final String h;
    public final long i;
    public final Long j;
    public final Bi k;

    public C2806hg(String str, String str2, Map map, boolean z, String str3, boolean z2, int i, String str4, long j, Long l, Bi bi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "id");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "headers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "priority");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "ownerId");
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = z;
        this.e = str3;
        this.f = z2;
        this.g = i;
        this.h = str4;
        this.i = j;
        this.j = l;
        this.k = bi;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2806hg)) {
            return false;
        }
        C2806hg c2806hg = (C2806hg) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2806hg.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2806hg.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c2806hg.c) && this.d == c2806hg.d && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c2806hg.e) && this.f == c2806hg.f && this.g == c2806hg.g && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.h, c2806hg.h) && this.i == c2806hg.i && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.j, c2806hg.j) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.k, c2806hg.k);
    }

    public final int hashCode() {
        int iM22785zyhKqkFVOX = (AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.i) + ((this.h.hashCode() + Ai.a(this.g, (AbstractC1606lCixm.m22674zyhKqkFVOX(this.f) + ((this.e.hashCode() + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31;
        Long l = this.j;
        int iHashCode = (iM22785zyhKqkFVOX + (l == null ? 0 : l.hashCode())) * 31;
        Bi bi = this.k;
        return iHashCode + (bi != null ? bi.hashCode() : 0);
    }

    public final String toString() {
        return "Ping(url=" + this.a + ", id=" + this.b + ", headers=" + this.c + ", allowRedirects=" + this.d + ", priority=" + this.e + ", ackRequired=" + this.f + ", retryCount=" + this.g + ", ownerId=" + this.h + ", createdAt=" + this.i + ", retryAfterTimestamp=" + this.j + ", telemetryData=" + this.k + ")";
    }
}
