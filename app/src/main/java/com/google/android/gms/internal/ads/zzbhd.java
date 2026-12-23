package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhd extends zzbee implements IInterface {
    public zzbhd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final zzbgy m31058Cixm(zzbhb zzbhbVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzbhbVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, parcelM30905Cixm);
        zzbgy zzbgyVar = (zzbgy) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, zzbgy.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return zzbgyVar;
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final long m31059XoB(zzbhb zzbhbVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzbhbVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, parcelM30905Cixm);
        long j = parcelM30903AaYbLdH.readLong();
        parcelM30903AaYbLdH.recycle();
        return j;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final zzbgy m31060ZsNJMlCi(zzbhb zzbhbVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzbhbVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        zzbgy zzbgyVar = (zzbgy) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, zzbgy.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return zzbgyVar;
    }
}
