package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3100t0 {
    public final C3075s1 a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final byte e;
    public final String f;

    public C3100t0(C3075s1 c3075s1, String str, Boolean bool, String str2, byte b, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3075s1, "adUnitTelemetry");
        this.a = c3075s1;
        this.b = str;
        this.c = bool;
        this.d = str2;
        this.e = b;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3100t0)) {
            return false;
        }
        C3100t0 c3100t0 = (C3100t0) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3100t0.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3100t0.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c3100t0.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, c3100t0.d) && this.e == c3100t0.e && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, c3100t0.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (this.e + ((this.d.hashCode() + ((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        C3075s1 c3075s1 = this.a;
        String str = this.b;
        Boolean bool = this.c;
        String str2 = this.d;
        byte b = this.e;
        return "AdNotReadyMetadata(adUnitTelemetry=" + c3075s1 + ", creativeType=" + str + ", isRewarded=" + bool + ", markupType=" + str2 + ", adState=" + ((int) b) + ", impressionId=" + this.f + ")";
    }
}
