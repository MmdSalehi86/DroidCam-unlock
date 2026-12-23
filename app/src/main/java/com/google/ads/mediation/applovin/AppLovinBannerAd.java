package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinBannerAd implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final String f23665lCixm = "AppLovinBannerAd";

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f23666VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final AppLovinInitializer f23667RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public MediationBannerAdCallback f23668zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AppLovinSdk f23669EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final AppLovinAdFactory f23670LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final MediationAdLoadCallback f23671jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public AppLovinAdViewWrapper f23672hKqkFVOX;

    public AppLovinBannerAd(MediationAdLoadCallback mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory) {
        this.f23671jtfZsNJMlC = mediationAdLoadCallback;
        this.f23667RSAaY = appLovinInitializer;
        this.f23670LdHgwGPDjtfZsNJM = appLovinAdFactory;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static AppLovinBannerAd m26132qkFVOXoB(MediationAdLoadCallback mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory) {
        return new AppLovinBannerAd(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory);
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        Log.d(f23665lCixm, "Banner clicked.");
        MediationBannerAdCallback mediationBannerAdCallback = this.f23668zyhKqkFVO;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27429lCixm();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(f23665lCixm, "Banner closed fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.f23668zyhKqkFVO;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27431qkFVOXoBRSAaY();
        }
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd appLovinAd) {
        Log.d(f23665lCixm, "Banner displayed.");
        MediationBannerAdCallback mediationBannerAdCallback = this.f23668zyhKqkFVO;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27432oBRSAaY();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        Log.w(f23665lCixm, "Banner failed to display: " + appLovinAdViewDisplayErrorCode);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        Log.d(f23665lCixm, "Banner dismissed.");
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(f23665lCixm, "Banner left application.");
        MediationBannerAdCallback mediationBannerAdCallback = this.f23668zyhKqkFVO;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27443zyhKqkFVOX();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(f23665lCixm, "Banner opened fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.f23668zyhKqkFVO;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27432oBRSAaY();
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        Log.d(f23665lCixm, "Banner did load ad for zone: " + this.f23666VOXoBRSAa);
        this.f23672hKqkFVOX.m26125ixm(appLovinAd);
        this.f23668zyhKqkFVO = (MediationBannerAdCallback) this.f23671jtfZsNJMlC.onSuccess(this);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        AdError adError = AppLovinUtils.getAdError(i);
        Log.w(f23665lCixm, "Failed to load banner ad with error: " + i);
        this.f23671jtfZsNJMlC.mo27438zyhKqkFVOX(adError);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public View mo26139EcrQTnpuWeUzy() {
        return this.f23672hKqkFVOX.m26126zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m26140DjtfZs(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationUtilsWrapper mediationUtilsWrapper) {
        final Context contextM27433EcrQTnpuWeUzy = mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy();
        final Bundle bundleM27434RSAaYb = mediationBannerAdConfiguration.m27434RSAaYb();
        final AdSize adSizeM27444jtfZsNJMlC = mediationBannerAdConfiguration.m27444jtfZsNJMlC();
        String string = bundleM27434RSAaYb.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            Log.e(f23665lCixm, adError.m26366ixm());
            this.f23671jtfZsNJMlC.mo27438zyhKqkFVOX(adError);
            return;
        }
        final AppLovinAdSize appLovinAdSizeAppLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(contextM27433EcrQTnpuWeUzy, adSizeM27444jtfZsNJMlC, mediationUtilsWrapper);
        if (appLovinAdSizeAppLovinAdSizeFromAdMobAdSize != null) {
            this.f23667RSAaY.m26142EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.google.ads.mediation.applovin.AppLovinBannerAd.1
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public void onInitializeSuccess() {
                    AppLovinBannerAd appLovinBannerAd = AppLovinBannerAd.this;
                    appLovinBannerAd.f23669EcrQTnpuWeUz = appLovinBannerAd.f23667RSAaY.m26143ixm(contextM27433EcrQTnpuWeUzy);
                    AppLovinBannerAd.this.f23666VOXoBRSAa = AppLovinUtils.retrieveZoneId(bundleM27434RSAaYb);
                    Log.d(AppLovinBannerAd.f23665lCixm, "Requesting banner of size " + appLovinAdSizeAppLovinAdSizeFromAdMobAdSize + " for zone: " + AppLovinBannerAd.this.f23666VOXoBRSAa);
                    AppLovinBannerAd appLovinBannerAd2 = AppLovinBannerAd.this;
                    appLovinBannerAd2.f23672hKqkFVOX = appLovinBannerAd2.f23670LdHgwGPDjtfZsNJM.m26121zyhKqkFVOX(AppLovinBannerAd.this.f23669EcrQTnpuWeUz, appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, adSizeM27444jtfZsNJMlC, contextM27433EcrQTnpuWeUzy);
                    AppLovinBannerAd.this.f23672hKqkFVOX.m26128oBRSAaY(AppLovinBannerAd.this);
                    AppLovinBannerAd.this.f23672hKqkFVOX.m26124RSAaYb(AppLovinBannerAd.this);
                    AppLovinBannerAd.this.f23672hKqkFVOX.m26127jtfZsNJMlC(AppLovinBannerAd.this);
                    if (TextUtils.isEmpty(AppLovinBannerAd.this.f23666VOXoBRSAa)) {
                        AppLovinBannerAd.this.f23669EcrQTnpuWeUz.getAdService().loadNextAd(appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, AppLovinBannerAd.this);
                    } else {
                        AppLovinBannerAd.this.f23669EcrQTnpuWeUz.getAdService().loadNextAdForZoneId(AppLovinBannerAd.this.f23666VOXoBRSAa, AppLovinBannerAd.this);
                    }
                }
            });
            return;
        }
        AdError adError2 = new AdError(101, "Failed to request banner with unsupported size.", AppLovinMediationAdapter.ERROR_DOMAIN);
        Log.e(f23665lCixm, adError2.m26366ixm());
        this.f23671jtfZsNJMlC.mo27438zyhKqkFVOX(adError2);
    }
}
