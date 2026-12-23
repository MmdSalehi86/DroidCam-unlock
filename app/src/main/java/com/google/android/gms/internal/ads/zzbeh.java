package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbeh extends zzbee implements zzbej {
    public zzbeh(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.ads.zzbej
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final Bundle mo30914RSAaYbLdHg(Bundle bundle) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, bundle);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, Bundle.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return bundle2;
    }
}
