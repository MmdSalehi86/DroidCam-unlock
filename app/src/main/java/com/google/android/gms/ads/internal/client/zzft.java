package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzft extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzft> CREATOR = new zzfu();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f24137hKqkFVOX;

    public zzft(String str) {
        this.f24137hKqkFVOX = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f24137hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 15, str, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
