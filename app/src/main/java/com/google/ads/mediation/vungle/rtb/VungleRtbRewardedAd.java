package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleError;

/* JADX INFO: loaded from: classes.dex */
public class VungleRtbRewardedAd implements MediationRewardedAd, RewardedAdListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public RewardedAd f23824VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final VungleFactory f23825RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public MediationRewardedAdCallback f23826EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediationAdLoadCallback f23827hKqkFVOX;

    public VungleRtbRewardedAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.f23827hKqkFVOX = mediationAdLoadCallback;
        this.f23825RSAaY = vungleFactory;
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27429lCixm();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27431qkFVOXoBRSAaY();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.f23827hKqkFVOX.mo27438zyhKqkFVOX(adError);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27472EcrQTnpuWeUzy(adError);
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27474jtfZsNJMlC();
            this.f23826EcrQTnpuWeUz.mo27430puWeUzyhK();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        this.f23826EcrQTnpuWeUz = (MediationRewardedAdCallback) this.f23827hKqkFVOX.onSuccess(this);
    }

    @Override // com.vungle.ads.RewardedAdListener
    public void onAdRewarded(BaseAd baseAd) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27462ixm();
            this.f23826EcrQTnpuWeUz.mo27473RSAaYb();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f23826EcrQTnpuWeUz;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.mo27432oBRSAaY();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        RewardedAd rewardedAd = this.f23824VOXoBRSAa;
        if (rewardedAd != null) {
            rewardedAd.play(context);
        } else if (this.f23826EcrQTnpuWeUz != null) {
            AdError adError = new AdError(107, "Failed to show bidding rewardedad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f23826EcrQTnpuWeUz.mo27472EcrQTnpuWeUzy(adError);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m26337oBRSAaY(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        Bundle bundleM27435ixm = mediationRewardedAdConfiguration.m27435ixm();
        Bundle bundleM27434RSAaYb = mediationRewardedAdConfiguration.m27434RSAaYb();
        final String string = bundleM27435ixm.getString("userId");
        String string2 = bundleM27434RSAaYb.getString("appid");
        if (TextUtils.isEmpty(string2)) {
            AdError adError = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f23827hKqkFVOX.mo27438zyhKqkFVOX(adError);
            return;
        }
        final String string3 = bundleM27434RSAaYb.getString("placementID");
        if (TextUtils.isEmpty(string3)) {
            AdError adError2 = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.f23827hKqkFVOX.mo27438zyhKqkFVOX(adError2);
            return;
        }
        final String strM27436zyhKqkFVOX = mediationRewardedAdConfiguration.m27436zyhKqkFVOX();
        final AdConfig adConfigM26290zyhKqkFVOX = this.f23825RSAaY.m26290zyhKqkFVOX();
        if (bundleM27435ixm.containsKey("adOrientation")) {
            adConfigM26290zyhKqkFVOX.setAdOrientation(bundleM27435ixm.getInt("adOrientation", 2));
        }
        String strM27437oBRSAaY = mediationRewardedAdConfiguration.m27437oBRSAaY();
        if (!TextUtils.isEmpty(strM27437oBRSAaY)) {
            adConfigM26290zyhKqkFVOX.setWatermark(strM27437oBRSAaY);
        }
        final Context contextM27433EcrQTnpuWeUzy = mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy();
        VungleInitializer.m26292zyhKqkFVOX().m26293EcrQTnpuWeUzy(string2, contextM27433EcrQTnpuWeUzy, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbRewardedAd.1
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                VungleRtbRewardedAd vungleRtbRewardedAd = VungleRtbRewardedAd.this;
                vungleRtbRewardedAd.f23824VOXoBRSAa = vungleRtbRewardedAd.f23825RSAaY.m26291oBRSAaY(contextM27433EcrQTnpuWeUzy, string3, adConfigM26290zyhKqkFVOX);
                VungleRtbRewardedAd.this.f23824VOXoBRSAa.setAdListener(VungleRtbRewardedAd.this);
                VungleRtbRewardedAd.this.f23824VOXoBRSAa.setAdapterAdFormat("VungleRtbRewardedAd");
                if (!TextUtils.isEmpty(string)) {
                    VungleRtbRewardedAd.this.f23824VOXoBRSAa.setUserId(string);
                }
                VungleRtbRewardedAd.this.f23824VOXoBRSAa.load(strM27436zyhKqkFVOX);
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo26295zyhKqkFVOX(AdError adError3) {
                Log.w(VungleMediationAdapter.TAG, adError3.toString());
                VungleRtbRewardedAd.this.f23827hKqkFVOX.mo27438zyhKqkFVOX(adError3);
            }
        });
    }
}
