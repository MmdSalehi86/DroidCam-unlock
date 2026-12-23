package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbrr extends zzbee implements zzbrt {
    public zzbrr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo31691ixm(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        m30904DjtfZsNJ(3, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo31692ixm() {
        m30904DjtfZsNJ(2, m30905Cixm());
    }
}
