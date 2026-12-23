package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.VungleSdkWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleError;
import com.vungle.mediation.VungleInterstitialAdapter;

/* JADX INFO: loaded from: classes.dex */
public abstract class VungleBannerAd implements MediationBannerAd, BannerAdListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public VungleBannerView f23792VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final VungleFactory f23793RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public MediationBannerAdCallback f23794EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediationAdLoadCallback f23795hKqkFVOX;

    public VungleBannerAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.f23795hKqkFVOX = mediationAdLoadCallback;
        this.f23793RSAaY = vungleFactory;
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23794EcrQTnpuWeUz;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27429lCixm();
            this.f23794EcrQTnpuWeUz.mo27432oBRSAaY();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.f23795hKqkFVOX.mo27438zyhKqkFVOX(adError);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23794EcrQTnpuWeUz;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27430puWeUzyhK();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23794EcrQTnpuWeUz;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27443zyhKqkFVOX();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        this.f23794EcrQTnpuWeUz = (MediationBannerAdCallback) this.f23795hKqkFVOX.onSuccess(this);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public View mo26139EcrQTnpuWeUzy() {
        return this.f23792VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract void mo26314jtfZsNJMlC(VungleBannerView vungleBannerView, MediationBannerAdConfiguration mediationBannerAdConfiguration);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m26315qkFVOXoBRSAaY(final MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        Bundle bundleM27434RSAaYb = mediationBannerAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.e(VungleMediationAdapter.TAG, adError.m26366ixm());
            this.f23795hKqkFVOX.mo27438zyhKqkFVOX(adError);
            return;
        }
        final String string2 = bundleM27434RSAaYb.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.e(VungleMediationAdapter.TAG, adError2.m26366ixm());
            this.f23795hKqkFVOX.mo27438zyhKqkFVOX(adError2);
        } else {
            final Context contextM27433EcrQTnpuWeUzy = mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy();
            final VungleAdSize vungleBannerAdSizeFromGoogleAdSize = VungleInterstitialAdapter.getVungleBannerAdSizeFromGoogleAdSize(mediationBannerAdConfiguration.m27444jtfZsNJMlC(), string2);
            VungleInitializer.m26292zyhKqkFVOX().m26293EcrQTnpuWeUzy(string, contextM27433EcrQTnpuWeUzy, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.renderers.VungleBannerAd.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    VungleBannerAd.this.m26316oBRSAaY(contextM27433EcrQTnpuWeUzy, string2, vungleBannerAdSizeFromGoogleAdSize, mediationBannerAdConfiguration);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26295zyhKqkFVOX(AdError adError3) {
                    Log.w(VungleMediationAdapter.TAG, adError3.toString());
                    VungleBannerAd.this.f23795hKqkFVOX.mo27438zyhKqkFVOX(adError3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m26316oBRSAaY(Context context, String str, VungleAdSize vungleAdSize, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        VungleBannerView vungleBannerViewM26287EcrQTnpuWeUzy = this.f23793RSAaY.m26287EcrQTnpuWeUzy(context, str, vungleAdSize);
        this.f23792VOXoBRSAa = vungleBannerViewM26287EcrQTnpuWeUzy;
        vungleBannerViewM26287EcrQTnpuWeUzy.setAdListener(this);
        this.f23792VOXoBRSAa.setAdapterAdFormat("VungleBannerAd");
        VungleSdkWrapper.m26304zyhKqkFVOX(this.f23792VOXoBRSAa, "VungleBannerAd-custom", str, mediationBannerAdConfiguration.m27444jtfZsNJMlC());
        mo26314jtfZsNJMlC(this.f23792VOXoBRSAa, mediationBannerAdConfiguration);
    }
}
