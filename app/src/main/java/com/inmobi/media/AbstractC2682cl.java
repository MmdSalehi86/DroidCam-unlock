package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.AbstractC2682cl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2682cl extends AbstractC2791h1 {
    public byte a;
    public Boolean b;
    public PublisherCallbacks c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public AdMetaInfo e;
    public C3239y9 f;
    public WatermarkData g;

    public static final void a(AbstractC2920m1 abstractC2920m1, AbstractC2682cl abstractC2682cl, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (abstractC2920m1 != null) {
            abstractC2920m1.b((byte) 1);
        }
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(inMobiAdRequestStatus);
        }
        C3239y9 c3239y10 = abstractC2682cl.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public final void b(final AbstractC2920m1 abstractC2920m1, final InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onLoadFailure " + this);
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y10.d("cl", "AdManager state - LOAD_FAILED");
        }
        this.a = (byte) 3;
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Ku
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(abstractC2920m1, this, inMobiAdRequestStatus);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void c() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdWillShow " + this);
        }
        byte b = this.a;
        if (b == 4 || b == 5) {
            return;
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Gu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.b(this.f16949hKqkFVOX);
            }
        });
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y10.d("cl", "AdManager state - WILL_DISPLAY");
        }
        this.a = (byte) 4;
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void e() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onUserLeftApplication " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Mu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.c(this.f17362hKqkFVOX);
            }
        });
    }

    public abstract AbstractC2920m1 f();

    public void g() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "submitAdLoadCalled " + this);
        }
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.P();
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(final InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdFetchFailed " + this);
        }
        this.a = (byte) 3;
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Hu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f17001hKqkFVOX, inMobiAdRequestStatus);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public void b(AdMetaInfo adMetaInfo) {
        AbstractC2920m1 abstractC2920m1F;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdFetchSuccess " + this);
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y10.d("cl", "AdManager state - FETCHED");
        }
        this.a = (byte) 7;
        PublisherCallbacks publisherCallbacks = this.c;
        if (publisherCallbacks == null || publisherCallbacks.getType() != 1 || (abstractC2920m1F = f()) == null) {
            return;
        }
        abstractC2920m1F.b((byte) 2);
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public void c(AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdLoadSucceeded " + this);
        }
        this.e = adMetaInfo;
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.b((byte) 1);
        }
    }

    public static final void a(AbstractC2682cl abstractC2682cl, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(inMobiAdRequestStatus);
        }
        C3239y9 c3239y10 = abstractC2682cl.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public static final void c(AbstractC2682cl abstractC2682cl) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    public static final void b(AbstractC2682cl abstractC2682cl) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public void a(final AdMetaInfo adMetaInfo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdDisplayed " + this);
        }
        if (this.a != 5) {
            this.e = adMetaInfo;
            this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Pu
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2682cl.a(this.f17565hKqkFVOX, adMetaInfo);
                }
            });
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y10.d("cl", "AdManager state - DISPLAYED");
            }
            this.a = (byte) 5;
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void b(final HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "rewards");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdRewardActionCompleted " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Iu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.b(this.f17055hKqkFVOX, map);
            }
        });
    }

    public static final void b(AbstractC2682cl abstractC2682cl, Map map) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRewardsUnlocked(map);
        }
    }

    public static final void a(AbstractC2682cl abstractC2682cl, AdMetaInfo adMetaInfo) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(adMetaInfo);
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public void a(AbstractC2920m1 abstractC2920m1, InMobiAdRequestStatus inMobiAdRequestStatus) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdLoadFailed " + this);
        }
        b(abstractC2920m1, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(final HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdInteraction " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Nu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f17414hKqkFVOX, map);
            }
        });
    }

    public static final void a(AbstractC2682cl abstractC2682cl, Map map) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(map);
        }
    }

    public final void a(PublisherCallbacks publisherCallbacks) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "callbacks");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "getSignals " + this);
        }
        if (f() != null) {
            this.c = publisherCallbacks;
            publisherCallbacks.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
        }
    }

    public void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        C3162va c3162va;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "callbacks");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "load " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, Boolean.TRUE)) {
            Xb.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y10.a("cl", "Cannot call load(byte[]) API after load() API is called");
            }
            C3214xa c3214xa = (C3214xa) this;
            b(c3214xa.h, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            C3162va c3162va2 = c3214xa.h;
            if (c3162va2 != null) {
                c3162va2.b((short) 2140);
                return;
            }
            return;
        }
        this.b = Boolean.FALSE;
        this.a = (byte) 1;
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null && (c3162va = ((C3214xa) this).h) != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y11, "logger");
            c3162va.i = c3239y11;
            C2635b0 c2635b0 = c3162va.u;
            c2635b0.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y11, "logger");
            c2635b0.f = c3239y11;
        }
        C3214xa c3214xa2 = (C3214xa) this;
        C3162va c3162va3 = c3214xa2.h;
        if (c3162va3 == null || !c3162va3.d((byte) 1)) {
            return;
        }
        C3239y9 c3239y12 = this.f;
        if (c3239y12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y12.a("cl", "load starting. Started INTERNAL_LOAD_TIMER");
        }
        this.c = publisherCallbacks;
        C3162va c3162va4 = c3214xa2.h;
        if (c3162va4 != null) {
            c3162va4.a(bArr);
        }
    }

    public void a(WatermarkData watermarkData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "setWatermark - " + watermarkData.getWatermarkBase64EncodedString());
        }
        this.g = watermarkData;
    }

    public final boolean a(String str, String str2, PublisherCallbacks publisherCallbacks) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "placementString");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.c(str, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            Xb.a((byte) 1, "cl", "preload() and load() cannot be called on the same instance, please use a different instance.");
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                c3239y10.b(str, "preload() and load() cannot be called on the same instance, please use a different instance.");
            }
            AbstractC2920m1 abstractC2920m1F = f();
            if (abstractC2920m1F != null) {
                abstractC2920m1F.b((short) 2005);
            }
            b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
        byte b = this.a;
        if (b == 8) {
            Xb.a((byte) 1, str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                c3239y11.b(str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            }
            AbstractC2920m1 abstractC2920m1F2 = f();
            if (abstractC2920m1F2 != null) {
                abstractC2920m1F2.b((short) 2002);
            }
            return false;
        }
        if (b == 1) {
            Xb.a((byte) 1, str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                c3239y12.b(str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            }
            AbstractC2920m1 abstractC2920m1F3 = f();
            if (abstractC2920m1F3 != null) {
                abstractC2920m1F3.b((short) 2001);
            }
            return false;
        }
        if (b != 5) {
            return true;
        }
        Xb.a((byte) 1, str, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + str2);
        C3239y9 c3239y13 = this.f;
        if (c3239y13 != null) {
            c3239y13.b(str, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + str2);
        }
        b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        AbstractC2920m1 abstractC2920m1F4 = f();
        if (abstractC2920m1F4 != null) {
            abstractC2920m1F4.c((short) 2003);
        }
        return false;
    }

    public final boolean a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "placementString");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "canRender " + this);
        }
        byte b = this.a;
        if (b == 1) {
            Xb.a((byte) 1, str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y10.b("cl", "adload in progress");
            }
            AbstractC2920m1 abstractC2920m1F = f();
            if (abstractC2920m1F != null) {
                abstractC2920m1F.c((short) 2129);
            }
            return false;
        }
        if (b == 8) {
            Xb.a((byte) 1, str, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + str2);
            C3239y9 c3239y11 = this.f;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y11.b("cl", "ad loading into view is in progress");
            }
            AbstractC2920m1 abstractC2920m1F2 = f();
            if (abstractC2920m1F2 != null) {
                abstractC2920m1F2.c((short) 2164);
            }
            return false;
        }
        if (b != 5) {
            if (b == 7) {
                return true;
            }
            C3239y9 c3239y12 = this.f;
            if (c3239y12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y12.b("cl", "ad in illegal state");
            }
            AbstractC2920m1 abstractC2920m1F3 = f();
            if (abstractC2920m1F3 != null) {
                abstractC2920m1F3.c((short) 2165);
            }
            AbstractC2920m1 abstractC2920m1F4 = f();
            if (abstractC2920m1F4 != null) {
                abstractC2920m1F4.K();
            }
            b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
        }
        Xb.a((byte) 1, str, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + str2);
        C3239y9 c3239y13 = this.f;
        if (c3239y13 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y13.b("cl", "ad active before renderAd");
        }
        AbstractC2920m1 abstractC2920m1F5 = f();
        if (abstractC2920m1F5 != null) {
            abstractC2920m1F5.c((short) 2130);
        }
        AbstractC2920m1 abstractC2920m1F6 = f();
        if (abstractC2920m1F6 != null) {
            abstractC2920m1F6.K();
        }
        b(f(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
        return false;
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public void a() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdDismissed " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Ou
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f17465hKqkFVOX);
            }
        });
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            c3239y10.a();
        }
    }

    public static final void a(AbstractC2682cl abstractC2682cl) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        C3239y9 c3239y10 = abstractC2682cl.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y10.b("cl", "callback is null");
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(final Fk fk) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "onAdImpression " + this);
        }
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Fu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f16880hKqkFVOX, fk);
            }
        });
    }

    public static final void a(AbstractC2682cl abstractC2682cl, Fk fk) {
        if (abstractC2682cl.c == null) {
            C3239y9 c3239y9 = abstractC2682cl.f;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
                c3239y9.b("cl", "callback is null");
            }
            if (fk != null) {
                fk.b();
                return;
            }
            return;
        }
        C3239y9 c3239y10 = abstractC2682cl.f;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y10.a("cl", "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(fk);
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(final Z1 z1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Lu
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f17241hKqkFVOX, z1);
            }
        });
    }

    public static final void a(AbstractC2682cl abstractC2682cl, Z1 z1) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.a("cl", "callback - onAudioStatusChanged - " + z1.a);
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(z1);
        }
    }

    @Override // com.inmobi.media.AbstractC2791h1
    public final void a(final String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "log");
        this.d.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Ju
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2682cl.a(this.f17139hKqkFVOX, str);
            }
        });
    }

    public static final void a(AbstractC2682cl abstractC2682cl, String str) {
        C3239y9 c3239y9 = abstractC2682cl.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", NIUmUeJA.qeZQcZViluj);
            c3239y9.a("cl", "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = abstractC2682cl.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(str);
        }
    }

    public void a(short s) {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("cl", "TAG");
            c3239y9.c("cl", "submitAdLoadDroppedAtSDK " + this);
        }
        AbstractC2920m1 abstractC2920m1F = f();
        if (abstractC2920m1F != null) {
            abstractC2920m1F.b(s);
        }
    }
}
