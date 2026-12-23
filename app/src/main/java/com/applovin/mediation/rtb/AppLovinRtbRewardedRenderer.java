package com.applovin.mediation.rtb;

import android.content.Context;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinExtras;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinAdFactory;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinRewardedRenderer;
import com.google.ads.mediation.applovin.AppLovinSdkUtilsWrapper;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinRtbRewardedRenderer extends AppLovinRewardedRenderer {
    private AppLovinAd appLovinAd;

    public AppLovinRtbRewardedRenderer(MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory, AppLovinSdkUtilsWrapper appLovinSdkUtilsWrapper) {
        super(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory, appLovinSdkUtilsWrapper);
    }

    @Override // com.google.ads.mediation.applovin.AppLovinRewardedRenderer, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.appLovinAd = appLovinAd;
        super.adReceived(appLovinAd);
    }

    public void loadAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        AppLovinSdk appLovinSdkM26143ixm = this.appLovinInitializer.m26143ixm(mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy());
        this.appLovinSdk = appLovinSdkM26143ixm;
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialM26118EcrQTnpuWeUzy = this.appLovinAdFactory.m26118EcrQTnpuWeUzy(appLovinSdkM26143ixm);
        this.incentivizedInterstitial = appLovinIncentivizedInterstitialM26118EcrQTnpuWeUzy;
        appLovinIncentivizedInterstitialM26118EcrQTnpuWeUzy.setExtraInfo(AppLovinExtras.Keys.KEY_WATERMARK, mediationRewardedAdConfiguration.m27437oBRSAaY());
        this.networkExtras = mediationRewardedAdConfiguration.m27435ixm();
        this.appLovinSdk.getAdService().loadNextAdForAdToken(mediationRewardedAdConfiguration.m27436zyhKqkFVOX(), this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        this.incentivizedInterstitial.show(this.appLovinAd, context, this, this, this, this);
    }
}
