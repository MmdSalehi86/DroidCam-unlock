package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Ze extends AbstractC2624af {
    public final String a;
    public final Map b;
    public final Ok c;
    public final Pi d;
    public final Vi e;
    public final boolean f;

    public Ze(String str, Map map, Ok ok, Pi pi, Vi vi, int i) {
        map = (i & 2) != 0 ? null : map;
        ok = (i & 4) != 0 ? null : ok;
        vi = (i & 16) != 0 ? null : vi;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = str;
        this.b = map;
        this.c = ok;
        this.d = pi;
        this.e = vi;
        this.f = true;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final Map a() {
        return this.b;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final Vi b() {
        return this.e;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ze)) {
            return false;
        }
        Ze ze = (Ze) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, ze.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, ze.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, ze.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, ze.d) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, ze.e) && this.f == ze.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Ok ok = this.c;
        int iHashCode3 = (iHashCode2 + (ok == null ? 0 : ok.hashCode())) * 31;
        Pi pi = this.d;
        int iHashCode4 = (iHashCode3 + (pi == null ? 0 : pi.hashCode())) * 31;
        Vi vi = this.e;
        return AbstractC1606lCixm.m22674zyhKqkFVOX(this.f) + ((iHashCode4 + (vi != null ? vi.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PostRequest(url='" + this.a + "', headers=" + this.b + ", body=" + this.d + ", retryPolicy=" + this.e + ", timeouts=" + this.c + ", followRedirects=" + this.f + ")";
    }
}
