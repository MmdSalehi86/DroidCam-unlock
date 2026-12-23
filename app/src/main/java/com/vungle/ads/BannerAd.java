package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.j0;
import com.vungle.ads.internal.k0;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.s;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.t1;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.y;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/vungle/ads/BannerAd;", "Lcom/vungle/ads/BaseAd;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/VungleAdSize;", "adSize", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/VungleAdSize;)V", "Lcom/vungle/ads/BannerAdSize;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/BannerAdSize;)V", "getAdViewSize", "()Lcom/vungle/ads/VungleAdSize;", "Lcom/vungle/ads/internal/k0;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/k0;", "constructAdInternal", "Lcom/dev47apps/obsdroidcam/Ho;", "finishAd", "()V", "Lcom/vungle/ads/BannerView;", "getBannerView", "()Lcom/vungle/ads/BannerView;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class BannerAd extends BaseAd {
    public final VungleAdSize s;
    public BannerView t;
    public final j0 u;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerAdSize.values().length];
            iArr[BannerAdSize.BANNER.ordinal()] = 1;
            iArr[BannerAdSize.BANNER_SHORT.ordinal()] = 2;
            iArr[BannerAdSize.BANNER_LEADERBOARD.ordinal()] = 3;
            iArr[BannerAdSize.VUNGLE_MREC.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.BannerAd$finishAd$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/dev47apps/obsdroidcam/Ho;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class AnonymousClass1 extends AbstractC1004o2 implements gwGPDjtfZ {
        public AnonymousClass1() {
            super(0);
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public /* bridge */ /* synthetic */ Object invoke() {
            m46643invoke();
            return Ho.f16996zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m46643invoke() {
            BannerView bannerView = BannerAd.this.t;
            if (bannerView != null) {
                bannerView.finishAdInternal(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.BannerAd$getBannerView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/dev47apps/obsdroidcam/Ho;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class C32811 extends AbstractC1004o2 implements gwGPDjtfZ {
        public final /* synthetic */ VungleError b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32811(VungleError vungleError) {
            super(0);
            this.b = vungleError;
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public /* bridge */ /* synthetic */ Object invoke() {
            m46644invoke();
            return Ho.f16996zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m46644invoke() {
            BaseAdListener adListener = BannerAd.this.getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(BannerAd.this, this.b);
            }
        }
    }

    public BannerAd(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) throws Throwable {
        super(context, str, adConfig);
        this.s = vungleAdSize;
        AnalyticsClient.INSTANCE.a(new m2(Sdk.SDKMetric.SDKMetricType.DEPRECATED_API_USED), getLogEntry(), "BannerAd is deprecated");
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.u = ((k0) adInternal$vungle_ads_release).a(new b() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdClick$1(this.a));
                this.a.getDisplayToClickMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 displayToClickMetric = this.a.getDisplayToClickMetric();
                analyticsClient.a(displayToClickMetric, this.a.getLogEntry(), displayToClickMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(String id) {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdEnd$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdImpression$1(this.a));
                this.a.getPresentToDisplayMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 presentToDisplayMetric = this.a.getPresentToDisplayMetric();
                analyticsClient.a(presentToDisplayMetric, this.a.getLogEntry(), presentToDisplayMetric.b);
                this.a.getDisplayToClickMetric().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(String id) {
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdLeftApplication$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(String id) {
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(String id) throws Throwable {
                j signalManager$vungle_ads_release = this.a.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.h.f++;
                }
                this.a.getAdInternal$vungle_ads_release().l.d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 t1Var = this.a.getAdInternal$vungle_ads_release().l;
                analyticsClient.a(t1Var, this.a.getLogEntry(), t1Var.b);
                this.a.getPresentToDisplayMetric().e();
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onAdStart$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(VungleError error) throws Throwable {
                N.m18278jtfZsNJMlC(error, "error");
                this.a.getShowToFailMetric().d();
                AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric(), this.a.getLogEntry(), String.valueOf(error.getCode()));
                Handler handler = y.a;
                y.a(new BannerAd$adPlayCallback$1$onFailure$1(this.a, error));
            }
        });
    }

    public final void finishAd() {
        Handler handler = y.a;
        y.a(new AnonymousClass1());
    }

    public final VungleAdSize getAdViewSize() {
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        VungleAdSize vungleAdSizeM = ((k0) adInternal$vungle_ads_release).m();
        return vungleAdSizeM == null ? this.s : vungleAdSizeM;
    }

    public final BannerView getBannerView() throws Throwable {
        i3 i3Var;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        BannerView bannerView = this.t;
        if (bannerView != null) {
            return bannerView;
        }
        getAdInternal$vungle_ads_release().k.e();
        VungleError vungleErrorA = getAdInternal$vungle_ads_release().a(true);
        if (vungleErrorA != null) {
            if (getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                getAdInternal$vungle_ads_release().a(h.g);
            }
            Handler handler = y.a;
            y.a(new C32811(vungleErrorA));
            return null;
        }
        h0 h0Var = getAdInternal$vungle_ads_release().c;
        if (h0Var == null || (i3Var = getAdInternal$vungle_ads_release().d) == null) {
            return null;
        }
        getAdInternal$vungle_ads_release().a();
        try {
            try {
                this.t = new BannerView(getContext(), i3Var, h0Var, getAdViewSize(), getAdConfig(), this.u);
                getResponseToShowMetric().d();
                t1 responseToShowMetric = getResponseToShowMetric();
                analyticsClient.a(responseToShowMetric, getLogEntry(), responseToShowMetric.b);
                getAdInternal$vungle_ads_release().k.d();
                t1 t1Var = getAdInternal$vungle_ads_release().k;
                analyticsClient.a(t1Var, getLogEntry(), t1Var.b);
                getAdInternal$vungle_ads_release().l.e();
                return this.t;
            } catch (InstantiationException e) {
                boolean z = u.a;
                t.a("BannerAd", "Can not create banner view: " + e.getMessage(), e);
                getResponseToShowMetric().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                t1 responseToShowMetric2 = getResponseToShowMetric();
                analyticsClient2.a(responseToShowMetric2, getLogEntry(), responseToShowMetric2.b);
                return null;
            }
        } catch (Throwable th) {
            getResponseToShowMetric().d();
            AnalyticsClient analyticsClient3 = AnalyticsClient.INSTANCE;
            t1 responseToShowMetric3 = getResponseToShowMetric();
            analyticsClient3.a(responseToShowMetric3, getLogEntry(), responseToShowMetric3.b);
            throw th;
        }
    }

    @Override // com.vungle.ads.BaseAd
    public k0 constructAdInternal$vungle_ads_release(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        return new k0(context, this.s);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAd(Context context, String str, VungleAdSize vungleAdSize) {
        this(context, str, vungleAdSize, new AdConfig());
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "placementId");
        N.m18278jtfZsNJMlC(vungleAdSize, "adSize");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerAd(Context context, String str, BannerAdSize bannerAdSize) {
        VungleAdSize vungleAdSize;
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "placementId");
        N.m18278jtfZsNJMlC(bannerAdSize, "adSize");
        VungleAdSize.Companion companion = VungleAdSize.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[bannerAdSize.ordinal()];
        if (i == 1) {
            vungleAdSize = VungleAdSize.BANNER;
        } else if (i == 2) {
            vungleAdSize = VungleAdSize.BANNER_SHORT;
        } else if (i == 3) {
            vungleAdSize = VungleAdSize.BANNER_LEADERBOARD;
        } else {
            if (i != 4) {
                throw new C0572ea();
            }
            vungleAdSize = VungleAdSize.MREC;
        }
        this(context, str, vungleAdSize, new AdConfig());
    }
}
