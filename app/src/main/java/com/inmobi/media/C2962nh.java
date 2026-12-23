package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2962nh {
    public int a = 0;
    public int b = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2962nh)) {
            return false;
        }
        C2962nh c2962nh = (C2962nh) obj;
        return this.a == c2962nh.a && this.b == c2962nh.b;
    }

    public final int hashCode() {
        return this.b + (this.a * 31);
    }

    public final String toString() {
        return "PurchaseData(noOfInAppPurchases=" + this.a + ", noOfSubscriptions=" + this.b + ")";
    }
}
