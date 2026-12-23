package com.vungle.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.vungle.ads.NativeAd;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.n2;
import com.vungle.ads.internal.network.p;
import com.vungle.ads.internal.platform.c;
import com.vungle.ads.internal.presenter.a;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.presenter.w;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r1;
import com.vungle.ads.internal.s;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.t1;
import com.vungle.ads.internal.ui.a0;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.internal.ui.view.e;
import com.vungle.ads.internal.ui.view.l;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.y;
import com.vungle.ads.nativead.NativeVideoOptions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0002A@B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0017J7\u0010*\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010%2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001e¢\u0006\u0004\b,\u0010 R(\u00105\u001a\u00020-8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010 \u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0011\u0010?\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/vungle/ads/NativeAd;", "Lcom/vungle/ads/BaseAd;", "Landroid/content/Context;", "context", "", "placementId", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/vungle/ads/internal/r1;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/r1;", "constructAdInternal", "getAppIcon", "()Ljava/lang/String;", "getAdTitle", "getAdBodyText", "getAdCallToActionText", "", "getAdStarRating", "()Ljava/lang/Double;", "getAdSponsoredText", "", "hasCallToAction", "()Z", "", "getMediaAspectRatio", "()F", "Lcom/vungle/ads/internal/ui/view/MediaView;", "getMediaView", "()Lcom/vungle/ads/internal/ui/view/MediaView;", "Lcom/dev47apps/obsdroidcam/Ho;", "unregisterView", "()V", "hasVideoContent", "Landroid/widget/FrameLayout;", "rootView", "mediaView", "Landroid/widget/ImageView;", "adIconView", "", "Landroid/view/View;", "clickableViews", "registerViewForInteraction", "(Landroid/widget/FrameLayout;Lcom/vungle/ads/internal/ui/view/MediaView;Landroid/widget/ImageView;Ljava/util/Collection;)V", "performCTA", "", "x", "I", "getAdOptionsPosition", "()I", "setAdOptionsPosition", "(I)V", "getAdOptionsPosition$annotations", "adOptionsPosition", "Lcom/vungle/ads/internal/n2;", "A", "Lcom/vungle/ads/internal/n2;", "getNativeDisplayDurationMetric$vungle_ads_release", "()Lcom/vungle/ads/internal/n2;", "nativeDisplayDurationMetric", "Lcom/vungle/ads/nativead/NativeVideoOptions;", "getVideoOptions", "()Lcom/vungle/ads/nativead/NativeVideoOptions;", "videoOptions", "Companion", "AdOptionsPosition", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class NativeAd extends BaseAd {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final n2 nativeDisplayDurationMetric;
    public final AtomicBoolean B;
    public final NativeAd$adPlayCallback$1 C;
    public ImageView s;
    public MediaView t;
    public FrameLayout u;
    public Collection v;
    public l w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int adOptionsPosition;
    public final r1 y;
    public int z;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/vungle/ads/NativeAd$AdOptionsPosition;", "", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public @interface AdOptionsPosition {
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.vungle.ads.NativeAd$adPlayCallback$1] */
    public NativeAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        this.adOptionsPosition = 1;
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.NativeAdInternal");
        this.y = (r1) adInternal$vungle_ads_release;
        this.nativeDisplayDurationMetric = new n2(Sdk.SDKMetric.SDKMetricType.NATIVE_AD_DISPLAY_DURATION);
        this.B = new AtomicBoolean(false);
        this.C = new b() { // from class: com.vungle.ads.NativeAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdClick$1(this.a));
                this.a.getDisplayToClickMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 displayToClickMetric = this.a.getDisplayToClickMetric();
                analyticsClient.a(displayToClickMetric, this.a.getLogEntry(), displayToClickMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(String id) throws Throwable {
                if (this.a.getAdInternal$vungle_ads_release().i()) {
                    this.a.getAdInternal$vungle_ads_release().a(h.c);
                }
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdEnd$1(this.a));
                this.a.getShowToCloseMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 showToCloseMetric = this.a.getShowToCloseMetric();
                analyticsClient.a(showToCloseMetric, this.a.getLogEntry(), showToCloseMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(String id) throws Throwable {
                this.a.getAdInternal$vungle_ads_release().a(h.e);
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdImpression$1(this.a));
                this.a.getPresentToDisplayMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                t1 presentToDisplayMetric = this.a.getPresentToDisplayMetric();
                analyticsClient.a(presentToDisplayMetric, this.a.getLogEntry(), presentToDisplayMetric.b);
                this.a.getDisplayToClickMetric().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(String id) throws Throwable {
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdLeftApplication$1(this.a));
                AnalyticsClient.a(AnalyticsClient.INSTANCE, this.a.getLeaveApplicationMetric(), this.a.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(String id) {
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(String id) throws Throwable {
                this.a.getAdInternal$vungle_ads_release().a(h.d);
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
                y.a(new NativeAd$adPlayCallback$1$onAdStart$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(VungleError error) throws Throwable {
                N.m18278jtfZsNJMlC(error, "error");
                this.a.getAdInternal$vungle_ads_release().a(h.g);
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onFailure$1(this.a, error));
                this.a.getShowToFailMetric().d();
                AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric(), this.a.getLogEntry(), error.getCode() + '-' + error.getErrorMessage());
            }
        };
    }

    public static final void a(NativeAd nativeAd, View view) {
        N.m18278jtfZsNJMlC(nativeAd, "this$0");
        nativeAd.y.v();
    }

    public static final void b(NativeAd nativeAd, View view) {
        N.m18278jtfZsNJMlC(nativeAd, "this$0");
        nativeAd.y.w();
    }

    @AdOptionsPosition
    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    public final String getAdBodyText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_DESCRIPTION")) == null) ? "" : str;
    }

    public final String getAdCallToActionText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_TEXT")) == null) ? "" : str;
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    public final String getAdSponsoredText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("SPONSORED_BY")) == null) ? "" : str;
    }

    public final Double getAdStarRating() {
        return this.y.m();
    }

    public final String getAdTitle() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_NAME")) == null) ? "" : str;
    }

    public final String getAppIcon() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_ICON")) == null) ? "" : str;
    }

    public final float getMediaAspectRatio() {
        return this.y.x;
    }

    /* JADX INFO: renamed from: getMediaView, reason: from getter */
    public final MediaView getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: getNativeDisplayDurationMetric$vungle_ads_release, reason: from getter */
    public final n2 getNativeDisplayDurationMetric() {
        return this.nativeDisplayDurationMetric;
    }

    public final NativeVideoOptions getVideoOptions() {
        return this.y.r();
    }

    public final boolean hasCallToAction() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
            str = "";
        }
        return str.length() > 0;
    }

    public final boolean hasVideoContent() {
        return this.y.s();
    }

    public final void performCTA() {
        String str;
        r1 r1Var = this.y;
        w wVar = r1Var.t;
        if (wVar != null) {
            LinkedHashMap linkedHashMap = r1Var.u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
                str = "";
            }
            wVar.a("download", (String) null, str);
        }
    }

    public final void registerViewForInteraction(FrameLayout rootView, MediaView mediaView, ImageView adIconView, Collection<? extends View> clickableViews) throws Throwable {
        N.m18278jtfZsNJMlC(rootView, "rootView");
        N.m18278jtfZsNJMlC(mediaView, "mediaView");
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("registerViewForInteraction ");
        sbA.append(hashCode());
        t.c("NativeAd", sbA.toString());
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        this.z++;
        this.nativeDisplayDurationMetric.e();
        getResponseToShowMetric().d();
        AnalyticsClient.a(analyticsClient, getResponseToShowMetric(), getLogEntry());
        getAdInternal$vungle_ads_release().g().e();
        getShowToFailMetric().e();
        getShowToCloseMetric().e();
        if (getAdInternal$vungle_ads_release().i()) {
            if (N.m18265EcrQTnpuWeUzy(this.u, rootView)) {
                t.a("NativeAd", "no-op when re-play it on the same root view");
                return;
            }
            unregisterView();
        }
        this.B.set(false);
        VungleError vungleErrorA = getAdInternal$vungle_ads_release().a(true);
        if (vungleErrorA != null) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("registerViewForInteraction can NOT play. ");
            sbA2.append(hashCode());
            sbA2.append(' ');
            sbA2.append(vungleErrorA);
            t.c("NativeAd", sbA2.toString());
            if (getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                getAdInternal$vungle_ads_release().a(h.g);
            }
            BaseAdListener adListener = getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(this, vungleErrorA);
                return;
            }
            return;
        }
        this.u = rootView;
        this.t = mediaView;
        this.s = adIconView;
        this.v = clickableViews;
        this.y.a(rootView, this.C);
        if (this.w == null) {
            this.w = new l(getContext());
        }
        l lVar = this.w;
        if (lVar != null) {
            lVar.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.h9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NativeAd.a(this.f19106hKqkFVOX, view);
                }
            });
        }
        if (clickableViews == null) {
            clickableViews = AbstractC1959MlCi.m24248RSAaYb(mediaView);
        }
        Iterator<T> it = clickableViews.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.i9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NativeAd.b(this.f19203hKqkFVOX, view);
                }
            });
        }
        l lVar2 = this.w;
        if (lVar2 != null) {
            lVar2.a(rootView, this.adOptionsPosition);
        }
        this.y.a(mediaView);
        mediaView.a(this.y);
        this.y.a(adIconView);
        r1 r1Var = this.y;
        l lVar3 = this.w;
        r1Var.c(lVar3 != null ? lVar3.getPrivacyIcon$vungle_ads_release() : null);
        this.y.a(rootView, getAdConfig().getWatermark$vungle_ads_release());
        getAdInternal$vungle_ads_release().g().d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, getAdInternal$vungle_ads_release().g(), getLogEntry());
        getAdInternal$vungle_ads_release().h().e();
    }

    public final void setAdOptionsPosition(int i) {
        this.adOptionsPosition = i;
    }

    public final void unregisterView() throws Throwable {
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("unregisterView  ");
        sbA.append(hashCode());
        t.c("NativeAd", sbA.toString());
        if (this.B.getAndSet(true)) {
            return;
        }
        this.nativeDisplayDurationMetric.d();
        this.nativeDisplayDurationMetric.b = String.valueOf(this.z);
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.nativeDisplayDurationMetric, getLogEntry(), 4);
        Collection collection = this.v;
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(null);
            }
        }
        this.v = null;
        this.u = null;
        MediaView mediaView = this.t;
        if (mediaView != null) {
            mediaView.setOnClickListener(null);
            mediaView.setOnTouchListener(null);
            mediaView.removeAllViews();
            e eVar = mediaView.b;
            if (eVar != null) {
                eVar.a();
            }
            mediaView.b = null;
        }
        this.t = null;
        l lVar = this.w;
        if (lVar != null) {
            lVar.a();
        }
        this.w = null;
        r1 r1Var = this.y;
        a0 a0Var = r1Var.z;
        if (a0Var != null) {
            ViewParent parent = a0Var.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(a0Var);
            }
        }
        r1Var.z = null;
        r1Var.n().a();
        w wVar = r1Var.t;
        if (wVar != null) {
            com.vungle.ads.internal.omsdk.b bVar = wVar.n;
            if (bVar != null) {
                AdSession adSession = bVar.b;
                if (adSession != null) {
                    adSession.finish();
                }
                bVar.b = null;
                bVar.c = null;
                bVar.d = null;
            }
            AlertDialog alertDialog = wVar.h;
            if (alertDialog != null && alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            Long l = wVar.e;
            if (l != null) {
                List listB = wVar.c.b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((c) wVar.d).k()));
                if (listB != null) {
                    Iterator it2 = listB.iterator();
                    while (it2.hasNext()) {
                        p pVar = new p((String) it2.next());
                        pVar.i = "ad.close";
                        pVar.j = wVar.a();
                        wVar.b().a(pVar.a(), false);
                    }
                }
            }
            a aVar = wVar.f;
            if (aVar != null) {
                aVar.a("end", null, ((r1) wVar.b).q());
            }
        }
        try {
            ImageView imageView = this.s;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Exception e) {
            boolean z2 = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("error msg: ");
            sbA2.append(e.getLocalizedMessage());
            t.c("NativeAd", sbA2.toString());
        }
        ImageView imageView2 = this.s;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        this.s = null;
    }

    @Override // com.vungle.ads.BaseAd
    public r1 constructAdInternal$vungle_ads_release(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        return new r1(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeAd(Context context, String str) {
        this(context, str, new AdConfig());
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "placementId");
    }
}
