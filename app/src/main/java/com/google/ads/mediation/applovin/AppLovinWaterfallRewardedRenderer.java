package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinWaterfallRewardedRenderer extends AppLovinRewardedRenderer implements MediationRewardedAd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final HashMap f23698VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f23699EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public String f23700hKqkFVOX;

    public AppLovinWaterfallRewardedRenderer(MediationAdLoadCallback mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory, AppLovinSdkUtilsWrapper appLovinSdkUtilsWrapper) {
        super(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory, appLovinSdkUtilsWrapper);
        this.f23699EcrQTnpuWeUz = false;
    }

    @Override // com.google.ads.mediation.applovin.AppLovinRewardedRenderer, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        f23698VOXoBRSAa.remove(this.f23700hKqkFVOX);
        super.adHidden(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.AppLovinRewardedRenderer, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (this.f23699EcrQTnpuWeUz) {
            f23698VOXoBRSAa.remove(this.f23700hKqkFVOX);
        }
        super.adReceived(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.AppLovinRewardedRenderer, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        f23698VOXoBRSAa.remove(this.f23700hKqkFVOX);
        super.failedToReceiveAd(i);
    }

    public void loadAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        final Context contextM27433EcrQTnpuWeUzy = mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy();
        final Bundle bundleM27434RSAaYb = mediationRewardedAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN);
            Log.e(AppLovinRewardedRenderer.TAG, adError.toString());
            this.adLoadCallback.mo27438zyhKqkFVOX(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.f23699EcrQTnpuWeUz = true;
            }
            this.networkExtras = mediationRewardedAdConfiguration.m27435ixm();
            this.appLovinInitializer.m26142EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.google.ads.mediation.applovin.AppLovinWaterfallRewardedRenderer.1
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public void onInitializeSuccess() {
                    AppLovinWaterfallRewardedRenderer.this.f23700hKqkFVOX = AppLovinUtils.retrieveZoneId(bundleM27434RSAaYb);
                    AppLovinWaterfallRewardedRenderer appLovinWaterfallRewardedRenderer = AppLovinWaterfallRewardedRenderer.this;
                    appLovinWaterfallRewardedRenderer.appLovinSdk = appLovinWaterfallRewardedRenderer.appLovinInitializer.m26143ixm(contextM27433EcrQTnpuWeUzy);
                    String str = String.format("Requesting rewarded video for zone '%s'", AppLovinWaterfallRewardedRenderer.this.f23700hKqkFVOX);
                    String str2 = AppLovinRewardedRenderer.TAG;
                    Log.d(str2, str);
                    HashMap map = AppLovinWaterfallRewardedRenderer.f23698VOXoBRSAa;
                    if (map.containsKey(AppLovinWaterfallRewardedRenderer.this.f23700hKqkFVOX)) {
                        AdError adError2 = new AdError(105, "Cannot load multiple rewarded ads with the same Zone ID. Let the first ad finish loading before attempting to load another.", AppLovinMediationAdapter.ERROR_DOMAIN);
                        Log.e(str2, adError2.toString());
                        AppLovinWaterfallRewardedRenderer.this.adLoadCallback.mo27438zyhKqkFVOX(adError2);
                        return;
                    }
                    map.put(AppLovinWaterfallRewardedRenderer.this.f23700hKqkFVOX, new WeakReference(AppLovinWaterfallRewardedRenderer.this));
                    if (Objects.equals(AppLovinWaterfallRewardedRenderer.this.f23700hKqkFVOX, "")) {
                        AppLovinWaterfallRewardedRenderer appLovinWaterfallRewardedRenderer2 = AppLovinWaterfallRewardedRenderer.this;
                        appLovinWaterfallRewardedRenderer2.incentivizedInterstitial = appLovinWaterfallRewardedRenderer2.appLovinAdFactory.m26118EcrQTnpuWeUzy(appLovinWaterfallRewardedRenderer2.appLovinSdk);
                    } else {
                        AppLovinWaterfallRewardedRenderer appLovinWaterfallRewardedRenderer3 = AppLovinWaterfallRewardedRenderer.this;
                        appLovinWaterfallRewardedRenderer3.incentivizedInterstitial = appLovinWaterfallRewardedRenderer3.appLovinAdFactory.m26120ixm(appLovinWaterfallRewardedRenderer3.f23700hKqkFVOX, AppLovinWaterfallRewardedRenderer.this.appLovinSdk);
                    }
                    AppLovinWaterfallRewardedRenderer appLovinWaterfallRewardedRenderer4 = AppLovinWaterfallRewardedRenderer.this;
                    appLovinWaterfallRewardedRenderer4.incentivizedInterstitial.preload(appLovinWaterfallRewardedRenderer4);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        String str = this.f23700hKqkFVOX;
        if (str != null) {
            Log.d(AppLovinRewardedRenderer.TAG, String.format("Showing rewarded video for zone '%s'", str));
        }
        if (this.incentivizedInterstitial.isAdReadyToDisplay()) {
            this.incentivizedInterstitial.show(context, this, this, this, this);
            return;
        }
        AdError adError = new AdError(106, "Ad not ready to show.", AppLovinMediationAdapter.ERROR_DOMAIN);
        Log.e(AppLovinRewardedRenderer.TAG, adError.toString());
        this.rewardedAdCallback.mo27472EcrQTnpuWeUzy(adError);
    }
}
