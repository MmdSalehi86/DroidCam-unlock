package com.google.android.gms.ads.internal.util;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm extends zzbee implements zzbo {
    public zzbm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zze(IObjectWrapper iObjectWrapper, String str, String str2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        parcelM30905Cixm.writeString(str);
        parcelM30905Cixm.writeString(str2);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final void zzf(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zzg(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzaVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }
}
