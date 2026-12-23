package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C3214xa;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3214xa extends AbstractC2682cl {
    public static final /* synthetic */ int j = 0;
    public C3162va h;
    public boolean i;

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a() throws JSONException {
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.sD
            @Override // java.lang.Runnable
            public final void run() {
                C3214xa.a(this.f19991hKqkFVOX);
            }
        });
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        this.a = (byte) 0;
        this.b = null;
        C3162va c3162va = this.h;
        if (c3162va != null) {
            c3162va.d();
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public final void b(PublisherCallbacks publisherCallbacks) {
        C3162va c3162va;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "callbacks");
        if (this.c == null) {
            this.c = publisherCallbacks;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, Boolean.FALSE)) {
            C3162va c3162va2 = this.h;
            if (c3162va2 != null) {
                c3162va2.b((short) 2006);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            Xb.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
            return;
        }
        if (this.i) {
            C3162va c3162va3 = this.h;
            if (c3162va3 != null) {
                c3162va3.b((short) 2004);
            }
            publisherCallbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            Xb.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            return;
        }
        this.b = Boolean.TRUE;
        C3162va c3162va4 = this.h;
        if (c3162va4 == null || !a("InMobi", String.valueOf(c3162va4.l), publisherCallbacks) || (c3162va = this.h) == null) {
            return;
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (c3162va.d((publisherCallbacks2 == null || publisherCallbacks2.getType() != 1) ? (byte) 1 : (byte) 2)) {
            this.a = (byte) 1;
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                C3162va c3162va5 = this.h;
                c3239y11.c("InterstitialUnifiedAdManager", "Fetching an Interstitial ad for placement id: " + (c3162va5 != null ? c3162va5.l : null));
            }
            C3162va c3162va6 = this.h;
            Xb.a((byte) 2, "InterstitialUnifiedAdManager", "Fetching an Interstitial ad for placement id: " + (c3162va6 != null ? c3162va6.l : null));
            C3162va c3162va7 = this.h;
            if (c3162va7 != null) {
                c3162va7.e(this);
            }
            C3162va c3162va8 = this.h;
            if (c3162va8 != null) {
                c3162va8.D();
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void c(AdMetaInfo adMetaInfo) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        String str = wOsbJFEvz.sVlduVZ;
        if (c3239y9 != null) {
            c3239y9.c(str, "onAdLoadSucceeded");
        }
        if (this.h != null) {
            d(adMetaInfo);
            return;
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.b(str, "adUnit is null");
        }
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        byte b = this.a;
        if (b == 8 || b == 1) {
            b((AbstractC2920m1) null, inMobiAdRequestStatus);
            return;
        }
        if (b == 2) {
            Xb.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                c3239y11.b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, (short) 0);
            return;
        }
        if (b != 5) {
            Xb.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                c3239y12.b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
                return;
            }
            return;
        }
        Xb.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
        C3239y9 c3239y13 = this.f;
        if (c3239y13 != null) {
            c3239y13.b("InMobi", "Ad will be dismissed, Internal error");
        }
        C3162va c3162va = this.h;
        if (c3162va != null) {
            c3162va.b((byte) 4);
        }
        a();
    }

    public final void d(final AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.c("InterstitialUnifiedAdManager", "onLoadSuccess");
        }
        super.c(adMetaInfo);
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        this.a = (byte) 2;
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.qD
            @Override // java.lang.Runnable
            public final void run() {
                C3214xa.b(this.f19866hKqkFVOX, adMetaInfo);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final AbstractC2920m1 f() {
        return this.h;
    }

    public final boolean h() throws JSONException {
        byte b = this.a;
        if (b == 1) {
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            Xb.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, (short) 2147);
            return false;
        }
        if (b == 7) {
            Xb.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, (short) 2168);
            return false;
        }
        if (b != 5) {
            if (!this.i) {
                return true;
            }
            C3162va c3162va = this.h;
            if (c3162va != null) {
                c3162va.d((short) 2149);
            }
            Xb.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                c3239y11.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            return false;
        }
        C3162va c3162va2 = this.h;
        if (c3162va2 != null) {
            Xb.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + c3162va2.l);
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                C3162va c3162va3 = this.h;
                c3239y12.b("InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + (c3162va3 != null ? c3162va3.l : null));
            }
            a(false, (short) 2148);
        }
        return false;
    }

    public final void i() throws JSONException {
        C3162va c3162va;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "render");
        }
        C3162va c3162va2 = this.h;
        if (c3162va2 == null) {
            throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
        }
        if (c3162va2.b == 4 && this.e != null) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.c("InterstitialUnifiedAdManager", "already in ready state");
            }
            AdMetaInfo adMetaInfo = this.e;
            com.dev47apps.obsdroidcam.N.m18273ixm(adMetaInfo);
            d(adMetaInfo);
            return;
        }
        if (this.i) {
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                c3239y11.b("InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            }
            Xb.a((byte) 1, "InMobi", "Ad show is already called. Please wait for the the ad to be shown.");
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C3162va c3162va3 = this.h;
            if (c3162va3 != null) {
                c3162va3.c((short) 2128);
                return;
            }
            return;
        }
        C3162va c3162va4 = this.h;
        com.inmobi.media.ads.network.common.model.Ad adB = c3162va4 != null ? c3162va4.b(0) : null;
        C3162va c3162va5 = this.h;
        boolean zA = a("InMobi", String.valueOf(c3162va5 != null ? c3162va5.l : null));
        if (adB == null) {
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                c3239y12.b("InterstitialUnifiedAdManager", "ad is null. failure");
            }
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C3162va c3162va6 = this.h;
            if (c3162va6 != null) {
                c3162va6.b((short) 2166);
            }
        }
        if (this.e == null) {
            C3239y9 c3239y13 = this.f;
            if (c3239y13 != null) {
                c3239y13.b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
            }
            b(this.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C3162va c3162va7 = this.h;
            if (c3162va7 != null) {
                c3162va7.b((short) 2167);
            }
        }
        if (adB == null || !zA) {
            return;
        }
        PublisherCallbacks publisherCallbacks = this.c;
        if (publisherCallbacks != null && publisherCallbacks.getType() == 1 && (c3162va = this.h) != null) {
            c3162va.d((byte) 1);
        }
        C3239y9 c3239y14 = this.f;
        if (c3239y14 != null) {
            c3239y14.d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
        }
        this.a = (byte) 8;
        C3162va c3162va8 = this.h;
        if (c3162va8 != null) {
            c3162va8.Y();
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void d() throws JSONException {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        C3162va c3162va = this.h;
        if (c3162va != null) {
            if (c3162va.b != 6 && c3162va.b != 7) {
                a(true, (short) 2159);
            } else {
                c3162va.f(this);
            }
        }
    }

    public static final void a(C3214xa c3214xa) {
        C3239y9 c3239y9 = c3214xa.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = c3214xa.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
        }
    }

    public static final void a(C3214xa c3214xa, AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = c3214xa.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacks = c3214xa.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public final void a(boolean z, short s) throws JSONException {
        C3162va c3162va;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (s != 0 && (c3162va = this.h) != null) {
            c3162va.d(s);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.pD
            @Override // java.lang.Runnable
            public final void run() {
                C3214xa.c(this.f19786hKqkFVOX);
            }
        });
        if (z) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            this.a = (byte) 6;
            C3162va c3162va2 = this.h;
            if (c3162va2 != null) {
                c3162va2.d();
            }
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            c3239y11.a();
        }
    }

    public static final void c(C3214xa c3214xa) {
        C3239y9 c3239y9 = c3214xa.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c3214xa.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        C3239y9 c3239y10 = c3214xa.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
        C3162va c3162va = c3214xa.h;
        if (c3162va != null) {
            c3162va.b((byte) 4);
        }
    }

    public final void a(Activity activity) throws JSONException {
        C2991ok c2991ok;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "show");
        }
        C3162va c3162va = this.h;
        if (c3162va != null && (c2991ok = c3162va.H) != null) {
            c2991ok.b = true;
        }
        if (c3162va != null) {
            c3162va.R();
        }
        if (h()) {
            if (!AbstractC2719e7.a()) {
                if (this.h != null) {
                    a(true, (short) 2141);
                    return;
                }
                return;
            }
            C3162va c3162va2 = this.h;
            if (c3162va2 == null || !c3162va2.d((byte) 4)) {
                return;
            }
            this.i = true;
            C3162va c3162va3 = this.h;
            if (c3162va3 != null) {
                c3162va3.a(this, activity);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void b() throws JSONException {
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.oD
            @Override // java.lang.Runnable
            public final void run() {
                C3214xa.b(this.f19719hKqkFVOX);
            }
        });
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        this.a = (byte) 6;
        C3162va c3162va = this.h;
        if (c3162va != null) {
            c3162va.d();
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public final void a(C2626ah c2626ah, Context context, boolean z, String str) {
        C3162va c3162va;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ;
        C3162va c3162va2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2626ah, "pubSettings");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "logType");
        if (this.h == null) {
            C3126u0 c3126u0 = new C3126u0("int");
            c3126u0.b = c2626ah.a;
            c3126u0.d = c2626ah.c;
            c3126u0.c = c2626ah.d;
            c3126u0.e = c2626ah.h;
            c3126u0.k = c2626ah.f;
            this.h = new C3162va(context, c3126u0.a(), this);
        }
        if (z) {
            g();
        }
        String str2 = c2626ah.h;
        if (str2 != null) {
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.a();
            }
            C3239y9 c3239y9A = AbstractC2627ai.a(str, str2);
            this.f = c3239y9A;
            if (c3239y9A != null) {
                c3239y9A.a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null && (c3162va2 = this.h) != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c3162va2.i = c3239y10;
                C2635b0 c2635b0 = c3162va2.u;
                c2635b0.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c2635b0.f = c3239y10;
            }
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                c3239y11.a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            C3162va c3162va3 = this.h;
            com.dev47apps.obsdroidcam.N.m18273ixm(c3162va3);
            AbstractC2627ai.a(c3162va3, this.f);
        }
        C3162va c3162va4 = this.h;
        if (c3162va4 != null) {
            c3162va4.a(context);
        }
        C3162va c3162va5 = this.h;
        if (c3162va5 != null) {
            c3162va5.a(c2626ah.d);
        }
        C3162va c3162va6 = this.h;
        if (c3162va6 != null) {
            c3162va6.L();
        }
        if (c2626ah.e && (c3162va = this.h) != null && (gestureDetectorOnGestureListenerC3222xiJ = c3162va.j()) != null) {
            c3162va.G = true;
            gestureDetectorOnGestureListenerC3222xiJ.l();
        }
        WatermarkData watermarkData = this.g;
        if (watermarkData != null) {
            C3162va c3162va7 = this.h;
            if (c3162va7 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
                c3162va7.A = watermarkData;
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR = c3162va7.r();
                if (gestureDetectorOnGestureListenerC3222xiR != null) {
                    gestureDetectorOnGestureListenerC3222xiR.setWatermark(watermarkData);
                }
            }
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                c3239y12.c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void b(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        this.e = adMetaInfo;
        if (this.h == null) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((AbstractC2920m1) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a((short) 2190);
            return;
        }
        super.b(adMetaInfo);
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.rD
            @Override // java.lang.Runnable
            public final void run() {
                C3214xa.a(this.f19949hKqkFVOX, adMetaInfo);
            }
        });
    }

    public static final void b(C3214xa c3214xa) {
        C3239y9 c3239y9 = c3214xa.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c3214xa.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        C3162va c3162va = c3214xa.h;
        if (c3162va != null) {
            c3162va.b((byte) 4);
        }
    }

    public static final void b(C3214xa c3214xa, AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = c3214xa.f;
        if (c3239y9 != null) {
            c3239y9.a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacks = c3214xa.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadSucceeded(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a(AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        super.a(adMetaInfo);
        C3162va c3162va = this.h;
        if (c3162va != null) {
            c3162va.S();
        }
        this.i = false;
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final void a(WatermarkData watermarkData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        super.a(watermarkData);
        C3162va c3162va = this.h;
        if (c3162va != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
            c3162va.A = watermarkData;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR = c3162va.r();
            if (gestureDetectorOnGestureListenerC3222xiR != null) {
                gestureDetectorOnGestureListenerC3222xiR.setWatermark(watermarkData);
            }
        }
    }
}
