package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdo extends zzbee implements zzdq {
    public zzdo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    /* JADX INFO: renamed from: ኃÍ㸬kォF㙕V㒇çቼOᒭÕㅶØ㟄XᯒÞ㫠ö㕷Ò㰯äᆌoⲶB, reason: contains not printable characters */
    public final void mo26705kFVOXoB(zzt zztVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zztVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo26706RSAaYb() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }
}
