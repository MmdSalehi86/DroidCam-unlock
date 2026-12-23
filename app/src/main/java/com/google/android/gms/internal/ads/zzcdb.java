package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdb extends zzcco {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcdc f31350EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final RewardedInterstitialAdLoadCallback f31351hKqkFVOX;

    public zzcdb(RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback, zzcdc zzcdcVar) {
        this.f31351hKqkFVOX = rewardedInterstitialAdLoadCallback;
        this.f31350EcrQTnpuWeUz = zzcdcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo32142ixm() {
        zzcdc zzcdcVar;
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.f31351hKqkFVOX;
        if (rewardedInterstitialAdLoadCallback == null || (zzcdcVar = this.f31350EcrQTnpuWeUz) == null) {
            return;
        }
        rewardedInterstitialAdLoadCallback.mo25814EcrQTnpuWeUzy(zzcdcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo32143EcrQTnpuWeUz(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo32144AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.f31351hKqkFVOX;
        if (rewardedInterstitialAdLoadCallback != null) {
            rewardedInterstitialAdLoadCallback.mo25816zyhKqkFVOX(zzeVar.m26724AaYbLdH());
        }
    }
}
