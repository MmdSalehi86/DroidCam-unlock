package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.b1;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.s;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.signals.m;
import com.vungle.ads.internal.t1;
import com.vungle.ads.internal.util.y;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/vungle/ads/BaseFullscreenAd;", "Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/FullscreenAd;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/AdConfig;", "adConfig", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "adMarkup", "Lcom/dev47apps/obsdroidcam/Ho;", "load", "(Ljava/lang/String;)V", "Lcom/vungle/ads/internal/model/h0;", "advertisement", "onAdLoaded$vungle_ads_release", "(Lcom/vungle/ads/internal/model/h0;)V", "onAdLoaded", "play", "(Landroid/content/Context;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseFullscreenAd extends BaseAd implements FullscreenAd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFullscreenAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "placementId");
        N.m18278jtfZsNJMlC(adConfig, "adConfig");
    }

    @Override // com.vungle.ads.BaseAd, com.vungle.ads.Ad
    public void load(String adMarkup) {
        setSignaledAd$vungle_ads_release(getSignalManager$vungle_ads_release().a(getPlacementId()));
        super.load(adMarkup);
    }

    @Override // com.vungle.ads.BaseAd
    public void onAdLoaded$vungle_ads_release(h0 advertisement) {
        N.m18278jtfZsNJMlC(advertisement, "advertisement");
        super.onAdLoaded$vungle_ads_release(advertisement);
        m signaledAd = getSignaledAd();
        if (signaledAd == null) {
            return;
        }
        signaledAd.a(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.vungle.ads.BaseFullscreenAd$play$2] */
    @Override // com.vungle.ads.FullscreenAd
    public void play(Context context) {
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        getResponseToShowMetric().d();
        AnalyticsClient.a(analyticsClient, getResponseToShowMetric(), getLogEntry());
        getShowToFailMetric().e();
        getShowToCloseMetric().e();
        m signaledAd = getSignaledAd();
        if (signaledAd != null) {
            signaledAd.i = System.currentTimeMillis();
            signaledAd.f = m.a(Long.valueOf(signaledAd.h), signaledAd.i);
            getSignalManager$vungle_ads_release().a(context, signaledAd);
        }
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.FullscreenAdInternal");
        ((b1) adInternal$vungle_ads_release).a(context, new b() { // from class: com.vungle.ads.BaseFullscreenAd.play.2
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdClick$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getDisplayToClickMetric().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                t1 displayToClickMetric = BaseFullscreenAd.this.getDisplayToClickMetric();
                analyticsClient2.a(displayToClickMetric, BaseFullscreenAd.this.getLogEntry(), displayToClickMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdEnd$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getShowToCloseMetric().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                t1 showToCloseMetric = BaseFullscreenAd.this.getShowToCloseMetric();
                analyticsClient2.a(showToCloseMetric, BaseFullscreenAd.this.getLogEntry(), showToCloseMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdImpression$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getPresentToDisplayMetric().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                t1 presentToDisplayMetric = BaseFullscreenAd.this.getPresentToDisplayMetric();
                analyticsClient2.a(presentToDisplayMetric, BaseFullscreenAd.this.getLogEntry(), presentToDisplayMetric.b);
                BaseFullscreenAd.this.getDisplayToClickMetric().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdLeftApplication$1(BaseFullscreenAd.this));
                AnalyticsClient.a(AnalyticsClient.INSTANCE, BaseFullscreenAd.this.getLeaveApplicationMetric(), BaseFullscreenAd.this.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdRewarded$1(BaseFullscreenAd.this));
                AnalyticsClient.a(AnalyticsClient.INSTANCE, BaseFullscreenAd.this.getRewardedMetric(), BaseFullscreenAd.this.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(String id) {
                j signalManager$vungle_ads_release = BaseFullscreenAd.this.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.h.f++;
                }
                BaseFullscreenAd.this.getPresentToDisplayMetric().e();
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onAdStart$1(BaseFullscreenAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(VungleError error) throws Throwable {
                N.m18278jtfZsNJMlC(error, "error");
                Handler handler = y.a;
                y.a(new BaseFullscreenAd$play$2$onFailure$1(BaseFullscreenAd.this, error));
                BaseFullscreenAd.this.getShowToFailMetric().d();
                AnalyticsClient.INSTANCE.a(BaseFullscreenAd.this.getShowToFailMetric(), BaseFullscreenAd.this.getLogEntry(), error.getCode() + '-' + error.getErrorMessage());
            }
        });
    }
}
