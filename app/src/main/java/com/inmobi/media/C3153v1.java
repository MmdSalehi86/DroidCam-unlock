package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3153v1 {
    public final int a;
    public final int b;

    public C3153v1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3153v1)) {
            return false;
        }
        C3153v1 c3153v1 = (C3153v1) obj;
        return this.a == c3153v1.a && this.b == c3153v1.b;
    }

    public final int hashCode() {
        return this.b + (this.a * 31);
    }

    public final String toString() {
        return "BannerSize(widthDp=" + this.a + ", heightDp=" + this.b + ")";
    }
}
