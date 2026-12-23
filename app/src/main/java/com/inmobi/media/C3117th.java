package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3117th extends AbstractC3169vh {
    public final int a;
    public final String b;

    public C3117th(String str, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3117th)) {
            return false;
        }
        C3117th c3117th = (C3117th) obj;
        return this.a == c3117th.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3117th.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "Failure(statusCode=" + this.a + ", message=" + this.b + ")";
    }
}
