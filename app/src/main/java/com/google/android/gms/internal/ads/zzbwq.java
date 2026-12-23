package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwq extends zzbee implements zzbws {
    public zzbwq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbws
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo31926ixm(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString("Adapter returned null.");
        m30904DjtfZsNJ(3, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbws
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo31927ixm() {
        m30904DjtfZsNJ(2, m30905Cixm());
    }

    @Override // com.google.android.gms.internal.ads.zzbws
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo31928AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzeVar);
        m30904DjtfZsNJ(4, parcelM30905Cixm);
    }
}
