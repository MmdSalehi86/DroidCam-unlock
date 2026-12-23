package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcek extends zzbee implements zzcem {
    public zzcek(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzcem
    /* JADX INFO: renamed from: 㠿DℰjᙻÇ㷲t㤓âΏÛ㓇fគÁᣃàỨZⲒè㿥Ù㚘sベNႱJ㸷À㴿ðᬮM㼏éᓖúᚾlỦþ㻀ùᴢò㱠ÿ */
    public final void mo27654DjtfZsNJMl(IObjectWrapper iObjectWrapper, zzceq zzceqVar, zzcej zzcejVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzceqVar);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzcejVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
