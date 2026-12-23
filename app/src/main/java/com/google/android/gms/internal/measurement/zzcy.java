package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcy extends zzbl implements zzda {
    public zzcy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo42357RSAaYb() {
        Parcel parcelM42315Cixm = m42315Cixm(2, m42313AaYbLdH());
        int i = parcelM42315Cixm.readInt();
        parcelM42315Cixm.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final void mo42358vIEcrQTnpuWeUz(String str, String str2, Bundle bundle, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(1, parcelM42313AaYbLdH);
    }
}
