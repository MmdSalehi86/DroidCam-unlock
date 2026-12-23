package com.inmobi.media;

import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3127u1 {
    public final Map a;
    public final C3153v1 b;

    public C3127u1(Map map, C3153v1 c3153v1) {
        this.a = map;
        this.b = c3153v1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3127u1)) {
            return false;
        }
        C3127u1 c3127u1 = (C3127u1) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3127u1.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3127u1.b);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        C3153v1 c3153v1 = this.b;
        return iHashCode + (c3153v1 != null ? c3153v1.hashCode() : 0);
    }

    public final String toString() {
        return "BannerLoadResolution(extras=" + this.a + ", adaptiveSize=" + this.b + ")";
    }
}
