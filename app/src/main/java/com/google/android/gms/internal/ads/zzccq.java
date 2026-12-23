package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccq extends zzbee implements IInterface {
    public zzccq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m32145ZsNJMlCi(zzccf zzccfVar, String str, String str2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzccfVar);
        parcelM30905Cixm.writeString(str);
        parcelM30905Cixm.writeString(str2);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }
}
