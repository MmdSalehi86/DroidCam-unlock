package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.dev47apps.obsdroidcam.N;
import com.google.ads.mediation.applovin.AppLovinWaterfallAppOpenAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010\u0018J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\u0018J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/google/ads/mediation/applovin/AppLovinWaterfallAppOpenAd;", "Lcom/google/android/gms/ads/mediation/MediationAppOpenAd;", "Lcom/applovin/mediation/MaxAdListener;", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "Lcom/google/android/gms/ads/mediation/MediationAppOpenAdCallback;", "loadCallback", "Lcom/google/ads/mediation/applovin/AppLovinInitializer;", "appLovinInitializer", "Lcom/google/ads/mediation/applovin/AppLovinAdFactory;", "appLovinAdFactory", "<init>", "(Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;Lcom/google/ads/mediation/applovin/AppLovinInitializer;Lcom/google/ads/mediation/applovin/AppLovinAdFactory;)V", "Lcom/google/android/gms/ads/mediation/MediationAppOpenAdConfiguration;", "appOpenAdConfiguration", "Lcom/dev47apps/obsdroidcam/Ho;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Lcom/google/android/gms/ads/mediation/MediationAppOpenAdConfiguration;)V", "Landroid/content/Context;", "context", "showAd", "(Landroid/content/Context;)V", "Lcom/applovin/mediation/MaxAd;", "ad", "onAdLoaded", "(Lcom/applovin/mediation/MaxAd;)V", "", "p0", "Lcom/applovin/mediation/MaxError;", "appLovinError", "onAdLoadFailed", "(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V", "onAdDisplayed", "onAdHidden", "onAdClicked", "onAdDisplayFailed", "(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)V", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz", "Lcom/google/ads/mediation/applovin/AppLovinInitializer;", "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã", "Lcom/google/ads/mediation/applovin/AppLovinAdFactory;", "Lcom/applovin/mediation/ads/MaxAppOpenAd;", "ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ", "Lcom/applovin/mediation/ads/MaxAppOpenAd;", "appLovinAppOpenAd", "㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé", "Lcom/google/android/gms/ads/mediation/MediationAppOpenAdCallback;", "appOpenAdCallback", "applovin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLovinWaterfallAppOpenAd implements MediationAppOpenAd, MaxAdListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and from kotlin metadata */
    public final AppLovinAdFactory appLovinAdFactory;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and from kotlin metadata */
    public MaxAppOpenAd appLovinAppOpenAd;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and from kotlin metadata */
    public final AppLovinInitializer appLovinInitializer;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters and from kotlin metadata */
    public MediationAppOpenAdCallback appOpenAdCallback;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and from kotlin metadata */
    public final MediationAdLoadCallback loadCallback;

    public AppLovinWaterfallAppOpenAd(MediationAdLoadCallback mediationAdLoadCallback, AppLovinInitializer appLovinInitializer, AppLovinAdFactory appLovinAdFactory) {
        N.m18278jtfZsNJMlC(mediationAdLoadCallback, "loadCallback");
        N.m18278jtfZsNJMlC(appLovinInitializer, "appLovinInitializer");
        N.m18278jtfZsNJMlC(appLovinAdFactory, "appLovinAdFactory");
        this.loadCallback = mediationAdLoadCallback;
        this.appLovinInitializer = appLovinInitializer;
        this.appLovinAdFactory = appLovinAdFactory;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m26147ixm(AppLovinWaterfallAppOpenAd appLovinWaterfallAppOpenAd, String str) {
        MaxAppOpenAd maxAppOpenAdM26122oBRSAaY = appLovinWaterfallAppOpenAd.appLovinAdFactory.m26122oBRSAaY(str);
        appLovinWaterfallAppOpenAd.appLovinAppOpenAd = maxAppOpenAdM26122oBRSAaY;
        if (maxAppOpenAdM26122oBRSAaY != null) {
            maxAppOpenAdM26122oBRSAaY.setListener(appLovinWaterfallAppOpenAd);
        }
        MaxAppOpenAd maxAppOpenAd = appLovinWaterfallAppOpenAd.appLovinAppOpenAd;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.loadAd();
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd ad) {
        N.m18278jtfZsNJMlC(ad, "ad");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.mo27429lCixm();
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd ad) {
        N.m18278jtfZsNJMlC(ad, "ad");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.mo27432oBRSAaY();
        }
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.mo27430puWeUzyhK();
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd ad) {
        N.m18278jtfZsNJMlC(ad, "ad");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.mo27431qkFVOXoBRSAaY();
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String p0, MaxError appLovinError) {
        N.m18278jtfZsNJMlC(p0, "p0");
        N.m18278jtfZsNJMlC(appLovinError, "appLovinError");
        this.loadCallback.mo27438zyhKqkFVOX(new AdError(appLovinError.getCode(), appLovinError.getMessage(), AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN));
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd ad) {
        N.m18278jtfZsNJMlC(ad, "ad");
        this.appOpenAdCallback = (MediationAppOpenAdCallback) this.loadCallback.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        MaxAppOpenAd maxAppOpenAd = this.appLovinAppOpenAd;
        if (maxAppOpenAd != null) {
            if (maxAppOpenAd == null || !maxAppOpenAd.isReady()) {
                MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.mo27442EcrQTnpuWeUzy(new AdError(106, "Ad is not ready to be displayed", AppLovinMediationAdapter.ERROR_DOMAIN));
                    return;
                }
                return;
            }
            MaxAppOpenAd maxAppOpenAd2 = this.appLovinAppOpenAd;
            if (maxAppOpenAd2 != null) {
                maxAppOpenAd2.showAd();
            }
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd ad, MaxError appLovinError) {
        N.m18278jtfZsNJMlC(ad, "ad");
        N.m18278jtfZsNJMlC(appLovinError, xcsxTCsNzokgj.DidDBEYBQeUi);
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.mo27442EcrQTnpuWeUzy(new AdError(appLovinError.getCode(), appLovinError.getMessage(), AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m26149EcrQTnpuWeUzy(MediationAppOpenAdConfiguration appOpenAdConfiguration) {
        N.m18278jtfZsNJMlC(appOpenAdConfiguration, "appOpenAdConfiguration");
        Bundle bundleM27434RSAaYb = appOpenAdConfiguration.m27434RSAaYb();
        N.m18281oBRSAaY(bundleM27434RSAaYb, "getServerParameters(...)");
        String string = bundleM27434RSAaYb.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (string == null || string.length() == 0) {
            this.loadCallback.mo27438zyhKqkFVOX(new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN));
            return;
        }
        final String string2 = bundleM27434RSAaYb.getString(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID);
        if (string2 != null && string2.length() != 0) {
            this.appLovinInitializer.m26142EcrQTnpuWeUzy(appOpenAdConfiguration.m27433EcrQTnpuWeUzy(), string, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.dev47apps.obsdroidcam.ℎb㽻ÓᣫLᦞdṧHᐿì㧹gᓥw㦼á㾿GⶥPᆼDᇅj㹃Çᢧt㻮âṶÛⱩfᆨÁᖮàἎZᶒèᄫÙ㧒s㹑NᠧJⴰÀᅷð㾉Mᝉéᘥúづl㽀þၯùᩎò
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public final void onInitializeSuccess() {
                    AppLovinWaterfallAppOpenAd.m26147ixm(this.f21981zyhKqkFVOX, string2);
                }
            });
        } else {
            this.loadCallback.mo27438zyhKqkFVOX(new AdError(113, MQgzfL.dUzZrLWBULVbwHs, AppLovinMediationAdapter.ERROR_DOMAIN));
        }
    }
}
