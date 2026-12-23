package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.C3162va;
import com.inmobi.media.EnumC2822i6;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3162va extends AbstractC2920m1 {
    public int F;
    public boolean G;
    public final C2991ok H;
    public gwGPDjtfZ I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3162va(Context context, C3178w0 c3178w0, C3214xa c3214xa) {
        super(context, c3178w0, c3214xa);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "adPlacement");
        this.H = new C2991ok();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
        long j = c3178w0.a;
        a(context, c3178w0, c3214xa);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("activity", "monetizationContext");
        super.L();
    }

    public static final void c(C3162va c3162va) {
        c3162va.g(c3162va.n());
    }

    public static final com.dev47apps.obsdroidcam.Ho d(C3162va c3162va) throws JSONException {
        c3162va.Z();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void e(C3162va c3162va) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        c3162va.O();
        if (c3162va.s) {
            AdSet adSetS = c3162va.s();
            int size = (adSetS == null || (ads = adSetS.getAds()) == null) ? 0 : ads.size();
            for (int i = 1; i < size; i++) {
                c3162va.o++;
                c3162va.O();
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void D() {
        if (W()) {
            super.D();
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void G() {
        super.G();
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(t(), "html") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(t(), "htmlUrl")) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 57);
            return;
        }
        if (this.b == 2) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                c3239y9.a("InMobiInterstitial", "Interstitial ad successfully fetched for placement id: " + this.l);
            }
            AbstractC2791h1 abstractC2791h1N = n();
            if (abstractC2791h1N != null) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                    c3239y10.a("va", "callback - onFetchSuccess");
                }
                c(abstractC2791h1N);
                return;
            }
            c((short) 2188);
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y11.b("va", "listener is null");
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void J() throws JSONException {
        super.J();
        this.F = 0;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void L() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("activity", "monetizationContext");
        super.L();
    }

    public final boolean W() throws JSONException {
        if (F()) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", "Some of the dependency libraries for Interstitial not found");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N == null || h(abstractC2791h1N)) {
            return false;
        }
        if (4 == this.b) {
            if (!A()) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                    c3239y10.a("va", "An ad is ready with the ad unit. Signaling ad load success ...");
                }
                AbstractC2791h1 abstractC2791h1N2 = n();
                if (abstractC2791h1N2 == null) {
                    C3239y9 c3239y11 = this.i;
                    if (c3239y11 != null) {
                        c3239y11.b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                    }
                } else {
                    c(abstractC2791h1N2);
                    d(abstractC2791h1N2);
                }
                return false;
            }
            super.d();
            this.I = null;
        }
        E();
        return true;
    }

    public final int X() {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        AdSet adSetS = s();
        if (adSetS != null) {
            int podSuccessCount = adSetS.getPodSuccessCount();
            Integer numValueOf = Integer.valueOf(podSuccessCount);
            if (podSuccessCount < 1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        AdSet adSetS2 = s();
        if (adSetS2 != null && (ads = adSetS2.getAds()) != null) {
            int size = ads.size();
            Integer numValueOf2 = size > 0 ? Integer.valueOf(size) : null;
            if (numValueOf2 != null) {
                return numValueOf2.intValue();
            }
        }
        return 1;
    }

    public final void Y() throws JSONException {
        AdConfig adConfig;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l.f, "AB") && (adConfig = this.c) != null && adConfig.getSkipNetCheckHB()) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", "renderAd without internet check");
            }
            Z();
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y10.a("va", "renderAd");
        }
        a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.QC
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3162va.d(this.f17586hKqkFVOX);
            }
        }, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.RC
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3162va.a(this.f17656hKqkFVOX, (EnumC2822i6) obj);
            }
        });
    }

    public final void Z() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y9.a("va", "renderAdPostInternetCheck");
        }
        super.J();
        this.F = 0;
        try {
            if (N()) {
                return;
            }
            C3075s1 c3075s1 = this.z;
            c3075s1.getClass();
            c3075s1.g = SystemClock.elapsedRealtime();
            String strT = t();
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "html") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "htmlUrl")) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                    c3239y10.a("va", "Cannot handle markupType: " + t());
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2121);
                return;
            }
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.TC
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3162va.e(this.f17810hKqkFVOX);
                    }
                });
            }
        } catch (IllegalStateException e) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y11.a("va", "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public final void a(int i, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
    }

    public final void a0() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y9.d("va", "AdUnit " + this + " state - READY");
        }
        c((byte) 4);
        C3075s1 c3075s1 = this.z;
        c3075s1.getClass();
        c3075s1.i = SystemClock.elapsedRealtime();
        Q();
        T();
        this.H.a = true;
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y10.a("va", "signaling Success");
            }
            d(abstractC2791h1N);
        }
    }

    public final short b(Context context) {
        int i;
        try {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", ">>> Starting InMobiAdActivity to display interstitial ad ...");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = j();
            if (gestureDetectorOnGestureListenerC3222xiJ == null) {
                return (short) 2155;
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(AppLovinMediationProvider.UNKNOWN, gestureDetectorOnGestureListenerC3222xiJ.getMarkupType())) {
                return (short) 2156;
            }
            SparseArray sparseArray = InMobiAdActivity.t;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xiJ, "container");
            int iHashCode = gestureDetectorOnGestureListenerC3222xiJ.hashCode();
            InMobiAdActivity.t.put(iHashCode, gestureDetectorOnGestureListenerC3222xiJ);
            Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                String string = UUID.randomUUID().toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                HashMap map = Y8.a;
                String string2 = string.toString();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string2, "key");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "obj");
                Y8.a.put(string2, new WeakReference(c3239y10));
                intent.putExtra("loggerCacheKey", string.toString());
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iHashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            String strT = t();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "html")) {
                i = 200;
            } else {
                i = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "htmlUrl") ? Sdk.SDKError.Reason.AD_CONSUMED_VALUE : 201;
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", i);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            if (context == null) {
                return (short) 2157;
            }
            if (this.s) {
                if (this.q == -1) {
                    this.q = System.currentTimeMillis();
                }
                if (this.o > 0) {
                    intent.setFlags(603979776);
                }
            }
            Context context2 = AbstractC2757fj.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
            return (short) 0;
        } catch (Exception e) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                c3239y11.b("InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
            return (short) 2154;
        }
    }

    public final void b0() {
        short s;
        MetaInfo metaInfo;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.c("m1", "submitAdNotReady " + this);
        }
        C2991ok c2991ok = this.H;
        C3075s1 c3075s1 = this.z;
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        String creativeType = (adQ == null || (metaInfo = adQ.getMetaInfo()) == null) ? null : metaInfo.getCreativeType();
        AdSet adSetS = s();
        Boolean boolValueOf = adSetS != null ? Boolean.valueOf(adSetS.getIsRewarded()) : null;
        String strT = t();
        String impressionId = null;
        Boolean bool = boolValueOf;
        byte b = this.b;
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null) {
            impressionId = adQ2.getImpressionId();
        }
        C3100t0 c3100t0 = new C3100t0(c3075s1, creativeType, bool, strT, b, impressionId);
        c2991ok.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3100t0, "adNotReadyMetadata");
        HashMap map = new HashMap();
        long j = c3075s1.c;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        if (b == 0) {
            s = 2204;
        } else if (b == 1) {
            s = 2282;
        } else if (b == 2) {
            s = 2283;
        } else if (b == 3) {
            s = 2284;
        } else if (b == 6) {
            s = 2285;
        } else if (b == 7) {
            s = 2209;
        } else {
            s = b == 8 ? (short) 2242 : (short) 2210;
        }
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", strT);
        if (creativeType != null) {
            map.put("creativeType", creativeType);
        }
        if (impressionId != null) {
            map.put("impressionId", impressionId);
        }
        if (bool != null) {
            map.put("isRewarded", bool);
        }
        String strA = c3075s1.a();
        if (strA.length() > 0) {
            map.put("metadataBlob", strA);
        }
        map.put("adType", c3075s1.a.m());
        map.put("networkType", F5.o());
        map.put("plId", Long.valueOf(c3075s1.a.l.a));
        map.put("isAdLoaded", Boolean.valueOf(c2991ok.a));
        String str = c3075s1.a.l.f;
        if (str != null) {
            map.put("plType", str);
        }
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdNotReady", map, EnumC3276zk.SDK);
    }

    public final void c0() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            c3239y9.a("InMobiInterstitial", "Successfully loaded Interstitial ad markup in the WebView for placement id: " + this.l);
        }
        h();
        a0();
    }

    public final void f(short s) {
        if (this.b == 2) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                c3239y9.a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + this.l);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    public final void g(AbstractC2791h1 abstractC2791h1) {
        if (this.b != 6) {
            if (this.b == 7) {
                this.F++;
                return;
            }
            return;
        }
        int i = this.F + 1;
        this.F = i;
        if (i != 1) {
            c((byte) 7);
            return;
        }
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            c3239y9.a("InMobiInterstitial", "Successfully displayed Interstitial for placement id: " + this.l);
        }
        if (abstractC2791h1 != null) {
            b((byte) 4);
            a(abstractC2791h1);
        }
    }

    public final boolean h(AbstractC2791h1 abstractC2791h1) {
        byte b = this.b;
        if (b == 1) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                c3239y9.b("InMobiInterstitial", "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.l);
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2008);
            return true;
        }
        if (b == 7 || b == 6) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                c3239y10.b("InMobiInterstitial", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.l);
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
            return true;
        }
        if (b != 2) {
            return false;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("html", t()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("htmlUrl", t())) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                c3239y11.b("InMobiInterstitial", "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.l);
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2011);
        } else {
            c(abstractC2791h1);
        }
        return true;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void i() {
        if (this.h.isEmpty()) {
            return;
        }
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            if (!this.r.contains(Integer.valueOf(i))) {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i);
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi != null ? gestureDetectorOnGestureListenerC3222xi.getMarkupType() : null, "htmlUrl")) {
                    b(gestureDetectorOnGestureListenerC3222xi, AbstractC2920m1.p(gestureDetectorOnGestureListenerC3222xi));
                    gestureDetectorOnGestureListenerC3222xi.g();
                }
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final String m() {
        return "int";
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void n(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (!this.s || !a(gestureDetectorOnGestureListenerC3222xi)) {
            V();
        }
        super.n(gestureDetectorOnGestureListenerC3222xi);
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final GestureDetectorOnGestureListenerC3222xi r() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (this.h.size() <= 0 || this.p >= this.h.size()) ? null : (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.p);
        if (this.G && gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.l();
        }
        return gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final byte u() {
        return (byte) 1;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void a(byte[] bArr) {
        if (W()) {
            super.a(bArr);
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void m(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        super.m(gestureDetectorOnGestureListenerC3222xi);
        if (!this.s) {
            if (this.b == 2) {
                b((byte) 1);
                c0();
                return;
            }
            return;
        }
        int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        if (iIndexOf < this.p) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", "Ignoring loaded ad with index " + iIndexOf + " as current rendering index is " + this.p);
                return;
            }
            return;
        }
        this.r.add(Integer.valueOf(iIndexOf));
        if (this.b == 2) {
            int iX = X();
            for (int i = 0; i < iX && i < this.h.size(); i++) {
                if (this.h.get(i) == null || !this.r.contains(Integer.valueOf(i))) {
                    return;
                }
            }
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y10.a("va", "Providing success based on index " + iIndexOf);
            }
            b((byte) 1);
            this.p = 0;
            c0();
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void d() throws JSONException {
        super.d();
        this.I = null;
    }

    public final void a(final C3214xa c3214xa, final Activity activity) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a((AbstractC2791h1) c3214xa, (Context) activity);
        } else {
            ((ExecutorC2853jc) AbstractC3184w6.e.getValue()).a.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.UC
                @Override // java.lang.Runnable
                public final void run() {
                    C3162va.a(this.f17879hKqkFVOX, c3214xa, activity);
                }
            });
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final synchronized void e(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        super.e(gestureDetectorOnGestureListenerC3222xi);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.PC
                @Override // java.lang.Runnable
                public final void run() {
                    C3162va.b(this.f17489hKqkFVOX);
                }
            });
        }
    }

    public final void f(AbstractC2791h1 abstractC2791h1) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y9.c("va", "handleAdScreenDismissed " + ((int) this.b));
        }
        if (this.b == 7) {
            int i = this.F - 1;
            this.F = i;
            if (i == 1) {
                c((byte) 6);
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                    c3239y10.d("va", "AdUnit " + this + " state - RENDERED");
                    return;
                }
                return;
            }
            return;
        }
        if (this.b == 6 || this.b == 8) {
            this.F--;
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                c3239y11.a("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + this.l);
            }
            if (abstractC2791h1 != null) {
                abstractC2791h1.a();
                return;
            }
            C3239y9 c3239y12 = this.i;
            if (c3239y12 != null) {
                c3239y12.c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    public static final void a(C3162va c3162va, AbstractC2791h1 abstractC2791h1, Context context) {
        c3162va.a(abstractC2791h1, context);
    }

    public static final void a(final C3162va c3162va, final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Context context) {
        final int iIndexOf = c3162va.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        CopyOnWriteArrayList copyOnWriteArrayList = c3162va.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(copyOnWriteArrayList, "list");
        if (iIndexOf < 0 || iIndexOf >= copyOnWriteArrayList.size()) {
            return;
        }
        short sB = c3162va.b(context);
        if (sB != 0) {
            c3162va.e(iIndexOf);
        }
        c3162va.b(iIndexOf, sB == 0);
        Handler handler = c3162va.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.VC
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C3162va.a(gestureDetectorOnGestureListenerC3222xi, c3162va, iIndexOf);
                }
            });
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.InterfaceC3204x0
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
            c3239y9.c("m1", "closeCurrentPodAd " + this);
        }
        if (this.s) {
            Integer num = (Integer) this.r.higher(Integer.valueOf(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi)));
            if (num != null) {
                a(num.intValue(), gestureDetectorOnGestureListenerC3222xi, activity);
            } else {
                b();
            }
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final synchronized void f(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        super.f(gestureDetectorOnGestureListenerC3222xi);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.SC
                @Override // java.lang.Runnable
                public final void run() {
                    C3162va.c(this.f17700hKqkFVOX);
                }
            });
        }
    }

    public final void a(AbstractC2791h1 abstractC2791h1, Context context) {
        String str = WjRk.uqAvhGb;
        if (abstractC2791h1 == null) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                c3239y9.b(str, "Listener was garbage collected. Unable to give callback");
            }
            a((short) 2151);
            return;
        }
        gwGPDjtfZ gwgpdjtfz = this.I;
        if (gwgpdjtfz != null) {
            gwgpdjtfz.invoke();
            return;
        }
        if (this.b == 8) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y10.b("va", "unload has been called on this ad. Dont show. ");
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            Xb.a((byte) 2, "va", "Failed to show Ad as creative has called unload() on the Ad");
            a((short) 2239);
            return;
        }
        if (this.b == 4) {
            e(abstractC2791h1);
            c((byte) 6);
            if (A()) {
                a((short) 2153);
                c((byte) 0);
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = j();
                if (gestureDetectorOnGestureListenerC3222xiJ != null) {
                    gestureDetectorOnGestureListenerC3222xiJ.b();
                    return;
                }
                return;
            }
            if (context == null) {
                context = o();
            }
            short sB = b(context);
            if (sB != 0) {
                a(sB);
                return;
            } else {
                abstractC2791h1.c();
                return;
            }
        }
        Xb.a((byte) 2, str, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y11.b("va", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
        Xb.a((byte) 1, "va", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        a((short) 2152);
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public final void b() {
        if (this.s) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", "Closing the ad as closeAll is called");
            }
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.OC
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C3162va.a(this.f17438hKqkFVOX);
                    }
                });
            }
        }
    }

    public static final void b(C3162va c3162va) {
        c3162va.f(c3162va.n());
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.InterfaceC3204x0
    public final boolean a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (this.s) {
            if (((Integer) this.r.higher(Integer.valueOf(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi)))) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.Lk
    public final void a(byte b) throws JSONException {
        if (b == 1) {
            if (this.s) {
                if (this.b == 2) {
                    C3239y9 c3239y9 = this.i;
                    if (c3239y9 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", NucPvexsjct.iJeaN);
                        c3239y9.b("va", "RenderView time out");
                    }
                    int iX = X();
                    int i = 0;
                    for (int i2 = 0; i2 < iX; i2++) {
                        if (!this.r.contains(Integer.valueOf(i2))) {
                            i = i2;
                            break;
                        }
                    }
                    a((GestureDetectorOnGestureListenerC3222xi) null, Integer.valueOf(i), 2);
                    i();
                    f();
                    b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2139);
                    return;
                }
                f();
                return;
            }
            super.a(b);
            return;
        }
        super.a(b);
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.InterfaceC3204x0
    public final void a(int i, final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, final Context context) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (!this.s) {
            C3239y9 c3239y9 = this.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                c3239y9.a("va", "Cannot show an pod ad as isPod is not set.");
                return;
            }
            return;
        }
        if (this.r.contains(Integer.valueOf(i)) && i > this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) && i < this.h.size() && this.h.get(i) != null && ((gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i)) == null || gestureDetectorOnGestureListenerC3222xi2.C0)) {
            if (context == null) {
                context = o();
            }
            super.a(i, gestureDetectorOnGestureListenerC3222xi, context);
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.NC
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3162va.a(this.f17385hKqkFVOX, gestureDetectorOnGestureListenerC3222xi, context);
                    }
                });
                return;
            }
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y10.a("va", "Cannot show an pod ad with invalid index passed");
        }
        b(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi), false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    public static final com.dev47apps.obsdroidcam.Ho a(C3162va c3162va, EnumC2822i6 enumC2822i6) {
        short s;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "it");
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
        c3162va.a(inMobiAdRequestStatus, true, s);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2920m1
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, short s, String str) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "failureErrorCode");
        super.a(gestureDetectorOnGestureListenerC3222xi, s, str);
        if (this.s) {
            int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
            if (iIndexOf < X()) {
                a(gestureDetectorOnGestureListenerC3222xi, (Integer) null, s == 2137 ? 1 : 3);
                f(s);
            }
            a(iIndexOf, true);
            return;
        }
        f(s);
    }

    public static final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, C3162va c3162va, int i) throws JSONException {
        gestureDetectorOnGestureListenerC3222xi.m();
        c3162va.a(i, false);
    }

    public static final void a(C3162va c3162va) throws JSONException {
        c3162va.e();
        C3239y9 c3239y9 = c3162va.i;
        if (c3239y9 != null) {
            c3239y9.c("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + c3162va.l);
        }
        if (c3162va.n() != null) {
            AbstractC2791h1 abstractC2791h1N = c3162va.n();
            if (abstractC2791h1N != null) {
                abstractC2791h1N.a();
                return;
            }
            return;
        }
        C3239y9 c3239y10 = c3162va.i;
        if (c3239y10 != null) {
            c3239y10.c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        }
    }

    @Override // com.inmobi.media.AbstractC2920m1, com.inmobi.media.AbstractC3274zi
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        super.a(gestureDetectorOnGestureListenerC3222xi, z);
        byte b = this.b;
        if (b == 4) {
            final short s = z ? (short) 2220 : (short) 2219;
            this.I = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.WC
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return C3162va.a(this.f18097hKqkFVOX, s);
                }
            };
            return;
        }
        if (b != 6) {
            if (b == 7) {
                short s2 = z ? (short) 2224 : (short) 2223;
                Xb.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
                C3239y9 c3239y9 = this.i;
                if (c3239y9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
                    c3239y9.b("va", "RenderProcess of the WebView has crashed. Please create another adUnit");
                }
                gestureDetectorOnGestureListenerC3222xi.a(z, s2);
                gestureDetectorOnGestureListenerC3222xi.x();
                f(n());
                return;
            }
            return;
        }
        short s3 = z ? (short) 2222 : (short) 2221;
        Xb.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y10.b("va", "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        gestureDetectorOnGestureListenerC3222xi.x();
        if (this.F == 0) {
            a(s3);
        } else {
            gestureDetectorOnGestureListenerC3222xi.a(z, s3);
            f(n());
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C3162va c3162va, short s) {
        Xb.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        C3239y9 c3239y9 = c3162va.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("va", "TAG");
            c3239y9.b("va", "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        c3162va.a(s);
        c3162va.I = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
