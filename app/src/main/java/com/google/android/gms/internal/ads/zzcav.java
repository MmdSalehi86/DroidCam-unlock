package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcav extends zzbee implements IInterface {
    public zzcav(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public final void m32053ZsNJMl(com.google.android.gms.ads.internal.util.zzba zzbaVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzbaVar);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m32054ZsNJMlCi(String str, zzcam zzcamVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        zzbeg.m30908ixm(parcelM30905Cixm, zzcamVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
