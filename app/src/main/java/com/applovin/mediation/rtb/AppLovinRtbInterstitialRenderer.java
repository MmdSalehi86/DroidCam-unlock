package com.applovin.mediation.rtb;

import android.content.Context;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinAdFactory;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinInterstitialRenderer;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinRtbInterstitialRenderer extends AppLovinInterstitialRenderer implements MediationInterstitialAd {
    private AppLovinInterstitialAdDialog interstitialAd;
    private AppLovinSdk sdk;

    public AppLovinRtbInterstitialRenderer(MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory) {
        super(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.sdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        this.interstitialAd.showAndRender(this.appLovinInterstitialAd);
    }

    public void loadAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        AppLovinSdk appLovinSdkM26143ixm = this.appLovinInitializer.m26143ixm(mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy());
        this.sdk = appLovinSdkM26143ixm;
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogM26119RSAaYb = this.appLovinAdFactory.m26119RSAaYb(appLovinSdkM26143ixm, mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy());
        this.interstitialAd = appLovinInterstitialAdDialogM26119RSAaYb;
        appLovinInterstitialAdDialogM26119RSAaYb.setAdDisplayListener(this);
        this.interstitialAd.setAdClickListener(this);
        this.interstitialAd.setAdVideoPlaybackListener(this);
        this.interstitialAd.setExtraInfo(xBrkh.LorTSjtv, mediationInterstitialAdConfiguration.m27437oBRSAaY());
        this.networkExtras = mediationInterstitialAdConfiguration.m27435ixm();
        this.sdk.getAdService().loadNextAdForAdToken(mediationInterstitialAdConfiguration.m27436zyhKqkFVOX(), this);
    }
}
