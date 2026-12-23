package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C2818i2;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2818i2 extends AbstractC2682cl {
    public final String h = "InMobi";
    public final String i = C2818i2.class.getSimpleName();
    public final String j = "x";
    public C2714e2 k;
    public C2714e2 l;
    public C2714e2 m;
    public C2714e2 n;

    public final void a(InMobiBanner inMobiBanner) {
        C3178w0 c3178w0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "banner");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "applyInlineAdaptiveSizeIfNeeded " + this);
        }
        C2714e2 c2714e2 = this.n;
        if (c2714e2 == null || (c3178w0 = c2714e2.l) == null || !c3178w0.j || c3178w0.i.length() == 0) {
            return;
        }
        List listM18514hKqkFVO = com.dev47apps.obsdroidcam.Pk.m18514hKqkFVO(c3178w0.i, new String[]{this.j}, false, 0, 6, null);
        if (listM18514hKqkFVO.size() != 2) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "Invalid adaptive ad size: " + c3178w0.i);
                return;
            }
            return;
        }
        Integer numM18046zyhKqkFVOX = com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX((String) listM18514hKqkFVO.get(0));
        Integer numM18046zyhKqkFVOX2 = com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX((String) listM18514hKqkFVO.get(1));
        Integer num = null;
        if (((numM18046zyhKqkFVOX == null || numM18046zyhKqkFVOX.intValue() <= 0) ? null : numM18046zyhKqkFVOX) != null) {
            if (numM18046zyhKqkFVOX2 != null && numM18046zyhKqkFVOX2.intValue() > 0) {
                num = numM18046zyhKqkFVOX2;
            }
            if (num != null) {
                inMobiBanner.updateLayoutParamsForResolvedSize$media_release(numM18046zyhKqkFVOX.intValue(), numM18046zyhKqkFVOX2.intValue());
                return;
            }
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            String str3 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y11.b(str3, "Invalid adaptive ad size: " + c3178w0.i);
        }
    }

    public final void b(InMobiBanner inMobiBanner) {
        C3178w0 c3178w0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "banner");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "displayAd " + this);
        }
        C2714e2 c2714e2 = this.m;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = c2714e2 != null ? c2714e2.j() : null;
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(gestureDetectorOnGestureListenerC3222xiJ)) {
            gestureDetectorOnGestureListenerC3222xiJ = null;
        }
        if (gestureDetectorOnGestureListenerC3222xiJ == null) {
            return;
        }
        AbstractC2762fo viewableAd = gestureDetectorOnGestureListenerC3222xiJ.getViewableAd();
        C2714e2 c2714e3 = this.m;
        if (c2714e3 != null && (c3178w0 = c2714e3.l) != null && c3178w0.l) {
            gestureDetectorOnGestureListenerC3222xiJ.l();
        }
        ViewParent parent = gestureDetectorOnGestureListenerC3222xiJ.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewC = viewableAd.c();
        viewableAd.a(new HashMap());
        C2714e2 c2714e4 = this.n;
        if (c2714e4 != null) {
            c2714e4.X();
        }
        C2714e2 c2714e5 = this.m;
        if (c2714e5 != null && c2714e5.b == 8) {
            View view = new View(inMobiBanner.getContext());
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            view.setBackgroundColor(-16777216);
            if (viewGroup == null) {
                inMobiBanner.addView(view, layoutParams);
            } else {
                viewGroup.removeAllViews();
                viewGroup.addView(view, layoutParams);
            }
            r();
        } else if (viewGroup == null) {
            inMobiBanner.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
        C2714e2 c2714e6 = this.n;
        if (c2714e6 != null) {
            c2714e6.d();
        }
    }

    public final void c(InMobiBanner inMobiBanner) {
        C3178w0 c3178w0;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "displayInternal " + this);
        }
        C2714e2 c2714e2 = this.m;
        if (c2714e2 == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = c2714e2.j();
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(gestureDetectorOnGestureListenerC3222xiJ)) {
            gestureDetectorOnGestureListenerC3222xiJ = null;
        }
        if (gestureDetectorOnGestureListenerC3222xiJ == null) {
            return;
        }
        AbstractC2762fo viewableAd = gestureDetectorOnGestureListenerC3222xiJ.getViewableAd();
        C2714e2 c2714e3 = this.m;
        if (c2714e3 != null && (c3178w0 = c2714e3.l) != null && c3178w0.l) {
            gestureDetectorOnGestureListenerC3222xiJ.l();
        }
        View viewC = viewableAd.c();
        viewableAd.a(new HashMap());
        ViewParent parent = gestureDetectorOnGestureListenerC3222xiJ.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (viewGroup == null) {
            inMobiBanner.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final AbstractC2920m1 f() {
        return q() ? this.m : this.n;
    }

    public final void h() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "canProceedForSuccess " + this);
        }
    }

    public final boolean i() {
        C2714e2 c2714e2;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "canScheduleRefresh " + this);
        }
        C2714e2 c2714e3 = this.n;
        if (c2714e3 == null) {
            return false;
        }
        byte b = c2714e3.b;
        if (b != 4 && b != 1 && b != 2 && ((c2714e2 = this.m) == null || c2714e2.b != 7)) {
            return true;
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.a(str2, "Ignoring an attempt to schedule refresh when an ad is already loading or active.");
        }
        return false;
    }

    public final void j() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "clear " + this);
        }
        t();
        C2714e2 c2714e2 = this.k;
        if (c2714e2 != null) {
            c2714e2.d();
        }
        this.k = null;
        C2714e2 c2714e3 = this.l;
        if (c2714e3 != null) {
            c2714e3.d();
        }
        this.l = null;
        this.f = null;
        this.m = null;
        this.n = null;
        this.b = null;
    }

    public final int k() {
        AdConfig adConfig;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "defaultRefreshInterval " + this);
        }
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F == null || (adConfig = abstractC2920m1F.c) == null) {
            return -1;
        }
        return adConfig.getDefaultRefreshInterval();
    }

    public final boolean l() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.m, this.k);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.n, this.k);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.m, this.l);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.n, this.l);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        Objects.toString(this.k);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        Objects.toString(this.l);
        C2714e2 c2714e2 = this.m;
        return c2714e2 != null && c2714e2.b == 7;
    }

    public final void m() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "pause " + this);
        }
        C2714e2 c2714e2 = this.m;
        if (c2714e2 != null) {
            c2714e2.X();
        }
    }

    public final void n() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "registerLifeCycleCallbacks " + this);
        }
        C2714e2 c2714e2 = this.k;
        if (c2714e2 != null) {
            c2714e2.Z();
        }
        C2714e2 c2714e3 = this.l;
        if (c2714e3 != null) {
            c2714e3.Z();
        }
    }

    public final void o() {
        C2714e2 c2714e2;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "render " + this);
        }
        C2714e2 c2714e3 = this.n;
        if (c2714e3 == null) {
            throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
        }
        if (a(this.h, String.valueOf(c2714e3.l.a))) {
            PublisherCallbacks publisherCallbacks = this.c;
            if (publisherCallbacks != null && publisherCallbacks.getType() == 1 && (c2714e2 = this.n) != null) {
                c2714e2.d((byte) 1);
            }
            this.a = (byte) 8;
            c2714e3.a0();
        }
    }

    public final void p() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "resume " + this);
        }
        C2714e2 c2714e2 = this.m;
        if (c2714e2 != null) {
            c2714e2.Y();
        }
    }

    public final boolean q() {
        C2714e2 c2714e2 = this.m;
        Byte bValueOf = c2714e2 != null ? Byte.valueOf(c2714e2.b) : null;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "shouldUseForegroundUnit " + this + " state - " + bValueOf);
        }
        if (bValueOf != null && bValueOf.byteValue() == 4) {
            return true;
        }
        if (bValueOf == null || bValueOf.byteValue() != 7) {
            return bValueOf != null && bValueOf.byteValue() == 6;
        }
        return true;
    }

    public final void r() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "submitAdShowFail " + this);
        }
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.d((short) 2239);
        }
    }

    public final void s() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "swapAdUnits " + this);
        }
        C2714e2 c2714e2 = this.m;
        if (c2714e2 == null) {
            this.m = this.k;
            this.n = this.l;
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2714e2, this.k)) {
            this.m = this.l;
            this.n = this.k;
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2714e2, this.l)) {
            this.m = this.k;
            this.n = this.l;
        }
    }

    public final void t() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "unregisterLifeCycleCallbacks " + this);
        }
        C2714e2 c2714e2 = this.k;
        if (c2714e2 != null) {
            c2714e2.c0();
        }
        C2714e2 c2714e3 = this.l;
        if (c2714e3 != null) {
            c2714e3.c0();
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void c(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onAdLoadSucceeded " + this);
        }
        super.c(adMetaInfo);
        this.a = (byte) 0;
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.a(str2, "Ad load successful, providing callback");
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.mx
            @Override // java.lang.Runnable
            public final void run() {
                C2818i2.b(this.f19574hKqkFVOX, adMetaInfo);
            }
        });
    }

    public final boolean a(long j) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "checkForRefreshRate " + this);
        }
        C2714e2 c2714e2 = this.n;
        if (c2714e2 == null) {
            return false;
        }
        AdConfig adConfig = c2714e2.c;
        com.dev47apps.obsdroidcam.N.m18273ixm(adConfig);
        int minimumRefreshInterval = adConfig.getMinimumRefreshInterval();
        if (SystemClock.elapsedRealtime() - j >= minimumRefreshInterval * 1000) {
            return true;
        }
        a((short) 2175);
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.b(str2, "Early refresh request");
        }
        b(this.n, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minimumRefreshInterval + " seconds"));
        String str3 = this.i;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
        C2714e2 c2714e3 = this.n;
        Xb.a((byte) 1, str3, "Ad cannot be refreshed before " + minimumRefreshInterval + " seconds (AdPlacement Id = " + (c2714e3 != null ? c2714e3.l : null) + ")");
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            String str4 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            C2714e2 c2714e4 = this.n;
            c3239y11.b(str4, "Ad cannot be refreshed before " + minimumRefreshInterval + " seconds (AdPlacement Id = " + (c2714e4 != null ? c2714e4.l : null) + ")");
        }
        return false;
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void b(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onAdFetchSuccess " + this);
        }
        this.e = adMetaInfo;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        C2714e2 c2714e2 = this.n;
        if ((c2714e2 != null ? c2714e2.b(0) : null) == null) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "backgroundAdUnit ad object is null");
            }
            a((AbstractC2920m1) null, inMobiAdRequestStatus);
            b((short) 2189);
            return;
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            String str3 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y11.a(str3, "Ad fetch successful, calling loadAd()");
        }
        super.b(adMetaInfo);
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.nx
            @Override // java.lang.Runnable
            public final void run() {
                C2818i2.a(this.f19640hKqkFVOX, adMetaInfo);
            }
        });
    }

    public static final void b(C2818i2 c2818i2, AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = c2818i2.f;
        if (c3239y9 != null) {
            String str = c2818i2.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacks = c2818i2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadSucceeded(adMetaInfo);
        } else {
            c2818i2.b((short) 2184);
        }
    }

    public final void b(short s) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "submitAdLoadFailed " + this);
        }
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.c(s);
        }
    }

    public final int a(int i, int i2) {
        AdConfig adConfig;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "getRefreshInterval " + this);
        }
        C2714e2 c2714e2 = this.n;
        if (c2714e2 == null || (adConfig = c2714e2.c) == null) {
            return i2;
        }
        return i < adConfig.getMinimumRefreshInterval() ? adConfig.getMinimumRefreshInterval() : i;
    }

    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        C2714e2 c2714e2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "callbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adSize");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y9.c(str2, "load 1 " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, Boolean.FALSE)) {
            b(this.n, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            C2714e2 c2714e3 = this.n;
            if (c2714e3 != null) {
                c2714e3.b((short) 2006);
            }
            Xb.a((byte) 1, this.h, "Cannot call load() API after calling load(byte[])");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str3 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                c3239y10.b(str3, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        this.b = Boolean.TRUE;
        if (this.c == null) {
            this.c = publisherCallbacks;
        }
        C2714e2 c2714e4 = this.n;
        if (c2714e4 == null || !a(this.h, String.valueOf(c2714e4.l), publisherCallbacks) || (c2714e2 = this.n) == null) {
            return;
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (c2714e2.d((publisherCallbacks2 == null || publisherCallbacks2.getType() != 1) ? (byte) 1 : (byte) 2)) {
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                String str4 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                c3239y11.d(str4, "AdManager state - LOADING");
            }
            this.a = (byte) 1;
            this.e = null;
            C2714e2 c2714e5 = this.n;
            com.dev47apps.obsdroidcam.N.m18273ixm(c2714e5);
            c2714e5.d(str);
            C2714e2 c2714e6 = this.n;
            com.dev47apps.obsdroidcam.N.m18273ixm(c2714e6);
            c2714e6.b(z);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        C2714e2 c2714e2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "callbacks");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "load 2 " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, Boolean.TRUE)) {
            Xb.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                c3239y10.b(str2, "Cannot call load(byte[]) API after load() API is called");
                return;
            }
            return;
        }
        this.b = Boolean.FALSE;
        this.a = (byte) 1;
        this.c = publisherCallbacks;
        if (this.n != null) {
            C2714e2 c2714e3 = this.m;
            if ((c2714e3 == null || !c2714e3.C()) && (c2714e2 = this.n) != null && c2714e2.d((byte) 1)) {
                C3239y9 c3239y11 = this.f;
                if (c3239y11 != null) {
                    String str3 = this.i;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                    c3239y11.a(str3, "timer started - load banner");
                }
                C2714e2 c2714e4 = this.n;
                if (c2714e4 != null) {
                    c2714e4.E();
                }
                C2714e2 c2714e5 = this.n;
                if (c2714e5 != null) {
                    c2714e5.a(bArr);
                }
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onAdDismissed " + this);
        }
        this.a = (byte) 0;
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.d(str2, "AdManager state - CREATED");
        }
        super.a();
    }

    public static final void a(C2818i2 c2818i2, AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = c2818i2.f;
        if (c3239y9 != null) {
            String str = c2818i2.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.a(str, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacks = c2818i2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchSuccessful(adMetaInfo);
            return;
        }
        C3239y9 c3239y10 = c2818i2.f;
        if (c3239y10 != null) {
            String str2 = c2818i2.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.b(str2, "callback null");
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(int i, final int i2, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        ViewParent parent;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "onShowNextPodAd " + this);
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.i;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            c3239y10.a(str2, "on Show next pod ad index: " + i);
        }
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            try {
                parent = gestureDetectorOnGestureListenerC3222xi.getParent();
            } catch (Exception unused) {
                C2714e2 c2714e2 = this.m;
                if (c2714e2 != null) {
                    c2714e2.e(i2);
                }
                C2714e2 c2714e3 = this.m;
                if (c2714e3 != null) {
                    c2714e3.b(i2, false);
                    return;
                }
                return;
            }
        } else {
            parent = null;
        }
        InMobiBanner inMobiBanner = parent instanceof InMobiBanner ? (InMobiBanner) parent : null;
        if (inMobiBanner != null) {
            C2714e2 c2714e4 = this.m;
            if (c2714e4 != null) {
                c2714e4.b(i2, true);
            }
            c(inMobiBanner);
            this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ox
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C2818i2.a(this.f19770hKqkFVOX, i2);
                }
            });
            return;
        }
        C2714e2 c2714e5 = this.m;
        if (c2714e5 != null) {
            c2714e5.e(i2);
        }
        C2714e2 c2714e6 = this.m;
        if (c2714e6 != null) {
            c2714e6.b(i2, false);
        }
    }

    public final void a(Context context, C2626ah c2626ah, String str) {
        String str2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2626ah, "pubSettings");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adSize");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("banner", "logType");
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        C3126u0 c3126u0 = new C3126u0("banner");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        if (context instanceof Activity) {
            str2 = "activity";
        } else {
            str2 = "others";
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "m10Context");
        c3126u0.j = str2;
        c3126u0.b = c2626ah.a;
        c3126u0.d = c2626ah.c;
        c3126u0.c = c2626ah.d;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adSize");
        c3126u0.g = str;
        String str3 = c2626ah.b;
        if (str3 == null) {
            str3 = "";
        }
        c3126u0.h = str3;
        c3126u0.i = c2626ah.e;
        c3126u0.e = c2626ah.h;
        c3126u0.k = c2626ah.f;
        C3178w0 c3178w0A = c3126u0.a();
        String str4 = c2626ah.h;
        if (str4 != null) {
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.a();
            }
            this.f = AbstractC2627ai.a("banner", str4);
        }
        C2714e2 c2714e2 = this.k;
        if (c2714e2 != null && this.l != null) {
            c2714e2.a(context, c3178w0A, this);
            C2714e2 c2714e3 = this.l;
            if (c2714e3 != null) {
                c2714e3.a(context, c3178w0A, this);
            }
        } else {
            this.k = new C2714e2(context, c3178w0A, this);
            C2714e2 c2714e4 = new C2714e2(context, c3178w0A, this);
            this.l = c2714e4;
            this.n = this.k;
            this.m = c2714e4;
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            C2714e2 c2714e5 = this.k;
            if (c2714e5 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c2714e5.i = c3239y10;
                C2635b0 c2635b0 = c2714e5.u;
                c2635b0.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c2635b0.f = c3239y10;
            }
            C2714e2 c2714e6 = this.l;
            if (c2714e6 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c2714e6.i = c3239y10;
                C2635b0 c2635b1 = c2714e6.u;
                c2635b1.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
                c2635b1.f = c3239y10;
            }
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                String str5 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
                c3239y11.a(str5, "adding mBannerAdUnit1 to reference tracker");
            }
            Nb nb = AbstractC2627ai.a;
            C2714e2 c2714e7 = this.k;
            com.dev47apps.obsdroidcam.N.m18273ixm(c2714e7);
            AbstractC2627ai.a(c2714e7, this.f);
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                String str6 = this.i;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "TAG");
                c3239y12.a(str6, "adding mBannerAdUnit2 to reference tracker");
            }
            C2714e2 c2714e8 = this.l;
            com.dev47apps.obsdroidcam.N.m18273ixm(c2714e8);
            AbstractC2627ai.a(c2714e8, this.f);
        }
        WatermarkData watermarkData = this.g;
        if (watermarkData != null) {
            C2714e2 c2714e9 = this.k;
            if (c2714e9 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
                c2714e9.A = watermarkData;
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR = c2714e9.r();
                if (gestureDetectorOnGestureListenerC3222xiR != null) {
                    gestureDetectorOnGestureListenerC3222xiR.setWatermark(watermarkData);
                }
            }
            C2714e2 c2714e10 = this.l;
            if (c2714e10 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
                c2714e10.A = watermarkData;
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR2 = c2714e10.r();
                if (gestureDetectorOnGestureListenerC3222xiR2 != null) {
                    gestureDetectorOnGestureListenerC3222xiR2.setWatermark(watermarkData);
                }
            }
        }
    }

    public static final void a(C2818i2 c2818i2, int i) throws JSONException {
        C2714e2 c2714e2 = c2818i2.m;
        if (c2714e2 != null) {
            c2714e2.a(i, false);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final void a(WatermarkData watermarkData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        super.a(watermarkData);
        C2714e2 c2714e2 = this.k;
        if (c2714e2 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
            c2714e2.A = watermarkData;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR = c2714e2.r();
            if (gestureDetectorOnGestureListenerC3222xiR != null) {
                gestureDetectorOnGestureListenerC3222xiR.setWatermark(watermarkData);
            }
        }
        C2714e2 c2714e3 = this.l;
        if (c2714e3 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
            c2714e3.A = watermarkData;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiR2 = c2714e3.r();
            if (gestureDetectorOnGestureListenerC3222xiR2 != null) {
                gestureDetectorOnGestureListenerC3222xiR2.setWatermark(watermarkData);
            }
        }
    }
}
