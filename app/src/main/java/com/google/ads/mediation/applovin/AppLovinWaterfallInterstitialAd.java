package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinWaterfallInterstitialAd extends AppLovinInterstitialRenderer implements MediationInterstitialAd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final HashMap f23692VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f23693EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public AppLovinSdk f23694hKqkFVOX;

    public AppLovinWaterfallInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory) {
        super(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory);
        this.f23693EcrQTnpuWeUz = false;
    }

    @Override // com.google.ads.mediation.applovin.AppLovinInterstitialRenderer, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        m26152ixm();
        super.adHidden(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.AppLovinInterstitialRenderer, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (this.f23693EcrQTnpuWeUz) {
            m26152ixm();
        }
        super.adReceived(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.AppLovinInterstitialRenderer, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        m26152ixm();
        super.failedToReceiveAd(i);
    }

    public void loadAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        final Context contextM27433EcrQTnpuWeUzy = mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy();
        final Bundle bundleM27434RSAaYb = mediationInterstitialAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN);
            Log.e(AppLovinInterstitialRenderer.TAG, adError.m26366ixm());
            this.interstitialAdLoadCallback.mo27438zyhKqkFVOX(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.f23693EcrQTnpuWeUz = true;
            }
            this.networkExtras = mediationInterstitialAdConfiguration.m27435ixm();
            this.appLovinInitializer.m26142EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.google.ads.mediation.applovin.AppLovinWaterfallInterstitialAd.1
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public void onInitializeSuccess() {
                    AppLovinWaterfallInterstitialAd.this.zoneId = AppLovinUtils.retrieveZoneId(bundleM27434RSAaYb);
                    HashMap map = AppLovinWaterfallInterstitialAd.f23692VOXoBRSAa;
                    if (map.containsKey(AppLovinWaterfallInterstitialAd.this.zoneId) && ((WeakReference) map.get(AppLovinWaterfallInterstitialAd.this.zoneId)).get() != null) {
                        AdError adError2 = new AdError(105, AppLovinInterstitialRenderer.ERROR_MSG_MULTIPLE_INTERSTITIAL_AD, AppLovinMediationAdapter.ERROR_DOMAIN);
                        Log.e(AppLovinInterstitialRenderer.TAG, adError2.m26366ixm());
                        AppLovinWaterfallInterstitialAd.this.interstitialAdLoadCallback.mo27438zyhKqkFVOX(adError2);
                        return;
                    }
                    map.put(AppLovinWaterfallInterstitialAd.this.zoneId, new WeakReference(AppLovinWaterfallInterstitialAd.this));
                    AppLovinWaterfallInterstitialAd appLovinWaterfallInterstitialAd = AppLovinWaterfallInterstitialAd.this;
                    appLovinWaterfallInterstitialAd.f23694hKqkFVOX = appLovinWaterfallInterstitialAd.appLovinInitializer.m26143ixm(contextM27433EcrQTnpuWeUzy);
                    Log.d(AppLovinInterstitialRenderer.TAG, "Requesting interstitial for zone: " + AppLovinWaterfallInterstitialAd.this.zoneId);
                    if (TextUtils.isEmpty(AppLovinWaterfallInterstitialAd.this.zoneId)) {
                        AppLovinWaterfallInterstitialAd.this.f23694hKqkFVOX.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, AppLovinWaterfallInterstitialAd.this);
                        return;
                    }
                    AppLovinAdService adService = AppLovinWaterfallInterstitialAd.this.f23694hKqkFVOX.getAdService();
                    AppLovinWaterfallInterstitialAd appLovinWaterfallInterstitialAd2 = AppLovinWaterfallInterstitialAd.this;
                    adService.loadNextAdForZoneId(appLovinWaterfallInterstitialAd2.zoneId, appLovinWaterfallInterstitialAd2);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f23694hKqkFVOX.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogM26119RSAaYb = this.appLovinAdFactory.m26119RSAaYb(this.f23694hKqkFVOX, context);
        appLovinInterstitialAdDialogM26119RSAaYb.setAdDisplayListener(this);
        appLovinInterstitialAdDialogM26119RSAaYb.setAdClickListener(this);
        appLovinInterstitialAdDialogM26119RSAaYb.setAdVideoPlaybackListener(this);
        if (this.appLovinInterstitialAd == null) {
            String str = AppLovinInterstitialRenderer.TAG;
            Log.d(str, "Attempting to show interstitial before one was loaded.");
            if (TextUtils.isEmpty(this.zoneId)) {
                Log.d(str, "Showing interstitial preloaded by SDK.");
                appLovinInterstitialAdDialogM26119RSAaYb.show();
                return;
            }
            return;
        }
        Log.d(AppLovinInterstitialRenderer.TAG, "Showing interstitial for zone: " + this.zoneId);
        appLovinInterstitialAdDialogM26119RSAaYb.showAndRender(this.appLovinInterstitialAd);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m26152ixm() {
        if (TextUtils.isEmpty(this.zoneId)) {
            return;
        }
        HashMap map = f23692VOXoBRSAa;
        if (map.containsKey(this.zoneId) && equals(((WeakReference) map.get(this.zoneId)).get())) {
            map.remove(this.zoneId);
        }
    }
}
