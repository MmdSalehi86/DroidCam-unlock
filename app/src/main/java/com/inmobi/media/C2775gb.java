package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2775gb {
    public final int a;
    public final Integer b;

    public C2775gb(int i) {
        this.a = i;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2775gb)) {
            return false;
        }
        C2775gb c2775gb = (C2775gb) obj;
        return this.a == c2775gb.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2775gb.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        Integer num = this.b;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "OpenRequestResultData(result=" + this.a + ", errorCode=" + this.b + ")";
    }

    public C2775gb(int i, Integer num) {
        this.a = i;
        this.b = num;
    }
}
