package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: renamed from: com.inmobi.media.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2845j4 extends AbstractC3208x4 {
    public final String a;
    public final int b;
    public final long c;

    public C2845j4(int i, long j, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "configType");
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2845j4)) {
            return false;
        }
        C2845j4 c2845j4 = (C2845j4) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2845j4.a) && this.b == c2845j4.b && this.c == c2845j4.c;
    }

    public final int hashCode() {
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.c) + Ai.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ConfigFailure(configType=" + this.a + ", errorCode=" + this.b + ", lastUpdatedTimestamp=" + this.c + ")";
    }
}
