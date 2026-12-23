package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Xe extends AbstractC2624af {
    public final String a;
    public final Map b;
    public final Ok c;
    public final Map d;
    public final Vi e;
    public final boolean f;

    public Xe(String str, HashMap map, Ok ok, Map map2, Vi vi, boolean z, int i) {
        map = (i & 2) != 0 ? null : map;
        ok = (i & 4) != 0 ? null : ok;
        map2 = (i & 8) != 0 ? null : map2;
        vi = (i & 16) != 0 ? null : vi;
        z = (i & 32) != 0 ? true : z;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = str;
        this.b = map;
        this.c = ok;
        this.d = map2;
        this.e = vi;
        this.f = z;
        String strA = AbstractC2779gf.a(str, map2);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "<set-?>");
        this.a = strA;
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
        if (!(obj instanceof Xe)) {
            return false;
        }
        Xe xe = (Xe) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, xe.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, xe.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, xe.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, xe.d) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, xe.e) && this.f == xe.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Ok ok = this.c;
        int iHashCode3 = (iHashCode2 + (ok == null ? 0 : ok.hashCode())) * 31;
        Map map2 = this.d;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Vi vi = this.e;
        return AbstractC1606lCixm.m22674zyhKqkFVOX(this.f) + ((iHashCode4 + (vi != null ? vi.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GetRequest(url='" + this.a + NIUmUeJA.QdYBpciJIBaUo + this.b + ", queryParams=" + this.d + ", retryPolicy=" + this.e + ", timeouts=" + this.c + ", followRedirects=" + this.f + ")";
    }
}
