package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyn extends zzbee implements IInterface {
    public zzfyn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m36553Cixm(zzfyg zzfygVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzfygVar);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final zzfyu m36554XoB(zzfys zzfysVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzfysVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, parcelM30905Cixm);
        zzfyu zzfyuVar = (zzfyu) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, zzfyu.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return zzfyuVar;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final zzfyl m36555ZsNJMlCi(zzfyj zzfyjVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzfyjVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        zzfyl zzfylVar = (zzfyl) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, zzfyl.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return zzfylVar;
    }
}
