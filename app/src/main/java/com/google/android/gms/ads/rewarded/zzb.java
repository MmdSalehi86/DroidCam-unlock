package com.google.android.gms.ads.rewarded;

import android.content.Context;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzccr;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzb implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ AdManagerAdRequest f25043VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ RewardedAdLoadCallback f25044RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f25045EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f25046hKqkFVOX;

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        RewardedAdLoadCallback rewardedAdLoadCallback = this.f25044RSAaY;
        AdManagerAdRequest adManagerAdRequest = this.f25043VOXoBRSAa;
        Context context = this.f25046hKqkFVOX;
        try {
            new zzccr(context, this.f25045EcrQTnpuWeUz).m32146jtfZsNJMlC(adManagerAdRequest.m26382zyhKqkFVOX(), rewardedAdLoadCallback);
        } catch (IllegalStateException e) {
            zzbzy.m32028ixm(context).mo32036zyhKqkFVOX(e, "RewardedAd.loadAdManager");
        }
    }
}
