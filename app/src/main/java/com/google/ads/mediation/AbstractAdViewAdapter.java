package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter, OnImmersiveModeUpdatedListener, com.google.android.gms.ads.mediation.zza {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private AdLoader adLoader;
    protected AdView mAdView;
    protected InterstitialAd mInterstitialAd;

    public AdRequest buildAdRequest(Context context, MediationAdRequest mediationAdRequest, Bundle bundle, Bundle bundle2) {
        AdRequest.Builder builder = new AdRequest.Builder();
        Set setMo27441qkFVOXoBRSAaY = mediationAdRequest.mo27441qkFVOXoBRSAaY();
        if (setMo27441qkFVOXoBRSAaY != null) {
            Iterator it = setMo27441qkFVOXoBRSAaY.iterator();
            while (it.hasNext()) {
                builder.m26351EcrQTnpuWeUzy((String) it.next());
            }
        }
        if (mediationAdRequest.isTesting()) {
            zzay.m26560zyhKqkFVOX();
            builder.m26354fZsNJMl(zzf.m27007jtfZsNJMlC(context));
        }
        if (mediationAdRequest.mo27439RSAaYb() != -1) {
            builder.m26359YbLdHgwGPDjtfZsN(mediationAdRequest.mo27439RSAaYb() == 1);
        }
        builder.m26352DjtfZs(mediationAdRequest.mo27440jtfZsNJMlC());
        builder.m26356ixm(AdMobAdapter.class, buildExtrasBundle(bundle, bundle2));
        return builder.m26383qkFVOXoB();
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public InterstitialAd getInterstitialAd() {
        return this.mInterstitialAd;
    }

    @Override // com.google.android.gms.ads.mediation.zza
    public zzea getVideoController() {
        AdView adView = this.mAdView;
        if (adView != null) {
            return adView.m26402oBRSAaY().m26444ixm();
        }
        return null;
    }

    public AdLoader.Builder newAdLoader(Context context, String str) {
        return new AdLoader.Builder(context, str);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m26412zyhKqkFVOX();
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener
    public void onImmersiveModeUpdated(boolean z) {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.mo27423RSAaYb(z);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m26411ixm();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.m26410RSAaYb();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        AdView adView = new AdView(context);
        this.mAdView = adView;
        adView.setAdSize(new AdSize(adSize.m26388RSAaYb(), adSize.m26395zyhKqkFVOX()));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new zzb(this, mediationBannerListener));
        this.mAdView.m26409EcrQTnpuWeUzy(buildAdRequest(context, mediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        InterstitialAd.m27422EcrQTnpuWeUzy(context, getAdUnitId(bundle), buildAdRequest(context, mediationAdRequest, bundle2, bundle), new zzc(this, mediationInterstitialListener));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, MediationNativeListener mediationNativeListener, Bundle bundle, NativeMediationAdRequest nativeMediationAdRequest, Bundle bundle2) {
        zze zzeVar = new zze(this, mediationNativeListener);
        AdLoader.Builder builderM26377ixm = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER)).m26377ixm(zzeVar);
        builderM26377ixm.m26380qkFVOXoBRSAaY(nativeMediationAdRequest.mo27499puWeUzyhK());
        builderM26377ixm.m26376RSAaYb(nativeMediationAdRequest.mo27498ixm());
        if (nativeMediationAdRequest.mo27501oBRSAaY()) {
            builderM26377ixm.m26381oBRSAaY(zzeVar);
        }
        if (nativeMediationAdRequest.mo27500zyhKqkFVOX()) {
            for (String str : nativeMediationAdRequest.mo27497EcrQTnpuWeUzy().keySet()) {
                builderM26377ixm.m26379jtfZsNJMlC(str, zzeVar, true != ((Boolean) nativeMediationAdRequest.mo27497EcrQTnpuWeUzy().get(str)).booleanValue() ? null : zzeVar);
            }
        }
        AdLoader adLoaderM26378zyhKqkFVOX = builderM26377ixm.m26378zyhKqkFVOX();
        this.adLoader = adLoaderM26378zyhKqkFVOX;
        adLoaderM26378zyhKqkFVOX.m26374zyhKqkFVOX(buildAdRequest(context, nativeMediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.mo27426oBRSAaY(null);
        }
    }

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(Rmgpdv.rCGPZE);
    }
}
