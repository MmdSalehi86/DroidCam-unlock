package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.inmobi.media.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2878kb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(parcel, "parcel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(parcel, "parcel");
        long j = parcel.readLong();
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        String str5 = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        String str6 = string6 == null ? "" : string6;
        boolean z = parcel.readByte() != 0;
        String string7 = parcel.readString();
        C2930mb c2930mb = new C2930mb(j, str, str2, str3, str4, str5, str6, z, string7 == null ? "" : string7);
        String string8 = parcel.readString();
        C2904lb c2904lb = new C2904lb(c2930mb, string8 == null ? "" : string8, parcel.readInt(), parcel.readLong());
        c2904lb.e = parcel.readInt();
        c2904lb.f = parcel.readString();
        return c2904lb;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new C2904lb[i];
    }
}
