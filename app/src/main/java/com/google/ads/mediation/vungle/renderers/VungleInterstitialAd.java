package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.dev47apps.obsdroidcam.N;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010%\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010&\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b'\u0010\u001dR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/google/ads/mediation/vungle/renderers/VungleInterstitialAd;", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAd;", "Lcom/vungle/ads/InterstitialAdListener;", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdCallback;", "mediationAdLoadCallback", "Lcom/google/ads/mediation/vungle/VungleFactory;", "vungleFactory", "<init>", "(Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;Lcom/google/ads/mediation/vungle/VungleFactory;)V", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;", "mediationInterstitialAdConfiguration", "", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;)Ljava/lang/String;", "Lcom/vungle/ads/AdConfig;", "adConfig", "Lcom/dev47apps/obsdroidcam/Ho;", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(Lcom/vungle/ads/AdConfig;Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;)V", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;)V", "Landroid/content/Context;", "context", "showAd", "(Landroid/content/Context;)V", "Lcom/vungle/ads/BaseAd;", "baseAd", "onAdLoaded", "(Lcom/vungle/ads/BaseAd;)V", "Lcom/vungle/ads/VungleError;", "adError", "onAdFailedToLoad", "(Lcom/vungle/ads/BaseAd;Lcom/vungle/ads/VungleError;)V", "onAdFailedToPlay", "onAdImpression", "onAdClicked", "onAdStart", "onAdLeftApplication", "onAdEnd", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz", "Lcom/google/ads/mediation/vungle/VungleFactory;", "Lcom/vungle/ads/InterstitialAd;", "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã", "Lcom/vungle/ads/InterstitialAd;", "interstitialAd", "ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdCallback;", "mediationInterstitialAdCallback", "liftoffmonetize_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VungleInterstitialAd implements MediationInterstitialAd, InterstitialAdListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and from kotlin metadata */
    public InterstitialAd interstitialAd;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and from kotlin metadata */
    public MediationInterstitialAdCallback mediationInterstitialAdCallback;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and from kotlin metadata */
    public final VungleFactory vungleFactory;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and from kotlin metadata */
    public final MediationAdLoadCallback mediationAdLoadCallback;

    public VungleInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        N.m18278jtfZsNJMlC(mediationAdLoadCallback, "mediationAdLoadCallback");
        N.m18278jtfZsNJMlC(vungleFactory, "vungleFactory");
        this.mediationAdLoadCallback = mediationAdLoadCallback;
        this.vungleFactory = vungleFactory;
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27429lCixm();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27431qkFVOXoBRSAaY();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError adError) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        N.m18278jtfZsNJMlC(adError, "adError");
        AdError adError2 = VungleMediationAdapter.getAdError(adError);
        N.m18281oBRSAaY(adError2, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError2.toString());
        this.mediationAdLoadCallback.mo27438zyhKqkFVOX(adError2);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError adError) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        N.m18278jtfZsNJMlC(adError, "adError");
        AdError adError2 = VungleMediationAdapter.getAdError(adError);
        N.m18281oBRSAaY(adError2, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError2.toString());
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27442EcrQTnpuWeUzy(adError2);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27430puWeUzyhK();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27443zyhKqkFVOX();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        this.mediationInterstitialAdCallback = (MediationInterstitialAdCallback) this.mediationAdLoadCallback.onSuccess(this);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
        N.m18278jtfZsNJMlC(baseAd, "baseAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback == null || mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.mo27432oBRSAaY();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        if (this.interstitialAd == null) {
            N.m18280zyhKqkFVOX("interstitialAd");
        }
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd == null) {
            N.m18280zyhKqkFVOX("interstitialAd");
            interstitialAd = null;
        }
        interstitialAd.play(context);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract void mo26321jtfZsNJMlC(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m26322qkFVOXoBRSAaY(final MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        N.m18278jtfZsNJMlC(mediationInterstitialAdConfiguration, "mediationInterstitialAdConfiguration");
        final Bundle bundleM27435ixm = mediationInterstitialAdConfiguration.m27435ixm();
        N.m18281oBRSAaY(bundleM27435ixm, "getMediationExtras(...)");
        Bundle bundleM27434RSAaYb = mediationInterstitialAdConfiguration.m27434RSAaYb();
        N.m18281oBRSAaY(bundleM27434RSAaYb, "getServerParameters(...)");
        String string = bundleM27434RSAaYb.getString("appid");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(101, "Failed to load interstitial ad from Liftoff Monetize. Missing or invalid App ID.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.mediationAdLoadCallback.mo27438zyhKqkFVOX(adError);
            return;
        }
        final String string2 = bundleM27434RSAaYb.getString("placementID");
        if (string2 == null || string2.length() == 0) {
            AdError adError2 = new AdError(101, "Failed to load interstitial ad from Liftoff Monetize. Missing or Invalid Placement ID.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.mediationAdLoadCallback.mo27438zyhKqkFVOX(adError2);
        } else {
            final Context contextM27433EcrQTnpuWeUzy = mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy();
            N.m18281oBRSAaY(contextM27433EcrQTnpuWeUzy, "getContext(...)");
            VungleInitializer.m26292zyhKqkFVOX().m26293EcrQTnpuWeUzy(string, contextM27433EcrQTnpuWeUzy, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.renderers.VungleInterstitialAd$render$1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    AdConfig adConfigM26290zyhKqkFVOX = this.f23808zyhKqkFVOX.vungleFactory.m26290zyhKqkFVOX();
                    if (bundleM27435ixm.containsKey("adOrientation")) {
                        adConfigM26290zyhKqkFVOX.setAdOrientation(bundleM27435ixm.getInt("adOrientation", 2));
                    }
                    this.f23808zyhKqkFVOX.mo26321jtfZsNJMlC(adConfigM26290zyhKqkFVOX, mediationInterstitialAdConfiguration);
                    VungleInterstitialAd vungleInterstitialAd = this.f23808zyhKqkFVOX;
                    vungleInterstitialAd.interstitialAd = vungleInterstitialAd.vungleFactory.m26289ixm(contextM27433EcrQTnpuWeUzy, string2, adConfigM26290zyhKqkFVOX);
                    InterstitialAd interstitialAd = this.f23808zyhKqkFVOX.interstitialAd;
                    InterstitialAd interstitialAd2 = null;
                    if (interstitialAd == null) {
                        N.m18280zyhKqkFVOX("interstitialAd");
                        interstitialAd = null;
                    }
                    interstitialAd.setAdListener(this.f23808zyhKqkFVOX);
                    InterstitialAd interstitialAd3 = this.f23808zyhKqkFVOX.interstitialAd;
                    if (interstitialAd3 == null) {
                        N.m18280zyhKqkFVOX("interstitialAd");
                        interstitialAd3 = null;
                    }
                    interstitialAd3.setAdapterAdFormat("VungleInterstitialAd");
                    InterstitialAd interstitialAd4 = this.f23808zyhKqkFVOX.interstitialAd;
                    if (interstitialAd4 == null) {
                        N.m18280zyhKqkFVOX("interstitialAd");
                    } else {
                        interstitialAd2 = interstitialAd4;
                    }
                    interstitialAd2.load(this.f23808zyhKqkFVOX.mo26323oBRSAaY(mediationInterstitialAdConfiguration));
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26295zyhKqkFVOX(AdError error) {
                    N.m18278jtfZsNJMlC(error, "error");
                    Log.w(VungleMediationAdapter.TAG, error.toString());
                    this.f23808zyhKqkFVOX.mediationAdLoadCallback.mo27438zyhKqkFVOX(error);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract String mo26323oBRSAaY(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration);
}
