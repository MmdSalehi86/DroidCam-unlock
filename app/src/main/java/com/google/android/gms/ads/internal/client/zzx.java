package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzx> CREATOR = new zzy();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f24218hKqkFVOX;

    public zzx(int i) {
        this.f24218hKqkFVOX = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f24218hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, i2);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }
}
