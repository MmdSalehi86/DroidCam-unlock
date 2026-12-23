package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: renamed from: com.inmobi.media.lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2904lb implements Parcelable {
    public static final C2878kb CREATOR = new C2878kb();
    public final C2930mb a;
    public final String b;
    public final int c;
    public final long d;
    public int e;
    public String f;

    public C2904lb(C2930mb c2930mb, String str, int i, long j) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2930mb, "landingPageTelemetryMetaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "urlType");
        this.a = c2930mb;
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = -1;
    }

    public static C2904lb a(C2904lb c2904lb) {
        C2930mb c2930mb = c2904lb.a;
        String str = c2904lb.b;
        int i = c2904lb.c;
        long j = c2904lb.d;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2930mb, "landingPageTelemetryMetaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "urlType");
        return new C2904lb(c2930mb, str, i, j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2904lb)) {
            return false;
        }
        C2904lb c2904lb = (C2904lb) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2904lb.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2904lb.b) && this.c == c2904lb.c && this.d == c2904lb.d;
    }

    public final int hashCode() {
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.d) + Ai.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "LandingPageTelemetryControlInfo(landingPageTelemetryMetaData=" + this.a + ", urlType=" + this.b + ", counter=" + this.c + ", startTime=" + this.d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(parcel, "parcel");
        parcel.writeLong(this.a.a);
        parcel.writeString(this.a.b);
        parcel.writeString(this.a.c);
        parcel.writeString(this.a.d);
        parcel.writeString(this.a.e);
        parcel.writeString(this.a.f);
        parcel.writeString(this.a.g);
        parcel.writeByte(this.a.h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.a.i);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
    }
}
