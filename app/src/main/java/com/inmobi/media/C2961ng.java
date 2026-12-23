package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: renamed from: com.inmobi.media.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2961ng {
    public final C2806hg a;
    public final int b;
    public final String c;
    public final long d;

    public C2961ng(C2806hg c2806hg, int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2806hg, "ping");
        this.a = c2806hg;
        this.b = i;
        this.c = str;
        this.d = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2961ng)) {
            return false;
        }
        C2961ng c2961ng = (C2961ng) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2961ng.a) && this.b == c2961ng.b && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c2961ng.c) && this.d == c2961ng.d;
    }

    public final int hashCode() {
        int iA = Ai.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.d) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PingResult(ping=" + this.a + ", statusCode=" + this.b + ", error=" + this.c + ", timestamp=" + this.d + ")";
    }
}
