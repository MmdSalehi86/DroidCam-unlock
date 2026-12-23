package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgb extends com.google.android.gms.internal.measurement.zzbl implements zzgd {
    public zzgb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzgd
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void mo44873RSAaYbLdHgwGPDjt(List list) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeTypedList(list);
        m42312xa7fb02d5(2, parcelM42313AaYbLdH);
    }
}
