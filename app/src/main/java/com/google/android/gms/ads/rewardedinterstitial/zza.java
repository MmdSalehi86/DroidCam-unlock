package com.google.android.gms.ads.rewardedinterstitial;

import android.content.Context;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcdc;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zza implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ AdManagerAdRequest f25051VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ RewardedInterstitialAdLoadCallback f25052RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f25053EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f25054hKqkFVOX;

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.f25052RSAaY;
        AdManagerAdRequest adManagerAdRequest = this.f25051VOXoBRSAa;
        Context context = this.f25054hKqkFVOX;
        try {
            new zzcdc(context, this.f25053EcrQTnpuWeUz).m32158RSAaYb(adManagerAdRequest.m26382zyhKqkFVOX(), rewardedInterstitialAdLoadCallback);
        } catch (IllegalStateException e) {
            zzbzy.m32028ixm(context).mo32036zyhKqkFVOX(e, "RewardedInterstitialAdManager.load");
        }
    }
}
