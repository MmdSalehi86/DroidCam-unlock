package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbo extends zzbl implements zzbq {
    public zzbo(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbq
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final Bundle mo42323RSAaYbLdHg(Bundle bundle) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        Parcel parcelM42315Cixm = m42315Cixm(1, parcelM42313AaYbLdH);
        Bundle bundle2 = (Bundle) zzbn.m42317EcrQTnpuWeUzy(parcelM42315Cixm, Bundle.CREATOR);
        parcelM42315Cixm.recycle();
        return bundle2;
    }
}
