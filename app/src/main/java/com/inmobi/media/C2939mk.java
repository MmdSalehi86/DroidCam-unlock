package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2939mk {
    public final String a;
    public final String b;

    public C2939mk(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "tableSchema");
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2939mk)) {
            return false;
        }
        C2939mk c2939mk = (C2939mk) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2939mk.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2939mk.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TableInfo(tableName=" + this.a + ", tableSchema=" + this.b + ")";
    }
}
