package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzbvc;

/* JADX INFO: loaded from: classes2.dex */
public final class zzct extends zzbee implements zzcv {
    public zzct(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcv
    public final zzbvc getAdapterCreator() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        zzbvc zzbvcVarM31774hKqkFVOXoBRS = zzbvb.m31774hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbvcVarM31774hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcv
    public final zzez getLiteSdkVersion() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, m30905Cixm());
        zzez zzezVar = (zzez) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, zzez.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return zzezVar;
    }
}
