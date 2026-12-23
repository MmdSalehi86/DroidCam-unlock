package com.google.android.gms.ads.admanager;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbsl;
import com.google.android.gms.internal.ads.zzbzy;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzb implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ AdManagerAdRequest f23922VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ AdManagerInterstitialAdLoadCallback f23923RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f23924EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f23925hKqkFVOX;

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        AdManagerInterstitialAdLoadCallback adManagerInterstitialAdLoadCallback = this.f23923RSAaY;
        AdManagerAdRequest adManagerAdRequest = this.f23922VOXoBRSAa;
        Context context = this.f23925hKqkFVOX;
        try {
            new zzbsl(context, this.f23924EcrQTnpuWeUz).m31705jtfZsNJMlC(adManagerAdRequest.m26382zyhKqkFVOX(), adManagerInterstitialAdLoadCallback);
        } catch (IllegalStateException e) {
            zzbzy.m32028ixm(context).mo32036zyhKqkFVOX(e, "AdManagerInterstitialAd.load");
        }
    }
}
