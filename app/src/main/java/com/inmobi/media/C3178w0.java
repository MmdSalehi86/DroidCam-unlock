package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.dev47apps.obsdroidcam.AbstractC0670gi;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.inmobi.media.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3178w0 implements Parcelable {
    public final long a;
    public final String b;
    public Map c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public boolean l;
    public String m;
    public static final Set n = AbstractC0670gi.m20365RSAaYb("c_applovin", "c_applovincustom");
    public static final Parcelable.Creator<C3178w0> CREATOR = new C3152v0();

    public C3178w0(long j, String str, String str2, String str3) {
        this.h = "";
        this.i = "";
        this.k = "activity";
        this.a = j;
        this.e = str2;
        this.b = str;
        this.f = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3178w0)) {
            return false;
        }
        C3178w0 c3178w0 = (C3178w0) obj;
        return this.a == c3178w0.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.k, c3178w0.k) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3178w0.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c3178w0.e);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.e;
        return this.k.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 30);
    }

    public final String toString() {
        return String.valueOf(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(parcel, "dest");
        parcel.writeLong(this.a);
        parcel.writeString(this.k);
        parcel.writeString(this.e);
    }

    public C3178w0(Parcel parcel) {
        this.h = "";
        this.i = "";
        String str = "activity";
        this.k = "activity";
        this.a = parcel.readLong();
        String string = parcel.readString();
        if (string != null && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(string, "activity") && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(string, "others")) {
            str = "others";
        }
        this.k = str;
        this.e = parcel.readString();
    }
}
