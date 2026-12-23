package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C2714e2;
import com.inmobi.media.EnumC2822i6;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2714e2 extends AbstractC2920m1 implements Application.ActivityLifecycleCallbacks {
    public final String F;
    public final String G;
    public boolean H;
    public int I;
    public final C2740f2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2714e2(Context context, C3178w0 c3178w0, AbstractC2682cl abstractC2682cl) {
        super(context, c3178w0, abstractC2682cl);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "placement");
        String simpleName = C2714e2.class.getSimpleName();
        this.F = simpleName;
        this.G = "InMobi";
        this.J = new C2740f2();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, "TAG");
        long j = c3178w0.a;
        a(context, c3178w0, abstractC2682cl);
    }

    public static final void a(C2714e2 c2714e2, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, int i) {
        int iIndexOf = c2714e2.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        try {
            AbstractC2791h1 abstractC2791h1N = c2714e2.n();
            C3239y9 c3239y9 = c2714e2.i;
            if (c3239y9 != null) {
                String str = c2714e2.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.c(str, "callback onShowNextPodAd");
            }
            if (abstractC2791h1N != null) {
                abstractC2791h1N.a(i, iIndexOf, gestureDetectorOnGestureListenerC3222xi);
            }
        } catch (Exception unused) {
            c2714e2.b(iIndexOf, false);
            c2714e2.e(iIndexOf);
        }
    }

    public static final void b(C2714e2 c2714e2) {
        try {
            if (c2714e2.b == 7) {
                int i = c2714e2.I - 1;
                c2714e2.I = i;
                if (i == 0) {
                    c2714e2.c((byte) 6);
                    AbstractC2791h1 abstractC2791h1N = c2714e2.n();
                    if (abstractC2791h1N != null) {
                        abstractC2791h1N.a();
                    }
                }
            }
        } catch (Exception e) {
            C3239y9 c3239y9 = c2714e2.i;
            if (c3239y9 != null) {
                String str = c2714e2.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.b(str, "BannerAdUnit.onAdScreenDismissed threw unexpected error: " + e.getMessage());
            }
        }
    }

    public static final void c(C2714e2 c2714e2) {
        try {
            if (c2714e2.b != 6) {
                if (c2714e2.b == 7) {
                    c2714e2.I++;
                    return;
                }
                return;
            }
            c2714e2.I++;
            c2714e2.c((byte) 7);
            C3239y9 c3239y9 = c2714e2.i;
            if (c3239y9 != null) {
                String str = c2714e2.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.d(str, "AdUnit " + c2714e2 + " state - ACTIVE");
            }
            C3239y9 c3239y10 = c2714e2.i;
            if (c3239y10 != null) {
                c3239y10.c(c2714e2.G, "Successfully displayed banner ad for placement Id : " + c2714e2.l);
            }
            AbstractC2791h1 abstractC2791h1N = c2714e2.n();
            if (abstractC2791h1N != null) {
                c2714e2.a(abstractC2791h1N);
            }
        } catch (Exception e) {
            C3239y9 c3239y11 = c2714e2.i;
            if (c3239y11 != null) {
                String str2 = c2714e2.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y11.b(str2, "BannerAdUnit.onAdScreenDisplayed threw unexpected error: " + e.getMessage());
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void D() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "load " + this);
        }
        if (W()) {
            super.D();
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final boolean F() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 == null) {
            return false;
        }
        String str = this.F;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
        c3239y9.c(str, "missingPrerequisitesForAd " + this);
        return false;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void G() {
        AbstractC2791h1 abstractC2791h1N;
        super.G();
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            c3239y9.c(this.G, "Banner ad fetch successful for placement id: " + this.l);
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(t(), "html") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(t(), "htmlUrl")) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 57);
        }
        if (this.b != 2 || (abstractC2791h1N = n()) == null) {
            return;
        }
        c(abstractC2791h1N);
    }

    public boolean W() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "canProceedToLoad " + this);
        }
        F();
        if (1 == this.b || 2 == this.b) {
            Xb.a((byte) 1, this.G, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                String str2 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            }
            if (1 == this.b) {
                b((short) 2008);
            } else {
                b((short) 2011);
            }
            return false;
        }
        if (7 != this.b) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                c3239y11.c(this.G, "Fetching a Banner ad for placement id: " + this.l);
            }
            E();
            return true;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            String str3 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y12.b(str3, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.l.a);
        }
        return false;
    }

    public final void X() {
        AbstractC2762fo viewableAd;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "onPause " + this);
        }
        byte b = this.b;
        if (b == 4 || b == 6 || b == 7) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = j();
            Context contextO = o();
            if (gestureDetectorOnGestureListenerC3222xiJ == null || contextO == null || (viewableAd = gestureDetectorOnGestureListenerC3222xiJ.getViewableAd()) == null) {
                return;
            }
            viewableAd.a(contextO, (byte) 1);
        }
    }

    public final void Y() {
        AbstractC2762fo viewableAd;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "onResume " + this);
        }
        byte b = this.b;
        if (b == 4 || b == 6 || b == 7) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = j();
            Context contextO = o();
            if (gestureDetectorOnGestureListenerC3222xiJ == null || contextO == null || (viewableAd = gestureDetectorOnGestureListenerC3222xiJ.getViewableAd()) == null) {
                return;
            }
            viewableAd.a(contextO, (byte) 0);
        }
    }

    public final void Z() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "registerLifeCycleCallbacks " + this);
        }
        Context contextO = o();
        if (contextO != null) {
            AbstractC2757fj.a(contextO, this);
        }
    }

    public final void b0() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "renderAdPostInternetCheck");
        }
        try {
            if (N()) {
                return;
            }
            C3075s1 c3075s1 = this.z;
            c3075s1.getClass();
            c3075s1.g = SystemClock.elapsedRealtime();
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.wv
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2714e2.f(this.f20252hKqkFVOX);
                    }
                });
            }
        } catch (IllegalStateException e) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                String str2 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.a(str2, "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    public final void c0() {
        Application application;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "unregisterLifeCycleCallbacks " + this);
        }
        Context contextO = o();
        Activity activity = contextO instanceof Activity ? (Activity) contextO : null;
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        application.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void d() {
        this.J.a = false;
        super.d();
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final synchronized void e(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        try {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                String str = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.a(str, "onAdScreenDismissed " + this);
            }
            super.e(gestureDetectorOnGestureListenerC3222xi);
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.rv
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2714e2.b(this.f19965hKqkFVOX);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final synchronized void f(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        try {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                String str = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.a(str, "onAdScreenDisplayed " + this);
            }
            super.f(gestureDetectorOnGestureListenerC3222xi);
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.vv
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2714e2.c(this.f20197hKqkFVOX);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void i() {
        if (this.h.isEmpty()) {
            return;
        }
        boolean z = this.s;
        String str = KLiisXuGtUW.NEgR;
        if (z) {
            Integer num = (Integer) AbstractC2183aYbLdHgw.m25168YbLdHgw(this.r);
            if (num != null) {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) AbstractC2183aYbLdHgw.m25148xb13f1487(this.h, num.intValue());
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi != null ? gestureDetectorOnGestureListenerC3222xi.getMarkupType() : null, str)) {
                    b(gestureDetectorOnGestureListenerC3222xi, AbstractC2920m1.p(gestureDetectorOnGestureListenerC3222xi));
                    gestureDetectorOnGestureListenerC3222xi.g();
                    return;
                }
                return;
            }
            return;
        }
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            if (!this.r.contains(Integer.valueOf(i))) {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i);
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi2 != null ? gestureDetectorOnGestureListenerC3222xi2.getMarkupType() : null, str)) {
                    b(gestureDetectorOnGestureListenerC3222xi2, AbstractC2920m1.p(gestureDetectorOnGestureListenerC3222xi2));
                    gestureDetectorOnGestureListenerC3222xi2.g();
                }
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final HashMap l() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "adSpecificRequestParams getter " + this);
        }
        HashMap map = new HashMap();
        map.put("u-rt", this.H ? "1" : "0");
        map.put("mk-ad-slot", this.l.h);
        return map;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public String m() {
        return "banner";
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void o(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        int iIndexOf;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (this.s && (iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi)) > this.p && gestureDetectorOnGestureListenerC3222xi.J != EnumC2814ho.VISIBLE) {
            this.r.remove(Integer.valueOf(iIndexOf));
        } else {
            V();
            super.o(gestureDetectorOnGestureListenerC3222xi);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityCreated " + this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityDestroyed " + this);
        }
        Context contextO = o();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(contextO, activity)) {
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(contextO, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) contextO).getApplication().unregisterActivityLifecycleCallbacks(this);
            d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityPaused " + this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityResumed " + this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "outState");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivitySaveInstanceState " + this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityStarted " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(o(), activity)) {
            Y();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onActivityStopped " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(o(), activity)) {
            X();
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final GestureDetectorOnGestureListenerC3222xi r() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "htmlAdContainer getter " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (this.h.size() <= 0 || this.p >= this.h.size()) ? null : (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.p);
        if (this.l.l && gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.l();
        }
        return gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final byte u() {
        return (byte) 0;
    }

    public final void a0() {
        AdConfig adConfig;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l.f, "AB") && (adConfig = this.c) != null && adConfig.getSkipNetCheckHB()) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                String str = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y9.a(str, "renderAd without internet check");
            }
            b0();
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            String str2 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.a(str2, heJnkK.auyytyz);
        }
        a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.sv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2714e2.e(this.f20018hKqkFVOX);
            }
        }, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.tv
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C2714e2.a(this.f20087hKqkFVOX, (EnumC2822i6) obj);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void m(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "handleRenderViewSignaledAdReady " + this);
        }
        super.m(gestureDetectorOnGestureListenerC3222xi);
        if (this.s && this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) > 0 && this.b == 6) {
            b((byte) 1);
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.p);
            if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                gestureDetectorOnGestureListenerC3222xi2.a(true);
                return;
            }
            return;
        }
        if (this.b != 2) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                String str2 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.a(str2, "AdUnit is not in available state, ignoring the ad ready signal - " + ((int) this.b));
                return;
            }
            return;
        }
        b((byte) 1);
        c((byte) 4);
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            String str3 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y11.d(str3, "AdUnit " + this + " state - READY");
        }
        C3075s1 c3075s1 = this.z;
        c3075s1.getClass();
        c3075s1.i = SystemClock.elapsedRealtime();
        Q();
        T();
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            c3239y12.c(this.G, "Successfully loaded Banner ad markup in the WebView for placement id: " + this.l);
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            d(abstractC2791h1N);
        } else {
            C3239y9 c3239y13 = this.i;
            if (c3239y13 != null) {
                String str4 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                c3239y13.b(str4, "AdUnit listener is null");
            }
        }
        h();
    }

    public static final void d(C2714e2 c2714e2) {
        try {
            if (c2714e2.b == 4) {
                c2714e2.c((byte) 6);
                C3239y9 c3239y9 = c2714e2.i;
                if (c3239y9 != null) {
                    String str = c2714e2.F;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                    c3239y9.d(str, "AdUnit " + c2714e2 + " state - RENDERED");
                }
            }
        } catch (Exception e) {
            C3239y9 c3239y10 = c2714e2.i;
            if (c3239y10 != null) {
                String str2 = c2714e2.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "BannerAdUnit.onRenderViewVisible threw unexpected error: " + e.getMessage());
            }
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho e(C2714e2 c2714e2) {
        C3239y9 c3239y9 = c2714e2.i;
        if (c3239y9 != null) {
            String str = c2714e2.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "loadWithRetry success");
        }
        c2714e2.b0();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void f(C2714e2 c2714e2) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        if (c2714e2.s) {
            c2714e2.q = System.currentTimeMillis();
            AdSet adSetS = c2714e2.s();
            if (adSetS != null && (ads = adSetS.getAds()) != null) {
                int i = 0;
                for (Object obj : ads) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                    }
                    c2714e2.r.add(Integer.valueOf(i));
                    i = i2;
                }
            }
        }
        c2714e2.O();
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, short s, String str) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "failureErrorCode");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str2 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y9.a(str2, "handleRenderViewSignaledAdFailed " + this);
        }
        super.a(gestureDetectorOnGestureListenerC3222xi, s, str);
        if (this.s) {
            int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
            a(iIndexOf, true);
            if (iIndexOf > 0 && this.b == 6) {
                b((byte) 1);
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.p);
                if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                    gestureDetectorOnGestureListenerC3222xi2.a(false);
                }
            }
        }
        if (this.b == 2) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                c3239y10.c(this.G, "Failed to load the Banner markup in the WebView for placement id: " + this.l);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public final void b() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "closeAll " + this);
        }
    }

    public final boolean b(int i, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "isInValidShowPodIndex " + i + " " + this.r + " " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this + " ");
        }
        if (!this.r.contains(Integer.valueOf(i)) || i <= this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) || this.h.get(i) == null) {
            return true;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i);
        return (gestureDetectorOnGestureListenerC3222xi2 == null || gestureDetectorOnGestureListenerC3222xi2.C0) ? false : true;
    }

    public final void d(String str) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str2 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y9.c(str2, "setAdSize " + this);
        }
        C3178w0 c3178w0 = this.l;
        com.dev47apps.obsdroidcam.N.m18273ixm(str);
        c3178w0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<set-?>");
        c3178w0.h = str;
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.AbstractC3274zi
    public void i(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onRenderViewVisible " + this);
        }
        super.i(gestureDetectorOnGestureListenerC3222xi);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.qv
                @Override // java.lang.Runnable
                public final void run() {
                    C2714e2.d(this.f19925hKqkFVOX);
                }
            });
        }
    }

    public final void b(boolean z) {
        C3239y9 c3239y9;
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y10.a(str, "load " + this);
        }
        if (z && (c3239y9 = this.i) != null) {
            c3239y9.c(this.G, "Initiating Banner refresh for placement id: " + this.l);
        }
        this.H = z;
        D();
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public final void a(int i, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "loadPodAd " + this);
        }
        if (this.r.contains(Integer.valueOf(i)) && i > this.h.indexOf(gestureDetectorOnGestureListenerC3222xi)) {
            this.o = i;
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.uv
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2714e2.a(this.f20131hKqkFVOX);
                    }
                });
                return;
            }
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            String str2 = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.a(str2, "No more ads present in pod adSet or current adSet is not pod adSet");
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) copyOnWriteArrayList.get(copyOnWriteArrayList.indexOf(gestureDetectorOnGestureListenerC3222xi));
        if (gestureDetectorOnGestureListenerC3222xi2 != null) {
            gestureDetectorOnGestureListenerC3222xi2.a(false);
        }
    }

    public static final void a(C2714e2 c2714e2) {
        C3239y9 c3239y9 = c2714e2.i;
        if (c3239y9 != null) {
            String str = c2714e2.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "start loading html ad");
        }
        c2714e2.O();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public static final com.dev47apps.obsdroidcam.Ho a(C2714e2 c2714e2, EnumC2822i6 enumC2822i6) {
        short s;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "it");
        C3239y9 c3239y9 = c2714e2.i;
        if (c3239y9 != null) {
            String str = c2714e2.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.b(str, "loadWithRetry error - " + enumC2822i6);
        }
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "errorCode");
        int iOrdinal = enumC2822i6.ordinal();
        if (iOrdinal == 0) {
            s = 2122;
        } else if (iOrdinal != 21) {
            switch (iOrdinal) {
                case 12:
                    s = 2123;
                    break;
                case 13:
                    s = 2124;
                    break;
                case 14:
                    s = 2125;
                    break;
                case 15:
                    s = 2126;
                    break;
                case 16:
                    s = 2127;
                    break;
                default:
                    s = 2122;
                    break;
            }
        } else {
            s = 2229;
        }
        c2714e2.a(inMobiAdRequestStatus, true, s);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.InterfaceC3204x0
    public final void a(final int i, final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = this.F;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "showPodAdAtIndex " + this + " index - " + i);
        }
        if (!this.s) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                String str2 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, RUOsaeAVubb.WyakK);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.h;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) copyOnWriteArrayList.get(copyOnWriteArrayList.indexOf(gestureDetectorOnGestureListenerC3222xi));
            if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                gestureDetectorOnGestureListenerC3222xi2.b(false);
                return;
            }
            return;
        }
        if (b(i, gestureDetectorOnGestureListenerC3222xi)) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                String str3 = this.F;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                c3239y11.b(str3, "Cannot show an pod ad with invalid index passed");
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.h;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi3 = (GestureDetectorOnGestureListenerC3222xi) copyOnWriteArrayList2.get(copyOnWriteArrayList2.indexOf(gestureDetectorOnGestureListenerC3222xi));
            if (gestureDetectorOnGestureListenerC3222xi3 != null) {
                gestureDetectorOnGestureListenerC3222xi3.b(false);
                return;
            }
            return;
        }
        super.a(i, gestureDetectorOnGestureListenerC3222xi, context);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.xv
                @Override // java.lang.Runnable
                public final void run() {
                    C2714e2.a(this.f20316hKqkFVOX, gestureDetectorOnGestureListenerC3222xi, i);
                }
            });
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public void a(Z1 z1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(z1);
        }
        C2740f2 c2740f2 = this.J;
        c2740f2.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        if (!c2740f2.a && z1 == Z1.e) {
            c2740f2.a = true;
            C2773g9 c2773g9 = C2773g9.c;
            c2773g9.a = System.currentTimeMillis();
            c2773g9.b++;
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public void a(boolean z) {
        C2773g9 c2773g9 = C2773g9.c;
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "banner_audio_pref_file");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_mute_count", "key");
        int i = qaA.a.getInt("user_mute_count", 0);
        qaA.a("user_mute_count", z ? Math.max(0, i - 1) : i + 1, false);
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.AbstractC3274zi
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        super.a(gestureDetectorOnGestureListenerC3222xi, z);
        byte b = this.b;
        short s = 2227;
        if (b != 4 && b != 6) {
            if (b == 7) {
                if (this.b == 7) {
                    s = z ? (short) 2224 : (short) 2223;
                }
                gestureDetectorOnGestureListenerC3222xi.a(z, s);
                return;
            }
            return;
        }
        byte b2 = this.b;
        if (b2 == 4) {
            s = z ? (short) 2220 : (short) 2219;
        } else if (b2 == 6) {
            s = z ? (short) 2222 : (short) 2221;
        }
        K();
        gestureDetectorOnGestureListenerC3222xi.a(z, s);
    }
}
