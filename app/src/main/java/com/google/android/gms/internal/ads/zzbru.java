package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbru extends zzbee implements zzbrw {
    public zzbru(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbrw
    /* JADX INFO: renamed from: ᔱñ㡲å㦛iₒxᯅmዠËጟë㺖㧅ᡅạ㬲㼩ⱄⲊᓆ㒷ⶭᚔᒣጂ㣓㠗㿳 */
    public final void mo26814ixm(List list) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeTypedList(list);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
