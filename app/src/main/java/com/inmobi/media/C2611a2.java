package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C2611a2;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2611a2 extends AbstractC2682cl {
    public R1 h;
    public R1 i;
    public R1 j;
    public R1 k;

    public C2611a2(InMobiAudio.a aVar) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aVar, "callbacks");
        this.c = aVar;
    }

    public static final void a(C2611a2 c2611a2, AdMetaInfo adMetaInfo) {
        PublisherCallbacks publisherCallbacks = c2611a2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public static final void b(C2611a2 c2611a2, AdMetaInfo adMetaInfo) {
        PublisherCallbacks publisherCallbacks = c2611a2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadSucceeded(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void c(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "onAdLoadSucceeded " + this);
        }
        super.c(adMetaInfo);
        this.a = (byte) 0;
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            c3239y10.d(str2, "AdManager state - CREATED");
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            String str3 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            c3239y11.a(str3, "Ad load successful, providing callback");
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.jt
            @Override // java.lang.Runnable
            public final void run() {
                C2611a2.b(this.f19313hKqkFVOX, adMetaInfo);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final AbstractC2920m1 f() {
        return m() ? this.j : this.k;
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final void g() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "submitAdLoadCalled " + this);
        }
        R1 r1 = this.k;
        if (r1 != null) {
            r1.P();
        }
    }

    public final void h() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "clear " + this);
        }
        p();
        R1 r1 = this.h;
        if (r1 != null) {
            r1.d();
        }
        this.h = null;
        R1 r2 = this.i;
        if (r2 != null) {
            r2.d();
        }
        this.i = null;
        this.j = null;
        this.k = null;
        this.b = null;
    }

    public final void i() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "pause " + this);
        }
        R1 r1 = this.j;
        if (r1 != null) {
            r1.X();
        }
    }

    public final void j() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "registerLifeCycleCallbacks " + this);
        }
        R1 r1 = this.h;
        if (r1 != null) {
            r1.Z();
        }
        R1 r2 = this.i;
        if (r2 != null) {
            r2.Z();
        }
    }

    public final void l() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "resume " + this);
        }
        R1 r1 = this.j;
        if (r1 != null) {
            r1.Y();
        }
    }

    public final boolean m() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "shouldUseForegroundUnit " + this);
        }
        R1 r1 = this.j;
        Byte bValueOf = r1 != null ? Byte.valueOf(r1.b) : null;
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            c3239y10.d(str2, "State - " + bValueOf);
        }
        if (bValueOf != null && bValueOf.byteValue() == 4) {
            return true;
        }
        if (bValueOf == null || bValueOf.byteValue() != 7) {
            return bValueOf != null && bValueOf.byteValue() == 6;
        }
        return true;
    }

    public final void n() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "submitAdShowCalled " + this);
        }
        R1 r1 = this.k;
        if (r1 != null) {
            r1.R();
        }
    }

    public final void o() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "swapAdUnits " + this);
        }
        R1 r1 = this.j;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(r1, this.h)) {
            this.j = this.i;
            this.k = this.h;
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(r1, this.i) || r1 == null) {
            this.j = this.h;
            this.k = this.i;
        }
    }

    public final void p() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "unregisterLifecycleCallbacks " + this);
        }
        R1 r1 = this.h;
        if (r1 != null) {
            r1.c0();
        }
        R1 r2 = this.i;
        if (r2 != null) {
            r2.c0();
        }
    }

    public final void k() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "loadIntoView " + this);
        }
        R1 r1 = this.k;
        if (r1 == null) {
            throw new IllegalStateException(IlwauBJaofeFM.BWQPxjd);
        }
        if (a("InMobi", String.valueOf(r1.l.a))) {
            this.a = (byte) 8;
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = AbstractC2637b2.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                c3239y10.d(str2, "AdManager state - LOADING_INTO_VIEW");
            }
            r1.a0();
        }
    }

    public final boolean a(long j) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "checkForRefreshRate " + this);
        }
        if (this.k == null) {
            return false;
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        int minRefreshInterval = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getAudio().getMinRefreshInterval();
        if (SystemClock.elapsedRealtime() - j >= minRefreshInterval * 1000) {
            return true;
        }
        a((short) 2175);
        b(this.k, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minRefreshInterval + " seconds"));
        String str2 = AbstractC2637b2.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
        R1 r1 = this.k;
        Xb.a((byte) 1, str2, "Ad cannot be refreshed before " + minRefreshInterval + " seconds (AdPlacement Id = " + (r1 != null ? r1.l : null) + ")");
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            R1 r2 = this.k;
            c3239y10.b(str2, "Ad cannot be refreshed before " + minRefreshInterval + " seconds (AdPlacement Id = " + (r2 != null ? r2.l : null) + ")");
        }
        return false;
    }

    public final void b(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adSize");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            c3239y9.a(str2, "load 1 " + this);
        }
        R1 r1 = this.k;
        if (r1 != null && a("InMobi", String.valueOf(r1.l.a), this.c) && r1.d((byte) 1)) {
            this.a = (byte) 1;
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str3 = AbstractC2637b2.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                c3239y10.d(str3, "AdManager state - LOADING");
            }
            this.e = null;
            r1.d(str);
            r1.b(false);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void b(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.c(str, "onAdFetchSuccess " + this);
        }
        R1 r1 = this.k;
        if ((r1 != null ? r1.b(0) : null) == null) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = AbstractC2637b2.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                c3239y10.b(str2, "adObject is null, fetch failed");
            }
            a((AbstractC2920m1) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            String str3 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            c3239y11.a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(adMetaInfo);
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.kt
            @Override // java.lang.Runnable
            public final void run() {
                C2611a2.a(this.f19369hKqkFVOX, adMetaInfo);
            }
        });
    }

    public final void a(RelativeLayout relativeLayout) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ;
        C3178w0 c3178w0;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "displayAd " + this);
        }
        R1 r1 = this.j;
        if (r1 == null || (gestureDetectorOnGestureListenerC3222xiJ = r1.j()) == null) {
            return;
        }
        AbstractC2762fo viewableAd = gestureDetectorOnGestureListenerC3222xiJ.getViewableAd();
        R1 r2 = this.j;
        if (r2 != null && (c3178w0 = r2.l) != null && c3178w0.l) {
            gestureDetectorOnGestureListenerC3222xiJ.l();
        }
        ViewParent parent = gestureDetectorOnGestureListenerC3222xiJ.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewC = viewableAd.c();
        viewableAd.a((Map) null);
        R1 r3 = this.k;
        if (r3 != null) {
            r3.X();
        }
        if (viewGroup == null) {
            relativeLayout.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
        R1 r4 = this.k;
        if (r4 != null) {
            r4.d();
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void b() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "onAdShowFailed " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.lt
            @Override // java.lang.Runnable
            public final void run() {
                C2611a2.a(this.f19503hKqkFVOX);
            }
        });
    }

    public final void b(RelativeLayout relativeLayout) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "showAudioAd");
        }
        R1 r1 = this.j;
        if (r1 != null && r1.b == 7) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            Xb.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                c3239y10.b(str2, "ad is active");
            }
            R1 r2 = this.k;
            if (r2 != null) {
                r2.f((short) 15);
                return;
            }
            return;
        }
        R1 r3 = this.k;
        if (r3 != null) {
            C3239y9 c3239y11 = r3.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y11.c("m1", "canProceedToShow");
            }
            if (r3.A()) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                Xb.a((byte) 1, "m1", "Ad Show has failed because current ad is expired. Please call load() again.");
                C3239y9 c3239y12 = r3.i;
                if (c3239y12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y12.b("m1", "ad is expired");
                }
                r3.d0();
                return;
            }
            byte b = r3.b;
            String str3 = NSeizlmZ.YNCWmEg;
            if (b == 1 || b == 2) {
                Xb.a((byte) 1, str3, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                C3239y9 c3239y13 = r3.i;
                if (c3239y13 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y13.b("m1", "ad is not ready");
                }
                C3239y9 c3239y14 = r3.i;
                if (c3239y14 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y14.a("m1", "callback - onShowFailure");
                }
                r3.f((short) 2152);
                return;
            }
            if (b == 3) {
                Xb.a((byte) 1, str3, "Ad Load has Failed. Please call load() again.");
                r3.f((short) 0);
                C3239y9 c3239y15 = r3.i;
                if (c3239y15 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y15.a("m1", "callback - onShowFailure");
                }
                C3239y9 c3239y16 = r3.i;
                if (c3239y16 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y16.b("m1", "ad is failed");
                    return;
                }
                return;
            }
            if (b == 8) {
                Xb.a((byte) 1, str3, "Ad Load has Failed. Please call load() again.");
                r3.f((short) 0);
                C3239y9 c3239y17 = r3.i;
                if (c3239y17 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y17.a("m1", "callback - onShowFailure");
                }
                C3239y9 c3239y18 = r3.i;
                if (c3239y18 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y18.b("m1", "ad is unloaded");
                    return;
                }
                return;
            }
            if (b == 0) {
                Xb.a((byte) 1, str3, "Ad Show has Failed. Please call load() before calling show().");
                r3.f((short) 0);
                C3239y9 c3239y19 = r3.i;
                if (c3239y19 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y19.a("m1", "callback - onShowFailure");
                }
                C3239y9 c3239y20 = r3.i;
                if (c3239y20 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y20.b("m1", "show called before load");
                    return;
                }
                return;
            }
            o();
            a(relativeLayout);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "onAdDismissed " + this);
        }
        this.a = (byte) 0;
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            c3239y10.d(str2, "AdManager state - CREATED");
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            c3239y11.a();
        }
        super.a();
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a(AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "onAdDisplayed");
        }
        super.a(adMetaInfo);
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.S();
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl, com.inmobi.media.AbstractC2791h1
    public final void a(AbstractC2920m1 abstractC2920m1, InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.b(str, "onAdLoadFailed");
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public static final void a(C2611a2 c2611a2) {
        C3239y9 c3239y9 = c2611a2.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacks = c2611a2.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayFailed();
        }
        C3239y9 c3239y10 = c2611a2.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public final void a(final InMobiAudio inMobiAudio) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAudio, "audio");
        C3239y9 c3239y9 = this.f;
        String str = SpZuYIVeht.uFLXRgUGiIeygX;
        if (c3239y9 != null) {
            String str2 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, str);
            c3239y9.a(str2, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                b(inMobiAudio);
            } else {
                this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ht
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2611a2.a(this.f19154hKqkFVOX, inMobiAudio);
                    }
                });
            }
        } catch (Exception e) {
            R1 r1 = this.k;
            if (r1 != null) {
                r1.f((short) 26);
            }
            String str3 = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, str);
            Xb.a((byte) 1, str3, "Unable to show ad; SDK encountered an unexpected error");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, str);
                c3239y10.b(str3, "Show failed with unexpected error: " + e.getMessage());
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final void b(short s) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.b(str, "submitAdLoadFailed " + this);
        }
        R1 r1 = this.k;
        if (r1 != null) {
            r1.c((short) 15);
        }
    }

    @Override // com.inmobi.media.AbstractC2682cl
    public final void a(short s) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = AbstractC2637b2.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            c3239y9.b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        R1 r1 = this.k;
        if (r1 != null) {
            r1.b(s);
        }
    }

    public final void a(Context context, C2626ah c2626ah, String str) {
        String str2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2626ah, "pubSettings");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adSize");
        String str3 = AbstractC2637b2.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
        C3126u0 c3126u0 = new C3126u0("audio");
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
        c3126u0.i = c2626ah.e;
        c3126u0.e = c2626ah.h;
        c3126u0.k = c2626ah.f;
        C3178w0 c3178w0A = c3126u0.a();
        R1 r1 = this.h;
        if (r1 != null && this.i != null) {
            r1.a(context, c3178w0A, this);
            R1 r2 = this.i;
            if (r2 != null) {
                r2.a(context, c3178w0A, this);
            }
        } else {
            this.h = new R1(context, c3178w0A, this);
            this.i = new R1(context, c3178w0A, this);
            this.k = this.h;
        }
        String str4 = c2626ah.h;
        if (str4 != null) {
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.a();
            }
            C3239y9 c3239y9A = AbstractC2627ai.a("audio", str4);
            this.f = c3239y9A;
            if (c3239y9A != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                c3239y9A.a(str3, "adding audioAdUnit1 to reference tracker");
            }
            R1 r3 = this.h;
            com.dev47apps.obsdroidcam.N.m18273ixm(r3);
            AbstractC2627ai.a(r3, this.f);
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                c3239y10.a(str3, "adding audioAdUnit2 to reference tracker");
            }
            R1 r4 = this.i;
            com.dev47apps.obsdroidcam.N.m18273ixm(r4);
            AbstractC2627ai.a(r4, this.f);
        }
    }

    public static final void a(C2611a2 c2611a2, RelativeLayout relativeLayout) {
        c2611a2.b(relativeLayout);
    }
}
