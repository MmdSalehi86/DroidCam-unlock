package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class Fi extends GestureDetectorOnGestureListenerC3222xi {
    public final byte k1;
    public final C3239y9 l1;
    public final String m1;
    public final GestureDetectorOnGestureListenerC3222xi n1;
    public final Ei o1;

    /* JADX INFO: Access modifiers changed from: private */
    public final GestureDetectorOnGestureListenerC3222xi getAdRenderView() {
        C3239y9 c3239y9;
        if (this.n1 == null && (c3239y9 = this.l1) != null) {
            c3239y9.b(this.m1, "Ad RenderView not found for id: " + getRoute().b);
        }
        return this.n1;
    }

    private static /* synthetic */ void getOverrideListener$annotations() {
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi
    public final void C() {
    }

    public final void Z() {
        Map<View, FriendlyObstructionPurpose> friendlyViews;
        C3239y9 c3239y9 = this.l1;
        if (c3239y9 != null) {
            c3239y9.a(this.m1, "initialize RenderViewSibling");
        }
        a(this.o1);
        GestureDetectorOnGestureListenerC3222xi adRenderView = getAdRenderView();
        setContextualDataHandler(adRenderView != null ? adRenderView.getContextualDataHandler() : null);
        GestureDetectorOnGestureListenerC3222xi adRenderView2 = getAdRenderView();
        setEmbeddedBrowserJsCallbacks(adRenderView2 != null ? adRenderView2.getEmbeddedBrowserJsCallbacks() : null);
        GestureDetectorOnGestureListenerC3222xi adRenderView3 = getAdRenderView();
        if (adRenderView3 == null || (friendlyViews = adRenderView3.getFriendlyViews()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<View, FriendlyObstructionPurpose> entry : friendlyViews.entrySet()) {
            if (!(entry.getKey() instanceof Fi)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        C3239y9 c3239y10 = this.l1;
        if (c3239y10 != null) {
            c3239y10.a(this.m1, "Setting friendly views from adRenderView: " + linkedHashMap);
        }
        setFriendlyViews(com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(linkedHashMap));
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi
    public final void a(Vf vf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vf, "orientationProperties");
        C3239y9 c3239y9 = this.l1;
        if (c3239y9 != null) {
            c3239y9.a(this.m1, "setOrientationProperties " + this);
        }
        setOrientationProperties(vf);
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi, com.inmobi.media.C
    public final void b() {
        k();
        removeAllViews();
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(this, "null cannot be cast to non-null type android.webkit.WebView");
        destroy();
    }

    public final InterfaceC3213x9 getLogger() {
        return this.l1;
    }

    public final byte getMPlacementType() {
        return this.k1;
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi, com.inmobi.media.C
    public AbstractC2762fo getViewableAd() {
        if (getMViewableAd() == null) {
            setMViewableAd(new O9(this, this, new C3237y7(getImpressionType(), getMCreativeType(), getMImpressionMinTimeViewed(), getMImpressionMinPercentageViewed(), getAdConfig().getViewability().getCompanionVisibilityMinPercentageViewed(), this.l1), this.l1));
        }
        AbstractC2762fo mViewableAd = getMViewableAd();
        com.dev47apps.obsdroidcam.N.m18273ixm(mViewableAd);
        return mViewableAd;
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi
    public final void n() {
        C3239y9 c3239y9 = this.l1;
        if (c3239y9 != null) {
            c3239y9.a(this.m1, "dismissCurrentViewContainer " + this);
        }
        Jc mediaProcessor = getMediaProcessor();
        if (mediaProcessor != null) {
            C3138uc c3138uc = mediaProcessor.c;
            if (c3138uc != null) {
                c3138uc.b();
            }
            mediaProcessor.c = null;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Default", getViewState())) {
            setAndUpdateViewState("Hidden");
        }
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        Jo webViewFactory = getWebViewFactory();
        String str = getRoute().a;
        webViewFactory.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webViewFactory.b.get(str);
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            c(gestureDetectorOnGestureListenerC3222xi, getRoute().b);
            return;
        }
        C3239y9 c3239y9 = this.l1;
        if (c3239y9 != null) {
            c3239y9.b(this.m1, "Not able to give show success as the source view is not present");
        }
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC3222xi
    public final void u() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fi(Context context, byte b, C3239y9 c3239y9, C2971o0 c2971o0, Jo jo, Yi yi, AdConfig adConfig) {
        super(context, b, null, null, c2971o0.r, 0L, c2971o0.s, c3239y9, yi, jo, c2971o0, adConfig, 92);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, GbCuehJmsKna.LEeBwVShjSOjpY);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2971o0, "adMetaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jo, "webViewFactory");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(yi, "route");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adConfig, "adConfig");
        this.k1 = b;
        this.l1 = c3239y9;
        this.m1 = "RenderViewSibling - " + yi.b;
        jo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
        this.n1 = (GestureDetectorOnGestureListenerC3222xi) jo.b.get("default");
        this.o1 = new Ei(this, jo, yi);
    }
}
