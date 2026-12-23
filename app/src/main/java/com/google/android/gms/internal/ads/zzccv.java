package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccv extends zzcco {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final RewardedAd f31333EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final RewardedAdLoadCallback f31334hKqkFVOX;

    public zzccv(RewardedAdLoadCallback rewardedAdLoadCallback, RewardedAd rewardedAd) {
        this.f31334hKqkFVOX = rewardedAdLoadCallback;
        this.f31333EcrQTnpuWeUz = rewardedAd;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo32142ixm() {
        RewardedAdLoadCallback rewardedAdLoadCallback = this.f31334hKqkFVOX;
        if (rewardedAdLoadCallback != null) {
            rewardedAdLoadCallback.mo25814EcrQTnpuWeUzy(this.f31333EcrQTnpuWeUz);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo32143EcrQTnpuWeUz(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo32144AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        RewardedAdLoadCallback rewardedAdLoadCallback = this.f31334hKqkFVOX;
        if (rewardedAdLoadCallback != null) {
            rewardedAdLoadCallback.mo25816zyhKqkFVOX(zzeVar.m26724AaYbLdH());
        }
    }
}
