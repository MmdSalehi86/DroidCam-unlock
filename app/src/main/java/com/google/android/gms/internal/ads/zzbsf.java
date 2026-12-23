package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbsf extends zzbee implements zzbsh {
    public zzbsf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbsh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo31699ixm() {
        m30904DjtfZsNJ(1, m30905Cixm());
    }

    @Override // com.google.android.gms.internal.ads.zzbsh
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo31700EcrQTnpuWeUz(int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeInt(i);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }
}
