package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnd extends zzbee implements zzbnf {
    public zzbnd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbnf
    /* JADX INFO: renamed from: 㝝H㲷ìῳgῠwᆈáⷜG㩕PᝐDṏjឦÇ㿁t㲖â㕖Ûᦊf〩Á㱵à㳑Z㢴èᇂÙᔾsᕨN㾴J㲩À㨐ð㳴Mẃéეú㧓lᵆþ, reason: contains not printable characters */
    public final void mo31583HgwGPDjtfZsNJMl(zzbmv zzbmvVar, String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbmvVar);
        parcelM30905Cixm.writeString(str);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
