package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.CookieManager;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.flv.ME.GTuSOo;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.GestureDetectorOnGestureListenerC3222xi;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import com.inmobi.media.videoPlayer.model.HtmlOmidTracker;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class GestureDetectorOnGestureListenerC3222xi extends D2 implements C, K2, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, Wf, Eh {
    public static final C2705di g1 = new C2705di();
    public static final C2679ci h1 = new C2679ci();
    public static final String i1 = GestureDetectorOnGestureListenerC3222xi.class.getSimpleName();
    public static final M1 j1 = new M1(Boolean.FALSE, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.zD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return Boolean.valueOf(GestureDetectorOnGestureListenerC3222xi.y());
        }
    }, false, true);
    public String A;
    public final GestureDetector A0;
    public Jc B;
    public final Uk B0;
    public boolean C;
    public boolean C0;
    public JSONObject D;
    public boolean D0;
    public JSONObject E;
    public C2667c6 E0;
    public boolean F;
    public InterfaceC2615a6 F0;
    public boolean G;
    public String G0;
    public boolean H;
    public Vf H0;
    public boolean I;
    public M0 I0;
    public EnumC2814ho J;
    public final AtomicBoolean J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public U L0;
    public String M;
    public String M0;
    public final AtomicBoolean N;
    public boolean N0;
    public final Object O;
    public Wo O0;
    public final Object P;
    public boolean P0;
    public boolean Q;
    public Map Q0;
    public final boolean R;
    public final C2808hi R0;
    public View S;
    public final C3196wi S0;
    public WebChromeClient.CustomViewCallback T;
    public String T0;
    public int U;
    public final C2937mi U0;
    public boolean V;
    public final C2833ii V0;
    public boolean W;
    public final C2756fi W0;
    public boolean X0;
    public L4 Y0;
    public D8 Z0;
    public long a0;
    public boolean a1;
    public final byte b;
    public String b0;
    public C3170vi b1;
    public final Set c;
    public final AtomicBoolean c0;
    public S8 c1;
    public String d;
    public ViewTreeObserver.OnGlobalLayoutListener d0;
    public final C3041qi d1;
    public final boolean e;
    public Hi e0;
    public final C2653bi e1;
    public String f;
    public final InterfaceC1049p2 f0;
    public Uo f1;
    public volatile long g;
    public C3142ug g0;
    public final Bi h;
    public final InterfaceC1049p2 h0;
    public final InterfaceC3213x9 i;
    public String i0;
    public final Yi j;
    public Map j0;
    public final Jo k;
    public J2 k0;
    public final C2971o0 l;
    public C l0;
    public final AdConfig m;
    public boolean m0;
    public volatile boolean n;
    public InterfaceC3204x0 n0;
    public volatile boolean o;
    public AbstractC2762fo o0;
    public volatile boolean p;
    public final boolean p0;
    public InterfaceC3064rg q;
    public int q0;
    public byte r;
    public String r0;
    public final Fj s;
    public int[] s0;
    public final InterfaceC1049p2 t;
    public long t0;
    public WeakReference u;
    public int u0;
    public WeakReference v;
    public final C2782gi v0;
    public WeakReference w;
    public final C2885ki w0;
    public AbstractC3274zi x;
    public int x0;
    public final com.dev47apps.obsdroidcam.U8 y;
    public int y0;
    public volatile InterfaceC0912m0 z;
    public Bc z0;

    public /* synthetic */ GestureDetectorOnGestureListenerC3222xi(Context context, byte b, LinkedHashSet linkedHashSet, String str, String str2, long j, Bi bi, InterfaceC3213x9 interfaceC3213x9, Yi yi, Jo jo, C2971o0 c2971o0, AdConfig adConfig, int i) {
        this(context, b, (i & 4) != 0 ? null : linkedHashSet, (i & 8) != 0 ? null : str, (i & 16) == 0, (i & 32) != 0 ? "DEFAULT" : str2, (i & 64) != 0 ? -1L : j, (i & 128) != 0 ? null : bi, interfaceC3213x9, yi, jo, c2971o0, adConfig);
    }

    public static final TelemetryConfig.LandingPageConfig A() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        return ((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLpConfig();
    }

    public static final C3093sj c(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        return new C3093sj(gestureDetectorOnGestureListenerC3222xi.k, gestureDetectorOnGestureListenerC3222xi.i);
    }

    public static final com.dev47apps.obsdroidcam.Ho f() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = InMobiAdActivity.u;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.D();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    public static /* synthetic */ void getCloseAssetArea$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    private final TelemetryConfig.LandingPageConfig getLandingPageConfig() {
        return (TelemetryConfig.LandingPageConfig) this.h0.getValue();
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        return getAdConfig().getMraid();
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    private final Kk getScrollThrottler() {
        return (Kk) this.f0.getValue();
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    public static /* synthetic */ void getWindowInsetListener$annotations() {
    }

    public static final short m(String str) {
        com.dev47apps.obsdroidcam.N.m18273ixm(str);
        return Short.parseShort(str);
    }

    private final void setAdSize(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "setAdSize " + this);
        }
        T5 t5 = R5.a;
        this.q0 = (int) (R5.b() * Integer.parseInt(((String[]) new C0488cf("x").m19755RSAaYb(str, 0).toArray(new String[0]))[0]));
        this.t0 = ((int) (R5.b() * Integer.parseInt(((String[]) new C0488cf("x").m19755RSAaYb(str, 0).toArray(new String[0]))[1]))) * this.q0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    private final void setOmidViewableAd(Vk vk) {
        AbstractC2762fo abstractC2762fo;
        boolean z;
        AbstractC2762fo jf;
        if (this.a1) {
            D8 d8 = this.Z0;
            if (d8 != null) {
                AbstractC2762fo abstractC2762fo2 = this.o0;
                com.dev47apps.obsdroidcam.N.m18273ixm(abstractC2762fo2);
                String str = this.r0;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "adContainer");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2762fo2, "viewableAd");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vk, "trackerAttr");
                Context context = (Context) d8.h.get();
                if (context != null) {
                    d8.i = getAdConfig().getViewability().getOmidConfig().getOmidEnabled();
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = d8.d;
                    Context context2 = context;
                    Oe oe = new Oe(d8.d, d8.c);
                    HashMap map = vk.b;
                    Object obj = map.get("customReferenceData");
                    String str2 = obj instanceof String ? (String) obj : null;
                    Object obj2 = map.get("isolateVerificationScripts");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    Object obj3 = map.get("macros");
                    Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
                    List<HtmlOmidTracker> omidTrackers = d8.a.getOmidTrackers();
                    ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(omidTrackers, 10));
                    for (HtmlOmidTracker htmlOmidTracker : omidTrackers) {
                        arrayList.add(new Nf(htmlOmidTracker.getVendor(), htmlOmidTracker.getVerificationParams(), htmlOmidTracker.getUrl()));
                        map2 = map2;
                        context2 = context2;
                    }
                    Map map3 = map2;
                    Context context3 = context2;
                    Map mapM19188oBRSAaY = map3 == null ? com.dev47apps.obsdroidcam.V4.m19188oBRSAaY() : map3;
                    if (str2 == null) {
                        str2 = "";
                    }
                    Mf mf = new Mf(context3, this, abstractC2762fo2, interfaceC2206gwGPDjtfZsNJM, oe, new C3264z8(arrayList, mapM19188oBRSAaY, str2, str, com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(bool, Boolean.TRUE)), d8.c);
                    d8.p = mf;
                    jf = mf;
                }
            }
            abstractC2762fo = null;
            jf = abstractC2762fo;
        } else {
            abstractC2762fo = null;
            Object obj4 = vk.b.get("omidAdSession");
            InterfaceC2765g1 interfaceC2765g1 = obj4 instanceof InterfaceC2765g1 ? (InterfaceC2765g1) obj4 : null;
            if (vk.b.containsKey("deferred")) {
                Object obj5 = vk.b.get("deferred");
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj5).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            Object obj6 = vk.b.get("customReferenceData");
            String str3 = obj6 instanceof String ? (String) obj6 : null;
            if (z && interfaceC2765g1 != null) {
                String str4 = this.r0;
                Sf sf = Rf.a;
                sf.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "webView");
                AdSessionContext adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(sf.b, this, str4, str3);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(adSessionContextCreateHtmlAdSessionContext, "createHtmlAdSessionContext(...)");
                C3219xf c3219xf = (C3219xf) interfaceC2765g1;
                if (adSessionContextCreateHtmlAdSessionContext != null) {
                    c3219xf.c = adSessionContextCreateHtmlAdSessionContext;
                }
            }
            if (interfaceC2765g1 != null) {
                AbstractC2762fo abstractC2762fo3 = this.o0;
                com.dev47apps.obsdroidcam.N.m18273ixm(abstractC2762fo3);
                jf = new Jf(this, abstractC2762fo3, interfaceC2765g1, this.i);
            } else {
                jf = abstractC2762fo;
            }
        }
        if (jf != null) {
            this.o0 = jf;
            return;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str5 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
            ((C3239y9) interfaceC3213x9).b(str5, this.a1 ? "Failed to create OMID tracked hybrid video ad." : "Did not find a OMID ad session; the IAB decorator will not be applied.");
        }
    }

    public static final boolean y() {
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18273ixm(context);
        Qa qaA = Pa.a(context, "default");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("enableImraidLogs", "key");
        return qaA.a.getBoolean("enableImraidLogs", false);
    }

    public final void B() {
        Activity activity;
        if (getPlacementType() == 0) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(i1, "TAG");
            toString();
            if (((Activity) this.v.get()) == null) {
                int upperBoundForActivityContext = getAdConfig().getRendering().getUpperBoundForActivityContext();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "<this>");
                int i = 0;
                View view = this;
                loop0: while (true) {
                    activity = null;
                    if (view == null || i >= upperBoundForActivityContext) {
                        break;
                    }
                    Context context = view.getContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    while (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                            break loop0;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    Object parent = view.getParent();
                    view = (parent == null || !(parent instanceof View)) ? null : (View) parent;
                    i++;
                }
                if (activity != null) {
                    this.v = new WeakReference(activity);
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
    }

    public void C() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onImpressionFired " + this);
        }
        F();
        D8 d8 = this.Z0;
        if (d8 != null) {
            HtmlVideoPlayerConfig htmlVideoPlayerConfig = d8.j;
            Mf mf = d8.p;
            if (mf != null) {
                boolean skippable = htmlVideoPlayerConfig.getSkippable();
                float skipOffset = htmlVideoPlayerConfig.getSkipOffset();
                boolean autoplay = htmlVideoPlayerConfig.getAutoplay();
                if (skippable) {
                    Oe oe = mf.e;
                    if (oe != null) {
                        oe.a(skipOffset, autoplay);
                    }
                } else {
                    Oe oe2 = mf.e;
                    if (oe2 != null) {
                        oe2.a(autoplay);
                    }
                }
                Oe oe3 = mf.e;
                if (oe3 != null) {
                    if (oe3.e == null) {
                        InterfaceC3213x9 interfaceC3213x10 = oe3.b;
                        if (interfaceC3213x10 != null) {
                            ((C3239y9) interfaceC3213x10).a(AbstractC2739f1.f, "Failed to registerImpression: AdEvent is null");
                        }
                    } else {
                        InterfaceC3213x9 interfaceC3213x11 = oe3.b;
                        if (interfaceC3213x11 != null) {
                            ((C3239y9) interfaceC3213x11).a(AbstractC2739f1.f, "registerImpression");
                        }
                        X4.a(oe3.a, new C2610a1(oe3, null));
                    }
                }
            }
        }
        getListener().a(getTelemetryOnAdImpression());
    }

    public final void D() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onUserLandingCompleted " + this);
        }
        h("window.imraid.broadcastEvent('onUserLandingCompleted');");
    }

    public final void E() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "processUnload " + this);
        }
        if (this.N.get()) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).b(str2, "unload called on destroyed view");
                return;
            }
            return;
        }
        if (!z()) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).b(str3, "mraid 3.0 is not enabled");
                return;
            }
            return;
        }
        if (this.D0) {
            InterfaceC3213x9 interfaceC3213x12 = this.i;
            if (interfaceC3213x12 != null) {
                String str4 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                ((C3239y9) interfaceC3213x12).b(str4, "unload called on failed view");
                return;
            }
            return;
        }
        if (this.P0) {
            return;
        }
        this.P0 = true;
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.AD
            @Override // java.lang.Runnable
            public final void run() {
                GestureDetectorOnGestureListenerC3222xi.a(this.f16488hKqkFVOX);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    public final void F() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "recordContextualData " + this);
        }
        L4 l4 = this.Y0;
        if (l4 != null) {
            l4.a();
        }
    }

    public final void G() {
        String str;
        C3178w0 c3178w0;
        String str2;
        String str3;
        String str4;
        C3178w0 c3178w1;
        String str5;
        C3049r1 c3049r1;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str6 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "TAG");
            ((C3239y9) interfaceC3213x9).a(str6, "sendTelemetryEventForNetworkLoad " + this);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            linkedHashMap.put("creativeId", creativeId);
        }
        String impressionId = getImpressionId();
        if (impressionId != null) {
            linkedHashMap.put("impressionId", impressionId);
        }
        linkedHashMap.put("errorCode", Short.valueOf(this.C0 ? (short) 2212 : (short) 2211));
        Bi bi = this.h;
        if (bi != null && (c3049r1 = bi.j) != null) {
            linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - c3049r1.a.c));
        }
        Bi bi2 = this.h;
        if (bi2 != null && (c3178w1 = bi2.a) != null && (str5 = c3178w1.f) != null) {
            linkedHashMap.put("plType", str5);
        }
        Bi bi3 = this.h;
        if (bi3 != null && (str4 = bi3.f) != null) {
            linkedHashMap.put("creativeType", str4);
        }
        Bi bi4 = this.h;
        if (bi4 != null && (str3 = bi4.b) != null) {
            linkedHashMap.put("markupType", str3);
        }
        Bi bi5 = this.h;
        if (bi5 != null && (c3178w0 = bi5.a) != null && (str2 = c3178w0.e) != null) {
            linkedHashMap.put("adType", str2);
        }
        Bi bi6 = this.h;
        if (bi6 != null && (str = bi6.d) != null) {
            linkedHashMap.put("metadataBlob", str);
        }
        Bi bi7 = this.h;
        if (bi7 != null) {
            linkedHashMap.put("isRewarded", Boolean.valueOf(bi7.h));
        }
        a("NetworkLoadLimitExceeded", (HashMap) linkedHashMap);
    }

    public final void H() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setCurrentPosition " + this);
        }
        this.E = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            JSONObject jSONObject = this.E;
            if (jSONObject != null) {
                jSONObject.put("x", N3.b(iArr[0] / R5.b()));
            }
            JSONObject jSONObject2 = this.E;
            if (jSONObject2 != null) {
                jSONObject2.put("y", N3.b(iArr[1] / R5.b()));
            }
            int iB = N3.b(getWidth() / R5.b());
            int iB2 = N3.b(getHeight() / R5.b());
            JSONObject jSONObject3 = this.E;
            if (jSONObject3 != null) {
                jSONObject3.put("width", iB);
            }
            JSONObject jSONObject4 = this.E;
            if (jSONObject4 != null) {
                jSONObject4.put("height", iB2);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.P) {
            this.G = false;
            this.P.notifyAll();
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }

    public final void I() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setDefaultPosition " + this);
        }
        int[] iArr = new int[2];
        this.D = new JSONObject();
        if (this.w == null) {
            ViewParent parent = getParent();
            this.w = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        WeakReference weakReference = this.w;
        if ((weakReference != null ? (ViewGroup) weakReference.get() : null) != null) {
            WeakReference weakReference2 = this.w;
            if (weakReference2 != null && (viewGroup3 = (ViewGroup) weakReference2.get()) != null) {
                viewGroup3.getLocationOnScreen(iArr);
            }
            try {
                JSONObject jSONObject = this.D;
                if (jSONObject != null) {
                    jSONObject.put("x", N3.b(iArr[0] / R5.b()));
                }
                JSONObject jSONObject2 = this.D;
                if (jSONObject2 != null) {
                    jSONObject2.put("y", N3.b(iArr[1] / R5.b()));
                }
                WeakReference weakReference3 = this.w;
                int iB = N3.b(((weakReference3 == null || (viewGroup2 = (ViewGroup) weakReference3.get()) == null) ? 0 : viewGroup2.getWidth()) / R5.b());
                WeakReference weakReference4 = this.w;
                int iB2 = N3.b(((weakReference4 == null || (viewGroup = (ViewGroup) weakReference4.get()) == null) ? 0 : viewGroup.getHeight()) / R5.b());
                JSONObject jSONObject3 = this.D;
                if (jSONObject3 != null) {
                    jSONObject3.put("width", iB);
                }
                JSONObject jSONObject4 = this.D;
                if (jSONObject4 != null) {
                    jSONObject4.put("height", iB2);
                }
            } catch (JSONException unused) {
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            try {
                JSONObject jSONObject5 = this.D;
                if (jSONObject5 != null) {
                    jSONObject5.put("x", 0);
                }
                JSONObject jSONObject6 = this.D;
                if (jSONObject6 != null) {
                    jSONObject6.put("y", 0);
                }
                JSONObject jSONObject7 = this.D;
                if (jSONObject7 != null) {
                    jSONObject7.put("width", 0);
                }
                JSONObject jSONObject8 = this.D;
                if (jSONObject8 != null) {
                    jSONObject8.put("height", 0);
                }
            } catch (JSONException unused2) {
                com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        synchronized (this.O) {
            this.F = false;
            this.O.notifyAll();
            com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }

    public final void J() {
        int webImpressionMinPercentageViewed;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setFallbackImpressionMinPercentageViewed " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", this.G0)) {
            webImpressionMinPercentageViewed = getAdConfig().getViewability().getVideoImpressionMinPercentageViewed();
        } else {
            webImpressionMinPercentageViewed = (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", this.G0) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", getAdType())) ? getAdConfig().getViewability().getAudioImpressionMinPercentageViewed() : getAdConfig().getViewability().getWebImpressionMinPercentageViewed();
        }
        this.y0 = webImpressionMinPercentageViewed;
    }

    public final void K() {
        int webImpressionMinTimeViewed;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", this.G0)) {
            webImpressionMinTimeViewed = getAdConfig().getViewability().getVideoImpressionMinTimeViewed();
        } else {
            webImpressionMinTimeViewed = (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", this.G0) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", getAdType())) ? getAdConfig().getViewability().getAudioImpressionMinTimeViewed() : getAdConfig().getViewability().getWebImpressionMinTimeViewed();
        }
        this.x0 = webImpressionMinTimeViewed;
    }

    public final void L() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setFallbackImpressionParams " + this);
        }
        K();
        J();
        M();
    }

    public final void N() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setImpressionParams " + this);
        }
        if (this.c == null) {
            L();
            return;
        }
        try {
            L();
            for (Vk vk : this.c) {
                if (vk.a == 2) {
                    if (vk.b.containsKey("type")) {
                        Object obj = vk.b.get("type");
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlin.Int");
                        this.r = (byte) ((Integer) obj).intValue();
                    } else {
                        M();
                    }
                    if (vk.b.containsKey("time")) {
                        Object obj2 = vk.b.get("time");
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj2, "null cannot be cast to non-null type kotlin.Int");
                        this.x0 = ((Integer) obj2).intValue();
                    } else {
                        K();
                    }
                    if (vk.b.containsKey("view")) {
                        Object obj3 = vk.b.get("view");
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj3, "null cannot be cast to non-null type kotlin.Int");
                        this.y0 = ((Integer) obj3).intValue();
                    } else {
                        J();
                    }
                    if (this.r == 2) {
                        if (vk.b.containsKey("pixel")) {
                            Object obj4 = vk.b.get("pixel");
                            com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj4, "null cannot be cast to non-null type kotlin.Int");
                            this.u0 = ((Integer) obj4).intValue();
                        } else {
                            M();
                        }
                        if (vk.b.containsKey("frame")) {
                            Object obj5 = vk.b.get("frame");
                            this.s0 = obj5 instanceof int[] ? (int[]) obj5 : null;
                        } else {
                            M();
                        }
                    }
                }
            }
        } catch (JSONException unused) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).b(str2, "Exception in parsing the impressionType and pixel frame");
            }
            L();
        } catch (Exception unused2) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).b(str3, "SDK encountered an unexpected error in parsing impression parameters");
            }
            L();
        }
    }

    public final void O() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setIsViewHardwareAccelerated " + this);
        }
        this.C = isHardwareAccelerated();
    }

    public final void P() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "skipFromInterActive " + this);
        }
        L4 l4 = this.Y0;
        if (l4 != null) {
            l4.h();
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "skipFromInterActive");
        }
    }

    public final void Q() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "startTrackingAudioVolume " + this);
        }
        if (!z() || this.e) {
            return;
        }
        C3022q c3022q = C3022q.a;
        C2782gi c2782gi = this.v0;
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2782gi, "listener");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(C3022q.g, null, null, new C2892l(interfaceC3213x10, c2782gi, null), 3, null);
    }

    public final void R() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        Set linkedHashSet;
        Set<View> setKeySet;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "startTrackingExposure " + this);
        }
        if (!z() || this.e) {
            gestureDetectorOnGestureListenerC3222xi = this;
            InterfaceC3213x9 interfaceC3213x10 = gestureDetectorOnGestureListenerC3222xi.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).b(str2, "exposureTracker is already initialized");
            }
        } else {
            Map<View, FriendlyObstructionPurpose> friendlyViews = getFriendlyViews();
            if (friendlyViews == null || (setKeySet = friendlyViews.keySet()) == null || (linkedHashSet = AbstractC2183aYbLdHgw.m25147x30d4d93a(setKeySet)) == null) {
                linkedHashSet = new LinkedHashSet();
            }
            gestureDetectorOnGestureListenerC3222xi = this;
            gestureDetectorOnGestureListenerC3222xi.L0 = new U(gestureDetectorOnGestureListenerC3222xi, linkedHashSet, getAdConfig().getMraid3().getExposureChangeInterval(), this.w0, this.i);
        }
        U u = gestureDetectorOnGestureListenerC3222xi.L0;
        if (u != null) {
            u.a();
        }
    }

    public final void S() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "stopTrackingAudioVolume " + this);
        }
        C3022q c3022q = C3022q.a;
        C2782gi c2782gi = this.v0;
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2782gi, "listener");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(C3022q.g, null, null, new C2944n(interfaceC3213x10, c2782gi, null), 3, null);
    }

    public final void T() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "stopTrackingExposure " + this);
        }
        U u = this.L0;
        if (u != null) {
            u.b();
        }
    }

    public final void U() {
        new G3(this, !this.H, !this.K, this.i).a(this.f1);
    }

    public final long V() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "timeSincePodShow " + this);
        }
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        if (interfaceC3204x0 != null) {
            return ((AbstractC2920m1) interfaceC3204x0).U();
        }
        return 0L;
    }

    public final void W() {
        getListener().e(this);
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "ad dismissed");
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a();
        }
        M0 m0 = this.I0;
        if (m0 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
            m0 = null;
        }
        if (m0.d.get()) {
            m0.a("session end is already triggered");
            return;
        }
        if (!m0.a.getEnabled()) {
            m0.a("config kill switch - false. ad quality will skip");
        } else if (m0.g == null) {
            m0.a("setup not done. ignore trigger");
        } else {
            m0.d.set(true);
            m0.a(false);
        }
    }

    public final void Y() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "updateActivitiesOrientationProperties " + this);
        }
        Activity activity = (Activity) this.u.get();
        if (activity == null || !(activity instanceof InMobiAdActivity)) {
            return;
        }
        Vf vf = this.H0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vf, "orientationProperties");
        X8 x8 = ((InMobiAdActivity) activity).a;
        if (x8 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("orientationHandler");
            x8 = null;
        }
        x8.a(vf);
    }

    public final void a(Bc bc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bc, "movementGestureDetector");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(2)) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Pan gesture is disabled from config");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            JSONArray jSONArray = bc.j;
            Integer numValueOf = jSONArray != null ? Integer.valueOf(jSONArray.length()) : null;
            ((C3239y9) interfaceC3213x10).a(str2, com.dev47apps.obsdroidcam.Fk.m17468fZsNJMl("onPanDetected\n " + numValueOf + " \n " + bc.j));
        }
        h("window.imraidview.onGestureDetected('2', '" + bc.j + "');");
    }

    public final void b(Bc bc, MotionEvent motionEvent, MotionEvent motionEvent2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bc, "rotationDetector");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "initialEvent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent2, "endEvent");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(3)) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Rotation gesture is disabled from config");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, com.dev47apps.obsdroidcam.Fk.m17468fZsNJMl(" Rotation detected " + bc.i + " \n " + motionEvent + " \n " + motionEvent2));
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent.getX())), Integer.valueOf(N3.c(motionEvent.getY())))));
        jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent.getX(1))), Integer.valueOf(N3.c(motionEvent.getY(1))))));
        jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent2.getX())), Integer.valueOf(N3.c(motionEvent2.getY())))));
        jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent2.getX(1))), Integer.valueOf(N3.c(motionEvent2.getY(1))))));
        h("window.imraidview.onGestureDetected('3', '" + jSONArray + "');");
    }

    public final void d(boolean z) {
        EnumC2814ho enumC2814ho = z ? EnumC2814ho.VISIBLE : EnumC2814ho.HIDDEN;
        if (this.J != enumC2814ho) {
            if (!this.Q) {
                this.J = enumC2814ho;
                if (z) {
                    getListener().i(this);
                }
                c(z);
                M0 m0 = this.I0;
                if (m0 != null) {
                    EnumC2814ho enumC2814ho2 = this.J;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2814ho2, "adViewableStatus");
                    m0.h = enumC2814ho2;
                }
                p();
            }
            D8 d8 = this.Z0;
            if (d8 == null || d8.g.get() || !D8.a(d8, new A8[]{A8.LOADED, A8.PLAYING, A8.f}, null, null, null, 14) || d8.l == z) {
                return;
            }
            d8.l = z;
            if (!z) {
                if (!d8.g.get() && d8.k.p.isPlaying()) {
                    d8.k.f();
                    V7 v7 = d8.k;
                    Jg jg = Jg.STATE_PAUSED;
                    v7.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jg, "state");
                    v7.t = jg;
                    return;
                }
                return;
            }
            if (d8.g.get()) {
                return;
            }
            V7 v8 = d8.k;
            if (v8.t == Jg.STATE_PAUSED) {
                v8.e();
                V7 v9 = d8.k;
                Jg jg2 = Jg.STATE_PLAYING;
                v9.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jg2, "state");
                v9.t = jg2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "event");
        if (Float.isNaN(motionEvent.getX()) || Float.isNaN(motionEvent.getY())) {
            if (!this.K0) {
                InterfaceC3213x9 interfaceC3213x9 = this.i;
                if (interfaceC3213x9 != null) {
                    String str = i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                    ((C3239y9) interfaceC3213x9).b(str, "dispatchTouchEvent Invalid Coordinates " + motionEvent);
                }
                this.K0 = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "dispatchTouchEvent " + this);
        }
        this.B0.a(motionEvent);
        if (getAdConfig().getRendering().getUseDispatchTouchEvent()) {
            a(motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        int audioNetworkLoadsLimit;
        WebViewClient webViewClient;
        if (this.e) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "view is in-app browser. Using EmbeddedBrowserViewClient.");
            }
            C2667c6 c2667c6 = new C2667c6("IN_CUSTOM_BROWSER", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.BD
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return GestureDetectorOnGestureListenerC3222xi.f();
                }
            }, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.CD
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return GestureDetectorOnGestureListenerC3222xi.a((JSONObject) obj);
                }
            }, new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.DD
                @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
                public final Object invoke(Object obj, Object obj2) {
                    return GestureDetectorOnGestureListenerC3222xi.a((String) obj, (Map) obj2);
                }
            }, this.i, this.c1, getAdConfig().getCustomBrowser().getInt().getLoadCompletionDeBounce());
            this.E0 = c2667c6;
            webViewClient = c2667c6;
        } else {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, "view is ad. Using RenderViewClient");
            }
            C3248yi c3248yi = new C3248yi(this.e0, this.i, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ED
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return GestureDetectorOnGestureListenerC3222xi.a(this.f16768hKqkFVOX, ((Boolean) obj).booleanValue());
                }
            });
            String adType = getAdType();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adType, "banner")) {
                audioNetworkLoadsLimit = getAdConfig().getRendering().getBannerNetworkLoadsLimit();
            } else {
                audioNetworkLoadsLimit = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adType, "audio") ? getAdConfig().getRendering().getAudioNetworkLoadsLimit() : getAdConfig().getRendering().getOtherNetworkLoadsLimit();
            }
            c3248yi.b = audioNetworkLoadsLimit;
            webViewClient = c3248yi;
        }
        setWebViewClient(webViewClient);
    }

    public final void g() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(i1, "TAG");
        toString();
        InterfaceC0912m0 interfaceC0912m0 = this.z;
        if (interfaceC0912m0 != null) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
        }
        this.z = null;
    }

    public AdConfig getAdConfig() {
        return this.m;
    }

    public final C2971o0 getAdMetaData() {
        return this.l;
    }

    public final InterfaceC3204x0 getAdPodHandler() {
        return this.n0;
    }

    public final M0 getAdQualityManager() {
        M0 m0 = this.I0;
        if (m0 != null) {
            return m0;
        }
        com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
        return null;
    }

    public String getAdType() {
        return this.i0;
    }

    public final boolean getAllowAutoRedirection() {
        return this.m0;
    }

    public final int getArea() {
        return getHeight() * getWidth();
    }

    public final WeakReference<Activity> getBannerHolderActivity() {
        return this.v;
    }

    public final String getBeaconUrl() {
        return this.M0;
    }

    public final Uo getCloseAssetArea() {
        return this.f1;
    }

    public final long getConfiguredArea() {
        return this.t0;
    }

    public Context getContainerContext() {
        Activity activity = (Activity) this.u.get();
        if (activity != null) {
            return activity;
        }
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        return context;
    }

    public final String getContentURL() {
        return this.r0;
    }

    public final L4 getContextualDataHandler() {
        return this.Y0;
    }

    public final String getCreativeID() {
        String creativeId = getCreativeId();
        return creativeId == null ? "" : creativeId;
    }

    public String getCreativeId() {
        return this.b0;
    }

    public final String getCurrentPosition() {
        String string;
        JSONObject jSONObject = this.E;
        return (jSONObject == null || (string = jSONObject.toString()) == null) ? "" : string;
    }

    public final Object getCurrentPositionMonitor() {
        return this.P;
    }

    public final int getCurrentRenderingPodAdIndex() {
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        if (interfaceC3204x0 != null) {
            return ((AbstractC2920m1) interfaceC3204x0).l(this);
        }
        return 0;
    }

    public Object getDataModel() {
        return null;
    }

    public final String getDefaultPosition() {
        String string;
        JSONObject jSONObject = this.D;
        return (jSONObject == null || (string = jSONObject.toString()) == null) ? "" : string;
    }

    public final Object getDefaultPositionMonitor() {
        return this.O;
    }

    public final InterfaceC2615a6 getEmbeddedBrowserJsCallbacks() {
        return this.F0;
    }

    public final U getExposureTracker() {
        return this.L0;
    }

    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.j0;
    }

    public final Activity getFullScreenActivity() {
        return (Activity) this.u.get();
    }

    public B getFullScreenEventsListener() {
        return this.d1;
    }

    public String getImpressionId() {
        return this.d;
    }

    public final byte getImpressionType() {
        return this.r;
    }

    public final S8 getInAppActivityBrowserClientListener() {
        return this.c1;
    }

    public final String getLandingScheme() {
        return this.f;
    }

    public final AbstractC3274zi getListener() {
        AbstractC3274zi abstractC3274zi = this.x;
        if (abstractC3274zi != null) {
            return abstractC3274zi;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "listener getter " + this);
        }
        C2679ci c2679ci = h1;
        this.x = c2679ci;
        return c2679ci;
    }

    public final String getMCreativeType() {
        return this.G0;
    }

    public final int getMImpressionMinPercentageViewed() {
        return this.y0;
    }

    public final int getMImpressionMinTimeViewed() {
        return this.x0;
    }

    public final AbstractC2762fo getMViewableAd() {
        return this.o0;
    }

    public String getMarkupType() {
        return this.T0;
    }

    public final String getMarkupTypeAdUnit() {
        return this.T0;
    }

    public final Jc getMediaProcessor() {
        return this.B;
    }

    public final int getMinimumPixelsPainted() {
        return this.u0;
    }

    public final Vf getOrientationProperties() {
        return this.H0;
    }

    public final long getPlacementId() {
        return this.a0;
    }

    public byte getPlacementType() {
        return this.b;
    }

    public final HtmlVideoPlaybackState getPlaybackState() {
        D8 d8 = this.Z0;
        if (d8 == null) {
            return null;
        }
        if (d8.g.get()) {
            return new HtmlVideoPlaybackState();
        }
        if (d8.q.get() == A8.INIT) {
            EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
            d8.a("getVideoPlayerState", "Playback state requested before load", (String) null);
        }
        return d8.k.a();
    }

    public C getReferenceContainer() {
        return this.l0;
    }

    public final Hi getRenderViewTelemetry() {
        return this.e0;
    }

    public final JSONArray getRenderableAdIndexes() {
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        return interfaceC3204x0 != null ? ((AbstractC2920m1) interfaceC3204x0).w() : new JSONArray();
    }

    public final AdConfig.RenderingConfig getRenderingConfig() {
        return getAdConfig().getRendering();
    }

    public final Yi getRoute() {
        return this.j;
    }

    public final JSONObject getSafeArea() {
        Wo wo = this.O0;
        if (wo != null) {
            Integer numF = R5.f();
            Vo vo = (numF == null && (numF = R5.g) == null) ? null : (Vo) wo.d.get(numF);
            if (vo != null) {
                return vo.a();
            }
        }
        return null;
    }

    public final boolean getShouldFireLandingPageBeacons() {
        return this.N0;
    }

    public final long getShowTimeStamp() {
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        if (interfaceC3204x0 != null) {
            return ((AbstractC2920m1) interfaceC3204x0).x();
        }
        return 0L;
    }

    public final C3093sj getSiblingWebviewManager() {
        return (C3093sj) this.t.getValue();
    }

    public Map<String, C3075s1> getTelemetryManagerMap() {
        return this.Q0;
    }

    public Fk getTelemetryOnAdImpression() {
        Map<String, C3075s1> telemetryManagerMap = getTelemetryManagerMap();
        return new Fk(telemetryManagerMap != null ? telemetryManagerMap.get("AdImpressionSuccessful") : null, this.G0, getCreativeId(), getImpressionId(), getMarkupType());
    }

    public final boolean getUnloaded() {
        return this.P0;
    }

    public final InterfaceC2917lo getVISIBILITY_CHANGE_LISTENER() {
        return this.W0;
    }

    public View getVideoContainerView() {
        return null;
    }

    public final String getViewState() {
        return this.A;
    }

    @Override // com.inmobi.media.Eh
    public long getViewTouchTimestamp() {
        return this.g;
    }

    public AbstractC2762fo getViewableAd() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "viewableAd getter " + this);
        }
        if (this.o0 == null) {
            this.o0 = new N9(this, new C2788go(this), new C3237y7(this.r, this.G0, this.x0, this.y0, getVisibilityTrackingMinPercentage(), this.i), this.i);
            Set<Vk> set = this.c;
            if (set != null) {
                for (Vk vk : set) {
                    try {
                        if (vk.a == 3) {
                            setOmidViewableAd(vk);
                        }
                        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    } catch (Exception e) {
                        InterfaceC3213x9 interfaceC3213x10 = this.i;
                        if (interfaceC3213x10 != null) {
                            String str2 = i1;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                            ((C3239y9) interfaceC3213x10).b(str2, "Exception occurred while creating the HTML viewable ad : " + e.getMessage());
                            com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    }
                }
            }
        }
        AbstractC2762fo abstractC2762fo = this.o0;
        com.dev47apps.obsdroidcam.N.m18273ixm(abstractC2762fo);
        return abstractC2762fo;
    }

    public final int[] getViewableFrameArray() {
        return this.s0;
    }

    public final int getVisibilityTrackingMinPercentage() {
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", getAdType()) ? getAdConfig().getViewability().getAudioImpressionMinPercentageViewed() : getAdConfig().getViewability().getWebImpressionMinPercentageViewed();
    }

    public final Jo getWebViewFactory() {
        return this.k;
    }

    public final To getWindowInsetListener() {
        return this.S0;
    }

    public final Fj getWvStateMachine() {
        return this.s;
    }

    public final void h(final String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "js");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "injectJavaScript " + this + " - " + str);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "value");
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.FD
            @Override // java.lang.Runnable
            public final void run() {
                GestureDetectorOnGestureListenerC3222xi.d(this.f16858hKqkFVOX, str);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.postAtFrontOfQueue(runnable);
    }

    public final void i(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, AppLovinEventTypes.USER_VIEWED_CONTENT);
        Hi hi = this.e0;
        if (hi != null) {
            hi.b();
        }
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "loadDataInWebView " + this);
        }
        this.Q = false;
        if (this.N.get()) {
            return;
        }
        loadDataWithBaseURL("", str, "text/html", "UTF-8", null);
    }

    public final void j() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "deferredDestroy " + this);
        }
        super.destroy();
    }

    public final void k() throws JSONException {
        if (this.N.get()) {
            return;
        }
        if (!this.I) {
            this.I = true;
            return;
        }
        g();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.d0;
        if (onGlobalLayoutListener != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            this.d0 = null;
        }
        this.N.set(true);
        this.k.a(this.j.b);
        Wo wo = this.O0;
        if (wo != null) {
            wo.a();
        }
        L4 l4 = this.Y0;
        if (l4 != null) {
            l4.b();
        }
        this.Q = true;
        this.U = -1;
        D8 d8 = this.Z0;
        if (d8 != null) {
            InterfaceC3213x9 interfaceC3213x9 = d8.c;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(GTuSOo.OUVuXWQUOQ, "destroy");
            }
            d8.a();
            Mf mf = d8.p;
            if (mf != null) {
                InterfaceC3213x9 interfaceC3213x10 = mf.g;
                if (interfaceC3213x10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
                    ((C3239y9) interfaceC3213x10).c("Mf", "stopOmidSession");
                }
                Oe oe = mf.e;
                if (oe != null) {
                    if (oe.c == null) {
                        InterfaceC3213x9 interfaceC3213x11 = oe.b;
                        if (interfaceC3213x11 != null) {
                            ((C3239y9) interfaceC3213x11).a(AbstractC2739f1.f, "Failed to stopAdSession. adSession is null");
                        }
                    } else {
                        InterfaceC3213x9 interfaceC3213x12 = oe.b;
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(AbstractC2739f1.f, "stopAdSession");
                        }
                        AdSession adSession = oe.c;
                        if (adSession != null) {
                            adSession.finish();
                        }
                        oe.c = null;
                    }
                }
            }
            d8.p = null;
            N3.a(d8.d);
        }
        this.Z0 = null;
        removeJavascriptInterface("sdkController");
        Jc jc = this.B;
        if (jc != null) {
            C2957nc c2957nc = jc.d;
            if (c2957nc != null) {
                c2957nc.a();
            }
            jc.d = null;
            C2957nc c2957nc2 = jc.e;
            if (c2957nc2 != null) {
                c2957nc2.a();
            }
            jc.e = null;
            C2957nc c2957nc3 = jc.f;
            if (c2957nc3 != null) {
                c2957nc3.a();
            }
            jc.f = null;
        }
        this.u.clear();
        this.v.clear();
        WeakReference weakReference = this.w;
        if (weakReference != null) {
            weakReference.clear();
        }
        AbstractC2762fo abstractC2762fo = this.o0;
        if (abstractC2762fo != null) {
            abstractC2762fo.d();
        }
        AbstractC2762fo abstractC2762fo2 = this.o0;
        if (abstractC2762fo2 != null) {
            abstractC2762fo2.a();
        }
        C3142ug c3142ug = this.g0;
        if (c3142ug != null) {
            N8 n8 = C2883kg.b;
            if (n8 != null) {
                String str = c3142ug.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
                n8.b.remove(str);
                Iterator it = n8.b.entrySet().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next, "next(...)");
                    if (((WeakReference) ((Map.Entry) next).getValue()).get() == null) {
                        it.remove();
                    }
                }
            }
            C3209x5 c3209x5 = C2883kg.c;
            if (c3209x5 != null) {
                String str2 = c3142ug.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "id");
                c3209x5.b.remove(str2);
                Iterator it2 = c3209x5.b.entrySet().iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next2, "next(...)");
                    if (((WeakReference) ((Map.Entry) next2).getValue()).get() == null) {
                        it2.remove();
                    }
                }
            }
            c3142ug.d.set(true);
        }
        this.g0 = null;
        T();
        S();
        Map<View, FriendlyObstructionPurpose> friendlyViews = getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.clear();
        }
        setFriendlyViews(null);
        this.F0 = null;
        this.x = null;
        this.l0 = null;
        this.n0 = null;
        this.C0 = false;
        this.c1 = null;
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new C2859ji(viewGroup, this, null), 3, null);
        }
    }

    public final void l(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "registerBackButtonPressedEventListener " + this);
        }
        this.M = str;
    }

    public void n() {
        InterfaceC3204x0 interfaceC3204x0;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "dismissCurrentViewContainer " + this);
        }
        Jc jc = this.B;
        if (jc != null) {
            C3138uc c3138uc = jc.c;
            if (c3138uc != null) {
                c3138uc.b();
            }
            jc.c = null;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Default", this.A)) {
            setAndUpdateViewState("Hidden");
            ViewParent parent = getParent();
            boolean z = parent instanceof ViewGroup;
            if (z) {
                this.k.b(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.yD
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj) {
                        return GestureDetectorOnGestureListenerC3222xi.c((com.inmobi.media.Fi) obj);
                    }
                });
            }
            if (1 == this.b) {
                o();
            } else if (z) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        if (this.J != EnumC2814ho.VISIBLE || (interfaceC3204x0 = this.n0) == null) {
            return;
        }
        interfaceC3204x0.a(this, getFullScreenActivity());
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Xh xh;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onAttachedToWindow " + this);
        }
        super.onAttachedToWindow();
        if (!this.e) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.j.b, "default")) {
                getListener().d(this);
            }
            if (getAdConfig().getRendering().getEnableActivityContextOnBannerAttach()) {
                B();
            }
        }
        Jc jc = this.B;
        if (jc != null) {
            C2957nc c2957nc = jc.d;
            if (c2957nc != null) {
                c2957nc.b();
            }
            C2957nc c2957nc2 = jc.e;
            if (c2957nc2 != null) {
                c2957nc2.b();
            }
            C2957nc c2957nc3 = jc.f;
            if (c2957nc3 != null) {
                c2957nc3.b();
            }
        }
        O();
        if (this.w == null) {
            ViewParent parent = getParent();
            this.w = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        U();
        R();
        Q();
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "==== CHECKPOINT REACHED - VISIBLE ====");
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 == null || (xh = ((C3239y9) interfaceC3213x11).a) == null) {
            return;
        }
        xh.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onDetachedFromWindow " + this);
        }
        C2667c6 c2667c6 = this.E0;
        if (c2667c6 != null) {
            C2667c6.a(c2667c6, 8, true, null, 12);
            C3016pj c3016pj = c2667c6.m;
            if (!c3016pj.f && c3016pj.a > 0) {
                c3016pj.f = true;
                c3016pj.g = EnumC2964nj.DONE;
                c3016pj.a();
            }
            AbstractC2145VOXoBRSAa.m25058ixm(c3016pj.d, null, 1, null);
        }
        Jc jc = this.B;
        if (jc != null) {
            C2957nc c2957nc = jc.d;
            if (c2957nc != null) {
                c2957nc.a();
            }
            C2957nc c2957nc2 = jc.e;
            if (c2957nc2 != null) {
                c2957nc2.a();
            }
            C2957nc c2957nc3 = jc.f;
            if (c2957nc3 != null) {
                c2957nc3.a();
            }
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "Detached from window");
        }
        M0 m0 = this.I0;
        if (m0 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
            m0 = null;
        }
        if (m0.d.get()) {
            m0.a("session end is already triggered");
        } else if (!m0.a.getEnabled()) {
            m0.a("config kill switch - false. ad quality will skip");
        } else if (m0.g == null) {
            m0.a("setup not done. ignore trigger");
        } else {
            m0.d.set(true);
            m0.a(false);
        }
        if (this.J0.get()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3066ri(this, null), 3, null);
        }
        U();
        T();
        S();
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).b(str3, "Detaching WebView from window encountered an error ( " + e.getMessage() + " )");
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        if (!this.n) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "DoubleTap gesture is disabled via enableNativeGestures API");
            }
            return false;
        }
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(1)) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, "Double tap gesture is disabled from config");
            }
            return false;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x11).a(str3, "onDoubleTapEvent detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (motionEvent.getAction() == 0) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(N3.c(motionEvent.getX()));
                jSONArray.put(N3.c(motionEvent.getY()));
            } catch (JSONException e) {
                InterfaceC3213x9 interfaceC3213x12 = this.i;
                if (interfaceC3213x12 != null) {
                    String str4 = i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                    ((C3239y9) interfaceC3213x12).a(str4, "Exception in onDoubleTap", e);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONArray);
            h("window.imraidview.onGestureDetected('1', '" + jSONArray2 + "');");
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        if (!this.n) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Long Press gesture is disabled via enableNativeGestures API");
                return;
            }
            return;
        }
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(5)) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, "LongPress gesture is disabled from config");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x11).a(str3, "onLongPress detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(N3.c(motionEvent.getX()));
            jSONArray.put(N3.c(motionEvent.getY()));
        } catch (JSONException e) {
            InterfaceC3213x9 interfaceC3213x12 = this.i;
            if (interfaceC3213x12 != null) {
                String str4 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                ((C3239y9) interfaceC3213x12).a(str4, "Exception in onLongPress", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        h("window.imraidview.onGestureDetected('5', '" + jSONArray2 + "');");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent2, "e2");
        if (this.e && !this.W) {
            this.W = true;
            SparseArray sparseArray = InMobiAdActivity.t;
            g1.getClass();
            JSONObject jSONObjectA = C2705di.a("IN_CUSTOM_BROWSER", "onScroll");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObjectA, "jsonObject");
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = InMobiAdActivity.u;
            if (gestureDetectorOnGestureListenerC3222xi != null) {
                gestureDetectorOnGestureListenerC3222xi.c(jSONObjectA);
            }
            return false;
        }
        if (!this.n) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Scroll gesture is disabled via enableNativeGestures API");
            }
            return false;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "onScroll detected \n " + motionEvent + " \n " + motionEvent2);
        }
        if (!this.e) {
            Kk scrollThrottler = getScrollThrottler();
            scrollThrottler.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - scrollThrottler.b < scrollThrottler.a) {
                scrollThrottler.b = jElapsedRealtime;
            } else {
                scrollThrottler.b = jElapsedRealtime;
                if (getRenderingConfig().getSupportedGestures().contains(8)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        jSONArray.put(motionEvent == null ? new JSONArray() : new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent.getX())), Integer.valueOf(N3.c(motionEvent.getY())))));
                        jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent2.getX())), Integer.valueOf(N3.c(motionEvent2.getY())))));
                    } catch (Exception e) {
                        InterfaceC3213x9 interfaceC3213x11 = this.i;
                        if (interfaceC3213x11 != null) {
                            String str3 = i1;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                            ((C3239y9) interfaceC3213x11).a(str3, "Exception in onScroll", e);
                        }
                    }
                    h("window.imraidview.onGestureDetected('8', '" + jSONArray + "');");
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        if (!this.n) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "SingleTapConfirmed gesture is disabled via enableNativeGestures API");
            }
            return false;
        }
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(0)) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, "Click gesture is disabled from config");
            }
            return false;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x11).a(str3, "onSingleTapConfirmed detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(N3.c(motionEvent.getX()));
            jSONArray.put(N3.c(motionEvent.getY()));
        } catch (JSONException e) {
            InterfaceC3213x9 interfaceC3213x12 = this.i;
            if (interfaceC3213x12 != null) {
                String str4 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                ((C3239y9) interfaceC3213x12).a(str4, "Exception in onSingleTapConfirmed", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        h("window.imraidview.onGestureDetected('0', '" + jSONArray2 + "');");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "e");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onSingleTapUp detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "onSizeChanged " + this);
        }
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "onSizeChanged (" + i + ", " + i2 + ")");
        }
        if (i == 0 || i2 == 0) {
            return;
        }
        a(N3.b(i / R5.b()), N3.b(i2 / R5.b()));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "event");
        if (Float.isNaN(motionEvent.getX()) || Float.isNaN(motionEvent.getY())) {
            if (!this.K0) {
                InterfaceC3213x9 interfaceC3213x9 = this.i;
                if (interfaceC3213x9 != null) {
                    String str = i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                    ((C3239y9) interfaceC3213x9).b(str, "onTouchEvent Invalid Coordinates " + motionEvent);
                }
                this.K0 = true;
            }
            return super.onTouchEvent(motionEvent);
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "onTouchEvent " + this);
        }
        if (!getAdConfig().getRendering().getUseDispatchTouchEvent()) {
            a(motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        Activity fullScreenActivity;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onWindowFocusChanged " + this + " - " + z);
        }
        super.onWindowFocusChanged(z);
        if (z) {
            if (isShown()) {
                C3159v7 c3159v7 = C3237y7.k;
                if (c3159v7.b(this, this, this.y0) && c3159v7.a(this, this, this.y0)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        if (Build.VERSION.SDK_INT <= 23 || (fullScreenActivity = getFullScreenActivity()) == null || !fullScreenActivity.isInMultiWindowMode()) {
            d(z);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "onWindowVisibilityChanged " + this + " " + i);
        }
        super.onWindowVisibilityChanged(i);
        boolean z = false;
        boolean z2 = i == 0;
        if (z2) {
            int visibilityTrackingMinPercentage = getVisibilityTrackingMinPercentage();
            if (isShown()) {
                C3159v7 c3159v7 = C3237y7.k;
                if (c3159v7.b(this, this, visibilityTrackingMinPercentage) && c3159v7.a(this, this, visibilityTrackingMinPercentage)) {
                    z = true;
                }
            }
        } else {
            z = z2;
        }
        d(z);
    }

    public final void p() {
        M0 m0;
        AdQualityControl adQualityControl;
        Activity activity;
        M0 m1;
        AdQualityControl adQualityControl2;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireAQSession - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(getAdType(), "int") || Build.VERSION.SDK_INT < 29 || (activity = (Activity) this.u.get()) == null) {
            M0 m2 = this.I0;
            if (m2 == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
                m0 = null;
            } else {
                m0 = m2;
            }
            m0.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "adView");
            if (!m0.a()) {
                m0.a("session state invalid");
                return;
            }
            m0.a("session start trigger...");
            m0.c.set(true);
            AdQualityControl adQualityControl3 = m0.g;
            if (adQualityControl3 == null || !adQualityControl3.getTakeScreenshot() || (adQualityControl = m0.g) == null) {
                return;
            }
            m0.a(this, (long) (adQualityControl.getScreenshotDelayInSeconds() * 1000), false, (C2808hi) null);
            return;
        }
        M0 m3 = this.I0;
        if (m3 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
            m1 = null;
        } else {
            m1 = m3;
        }
        m1.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        if (!m1.a()) {
            m1.a("session state invalid");
            return;
        }
        m1.a("session start trigger...");
        m1.c.set(true);
        AdQualityControl adQualityControl4 = m1.g;
        if (adQualityControl4 == null || !adQualityControl4.getTakeScreenshot() || (adQualityControl2 = m1.g) == null) {
            return;
        }
        m1.a(activity, (long) (adQualityControl2.getScreenshotDelayInSeconds() * 1000), false, (C2808hi) null);
    }

    public final void q() {
        if (this.N.get()) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).b(str, "fireAdReady called on destroyed view");
                return;
            }
            return;
        }
        if (this.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).a(str2, "fireAdReady " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        Hi hi = this.e0;
        if (hi != null) {
            Map mapA = hi.a();
            long j = hi.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            mapA.put("latency", Long.valueOf(jElapsedRealtime));
            hi.h = jElapsedRealtime;
            String strA = hi.a("FireAdReady");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x11).a(str3, "fireAdReady " + this);
        }
        this.C0 = true;
        if (this.r == 0) {
            u();
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3144ui(this, null), 3, null);
        getListener().h(this);
    }

    public final void r() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireBackButtonPressedEvent " + this);
        }
        String str2 = this.M;
        if (str2 != null) {
            a(str2, "broadcastEvent('backButtonPressed')");
        }
    }

    public final void s() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireClickTrackers " + this);
        }
        L4 l4 = this.Y0;
        if (l4 != null) {
            l4.f();
        }
        v();
        getListener().b(this);
    }

    public final void setAdPodHandler(InterfaceC3204x0 interfaceC3204x0) {
        this.n0 = interfaceC3204x0;
    }

    public void setAdType(String str) {
        this.i0 = str;
    }

    public final void setAllowAutoRedirection(boolean z) {
        this.m0 = z;
    }

    public final void setAndUpdateViewState(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "state");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "setAndUpdateViewState " + this);
        }
        this.A = str;
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x10).a(str3, "set state:" + this.A);
        }
        Locale locale = Locale.ENGLISH;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        f(lowerCase);
    }

    public final void setBackButtonDisabled(boolean z) {
        this.L = z;
    }

    public final void setBannerHolderActivity(WeakReference<Activity> weakReference) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(weakReference, "<set-?>");
        this.v = weakReference;
    }

    public final void setBeaconUrl(String str) {
        this.M0 = str;
    }

    public final void setBlobProvider(J2 j2) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setBlobProvider " + this);
        }
        this.k0 = j2;
    }

    public final void setCloseAssetArea(Uo uo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo, "value");
        if (!this.X0) {
            Context context = getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
            if (!N3.a(context)) {
                return;
            }
        }
        this.f1 = new Uo(0, uo.b, uo.c, 0);
    }

    public final void setConfiguredArea(long j) {
        this.t0 = ((long) getWidth()) * ((long) getHeight());
    }

    public final void setContentURL(String str) {
        this.r0 = str;
    }

    public final void setContextualDataHandler(L4 l4) {
        this.Y0 = l4;
    }

    public void setCreativeId(String str) {
        this.b0 = str;
    }

    public final void setDisableBackButton(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setDisableBackButton " + this);
        }
        this.L = z;
    }

    public final void setEmbeddedBrowserJsCallbacks(InterfaceC2615a6 interfaceC2615a6) {
        this.F0 = interfaceC2615a6;
    }

    public final void setEnableNativeGestures(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "enableNativeGestures " + this + " " + z);
        }
        boolean z2 = this.n;
        this.n = z;
        if (z && !z2) {
            if (this.z0 == null) {
                this.z0 = new Bc(this);
            }
        } else {
            if (z || !z2) {
                return;
            }
            this.z0 = null;
        }
    }

    public final void setEnableTouchBeginCallback(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setEnableTouchBeginCallback " + this + " " + z);
        }
        this.p = z;
    }

    public final void setEnableTouchEndCallback(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setEnableTouchEndCallback " + this + " " + z);
        }
        this.o = z;
    }

    public void setExitAnimation(int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setExitAnimation " + this);
        }
        this.U = i;
    }

    public final void setExposureTracker(U u) {
        this.L0 = u;
    }

    public void setFriendlyViews(Map<View, FriendlyObstructionPurpose> map) {
        this.j0 = map;
    }

    public void setFullScreenActivityContext(Activity activity) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setFullScreenActivityContext " + this);
        }
        this.u = new WeakReference(activity);
        Y();
        if (this.e || activity == null) {
            return;
        }
        Wo wo = this.O0;
        if (wo != null) {
            wo.a();
        }
        this.O0 = new Wo(activity, this.S0, this.i);
    }

    public final void setImmersiveMode(boolean z) {
        this.X0 = z;
    }

    public void setImpressionId(String str) {
        this.d = str;
    }

    public final void setInAppActivityBrowserClientListener(S8 s8) {
        this.c1 = s8;
    }

    public final void setLandingPageTelemetryControlInfoOnWebViewClient(C2904lb c2904lb) {
        C2667c6 c2667c6 = this.E0;
        if (c2667c6 != null) {
            c2667c6.k = c2904lb;
            c2667c6.l = new C2852jb(c2904lb, c2667c6);
        }
    }

    public final void setLandingScheme(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<set-?>");
        this.f = str;
    }

    public final void setMCreativeType(String str) {
        this.G0 = str;
    }

    public final void setMImpressionMinPercentageViewed(int i) {
        this.y0 = i;
    }

    public final void setMImpressionMinTimeViewed(int i) {
        this.x0 = i;
    }

    public final void setMViewableAd(AbstractC2762fo abstractC2762fo) {
        this.o0 = abstractC2762fo;
    }

    public final void setMarkupTypeAdUnit(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<set-?>");
        this.T0 = str;
    }

    public final void setOrientationProperties(Vf vf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vf, "<set-?>");
        this.H0 = vf;
    }

    public final void setPingAckListener(InterfaceC3064rg interfaceC3064rg) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC3064rg, "pingAckListener");
        this.q = interfaceC3064rg;
    }

    public final void setPingManager(C3142ug c3142ug) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3142ug, "pingManager");
        this.g0 = c3142ug;
    }

    public final void setPlacementId(long j) {
        this.a0 = j;
    }

    public final void setPreloadView(boolean z) {
    }

    public void setReferenceContainer(C c) {
        this.l0 = c;
    }

    public final void setRenderViewEventListener(AbstractC3274zi abstractC3274zi) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setRenderViewEventListener " + this);
        }
        this.x = abstractC3274zi;
    }

    public final void setRenderViewTelemetry(Hi hi) {
        this.e0 = hi;
    }

    public final void setScrollable(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "setScrollable " + this);
        }
        setScrollContainer(z);
        setVerticalScrollBarEnabled(z);
        setHorizontalScrollBarEnabled(z);
    }

    public final void setShouldFireLandingPageBeacons(boolean z) {
        this.N0 = z;
    }

    public void setTelemetryManagerMap(Map<String, C3075s1> map) {
        this.Q0 = map;
    }

    public final void setUnloaded(boolean z) {
        this.P0 = z;
    }

    public final void setUseCustomClose(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setUseCustomClose " + this + " " + z);
        }
        this.H = z;
    }

    public void setViewTouchTimestamp(long j) {
        this.g = j;
    }

    public final void setWatermark(final WatermarkData watermarkData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(watermarkData, "watermarkData");
        if (!getAdConfig().getWatermarkEnabled()) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Watermark disabled from config. ignoring...");
                return;
            }
            return;
        }
        final byte[] bArrDecode = Base64.decode(watermarkData.getWatermarkBase64EncodedString(), 0);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bArrDecode, "decode(...)");
        if (!this.c0.get()) {
            this.c0.set(true);
            this.d0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.dev47apps.obsdroidcam.xD
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GestureDetectorOnGestureListenerC3222xi.a(this.f20289hKqkFVOX, bArrDecode, watermarkData);
                }
            };
            getViewTreeObserver().addOnGlobalLayoutListener(this.d0);
        } else {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, "Watermark layout listener already set; ignoring duplicate setWatermark call");
            }
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "stopLoading " + this);
        }
        if (this.N.get()) {
            return;
        }
        super.stopLoading();
    }

    public final void t() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireEvent " + this + " 2");
        }
    }

    public void u() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireImpression " + this);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", this.G0) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", this.G0)) {
            return;
        }
        F();
        h("window.imraidview.impressionRendered();");
        getListener().c(this);
    }

    public final void v() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireOnUserInteraction " + this);
        }
        h("window.imraidview.onUserInteraction();");
    }

    public final void w() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "firePopupBlockedEvent " + this);
        }
        h("window.mraidview.popupBlocked('popupBlocked')");
    }

    public final void x() {
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity != null) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "fullScreenActivity is not null and finishing");
            }
            InMobiAdActivity inMobiAdActivity = fullScreenActivity instanceof InMobiAdActivity ? (InMobiAdActivity) fullScreenActivity : null;
            if (inMobiAdActivity != null) {
                inMobiAdActivity.b();
            } else {
                fullScreenActivity.finish();
            }
        }
    }

    public final boolean z() {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(getAdType(), "banner") && getAdConfig().getMraid3().getBannerEnabled()) {
            return true;
        }
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(getAdType(), "int") && getAdConfig().getMraid3().getInterstitialEnabled();
    }

    public final void M() {
        byte audioImpressionType;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setFallbackImpressionType " + this);
        }
        String adType = getAdType();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adType, "banner")) {
            audioImpressionType = getAdConfig().getViewability().getBannerImpressionType();
        } else {
            audioImpressionType = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adType, RUOsaeAVubb.cpcVMwFMAYlT) ? getAdConfig().getViewability().getAudioImpressionType() : getAdConfig().getViewability().getInterstitialImpressionType();
        }
        this.r = audioImpressionType;
    }

    public final void X() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, MQgzfL.LUe);
            ((C3239y9) interfaceC3213x9).a(str, "unregisterBackButtonPressedEventListener " + this);
        }
        this.M = null;
    }

    public final String getMraidJsString() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "mraidJsString getter " + this);
        }
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        String str2 = GbCuehJmsKna.cPhXrBerUFFgYVw;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, str2);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mraid_js_string", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mraid_js_string", "key");
        String string = qaA.a.getString("mraid_js_string", null);
        if (string == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x10).a(str3, "Returning default Mraid Js string.");
            }
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){if(\"undefined\"===typeof a)throw Error(\"EventListeners constructor requires an event name\");this.event=a;this.count=0;var b=[];this.shouldRemember=-1!==[\"exposureChange\"].indexOf(a);this.lastArgs=null;this.add=function(a){b.push(a);++this.count;if(this.shouldRemember&&this.lastArgs)try{a.apply({},this.lastArgs)}catch(e){}};this.remove=function(a){var e=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,\ne=!0;return!b});return e};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){this.shouldRemember&&(this.lastArgs=a);b.forEach(function(b){try{b.apply({},a)}catch(d){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});return c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners(a));c[a].add(b);\"micIntensityChange\"==\na&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&window.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(e){this.log(e)}};\nthis.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==\na&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};this.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{var e=this.listeners;e[c]||(e[c]=new EventListeners(c));e[c].broadcast(b)}catch(d){}}};\nthis.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var e=arguments[c],e=JSON.parse(e);b[c]=e}else b[c]=arguments[c];e=b[1];\"success\"!=e&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);window.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;\nwindow.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){e={};e.command=a;e.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);e.params=b}else for(var e=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(e+=\"?\",b=!1):e+=\"&\",e+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(e);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(b){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(b);return!1};a.popupBlocked=function(b){a.firePopupBlockedBeacon(b)};a.zeroPad=function(a){var b=\"\";10>a&&(b+=\"0\");return b+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(b){imraidview.showAlert(\"use CustomClose: \"+b)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.setOrientationProperties=function(b){try{b?(\"undefined\"!=typeof b.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=\nb.allowOrientationChange),\"undefined\"!=typeof b.forceOrientation&&(a.orientationProperties.forceOrientation=b.forceOrientation)):b=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(d){imraidview.showAlert(\"setOrientationProperties: \"+d+\", props = \"+b)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;\na.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(b){imraidview.showAlert(\"open: \"+b)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=function(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\n\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+a)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+\na)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var b=\"\";null!=a&&(b=a);try{sdkController.playVideo(\"window.mraidview\",b)}catch(c){imraidview.showAlert(\"playVideo: \"+c)}};a.stringify=function(b){if(\"undefined\"===\ntypeof JSON){var d=\"\",c;if(\"undefined\"==typeof b.length)return a.stringifyArg(b);for(c=0;c<b.length;c++)0<c&&(d+=\",\"),d+=a.stringifyArg(b[c]);return d+\"]\"}return JSON.stringify(b)};a.stringifyArg=function(a){var b,c,f;c=typeof a;b=\"\";if(\"number\"===c||\"boolean\"===c)b+=args;else if(a instanceof Array)b=b+\"[\"+a+\"]\";else if(a instanceof Object){c=!0;b+=\"{\";for(f in a)null!==a[f]&&(c||(b+=\",\"),b=b+'\"'+f+'\":',c=typeof a[f],b=\"number\"===c||\"boolean\"===c?b+a[f]:\"function\"===typeof a[f]?b+'\"\"':a[f]instanceof\nObject?b+this.stringify(args[i][f]):b+'\"'+a[f]+'\"',c=!1);b+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),b=b+'\"'+a+'\"';imraidview.showAlert(\"json:\"+b);return b};getPID=function(a){var b=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(b=a.id);return b};a.storePicture=function(b){console.log(\"bridge: storePicture\");if(\"string\"!=typeof b)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",b);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,b){};a.fireMediaErrorEvent=function(a,b){};a.fireMediaTimeUpdateEvent=function(a,b,c){};a.fireMediaCloseEvent=function(a,b,c){};a.fireMediaVolumeChangeEvent=function(a,b,c){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)};a.unload=function(){try{sdkController.unload(\"window.mraidview\")}catch(a){}};a.getCurrentAppOrientation=function(){var b;switch(a.orientation){case 0:case 180:b=\"portrait\";break;case 90:case 270:b=\"landscape\";break;default:b=\"none\"}return{orientation:b,locked:!1}};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(b){imraidview.showAlert(\"executeNativeExpand: \"+\nb+\", URL = \"+a)}};a.setExpandProperties=function(b){try{b?this.props=b:b=null;if(\"undefined\"!=typeof b.lockOrientation&&null!=b.lockOrientation&&\"undefined\"!=typeof b.orientation&&null!=b.orientation){var c={};c.allowOrientationChange=!b.lockOrientation;c.forceOrientation=b.orientation;a.setOrientationProperties(c)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(b))}catch(k){imraidview.showAlert(\"executeNativesetExpandProperties: \"+k+\", props = \"+b)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.resizeProps=null;a.setResizeProperties=function(b){var c,k;try{c=parseInt(b.width);k=parseInt(b.height);if(isNaN(c)||isNaN(k)||1>c||1>k)throw\"Invalid\";b.width=c;b.height=k;a.resizeProps=b;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(b))}catch(f){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+\nsdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(b){imraidview.showAlert(\"resize called in bridge\")}}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.getSdkVersionInt=function(){for(var a=imraid.getSdkVersion().split(\".\"),\nb=a.length,c=\"\",f=0;f<b;f++)c+=a[f];return parseInt(c)};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var b={};b.trigger=a;inmobi.recordEvent(136,b)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0);\"function\"===typeof b.iosBannerExposureChange&&b.iosBannerExposureChange(a)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=\nfunction(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getExpandProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getExpandProperties is deprecated\",\"getExpandProperties\");return b.getExpandProperties()};a.setExpandProperties=function(c){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setExpandProperties\"):(\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=\na.getState())&&a.useCustomClose(c.useCustomClose),window.mraid.broadcastEvent(\"error\",\"MRAID setExpandProperties is deprecated\",\"setExpandProperties\"),b.setExpandProperties(c))};a.getResizeProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getResizeProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getResizeProperties is deprecated\",\"getResizeProperties\");return b.getResizeProperties()};a.setResizeProperties=function(a){1083<=\nb.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setResizeProperties\"):(window.mraid.broadcastEvent(\"error\",\"MRAID setResizeProperties is deprecated\",\"setResizeProperties\"),b.setResizeProperties(a))};a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=function(a){try{1083<=b.getSdkVersionInt()?\"string\"===typeof a&&\"\"!==a.trim()?b.open(a):window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"expand\"):\n(window.mraid.broadcastEvent(\"error\",\"MRAID expand is deprecated\",\"expand\"),b.expand(a))}catch(c){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=function(){try{1083<=\nb.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"MRAID resize not supported\",\"resize\"):(window.mraid.broadcastEvent(\"error\",\"MRAID resize is deprecated\",\"resize\"),b.expand())}catch(a){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getVersion=function(){return\"3.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};\na.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):b.storePicture(c)};a.unload=function(){b.unload()};a.getCurrentAppOrientation=b.getCurrentAppOrientation;a.getLocation=function(){return null};a.getAudioVolume=b.getAudioVolume})();\n(function(){var a=window.imraidview={},b=!1,c={RESUME:\"resume\",PAUSE:\"pause\",MUTE:\"mute\",UNMUTE:\"unmute\",SHOW:\"show\",HIDE:\"hide\",SKIP:\"skip\"};a.setOrientationProperties=function(b){try{b?(\"undefined\"!=typeof b.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=b.allowOrientationChange),\"undefined\"!=typeof b.forceOrientation&&(mraidview.orientationProperties.forceOrientation=b.forceOrientation),\"undefined\"!=typeof b.direction&&(mraidview.orientationProperties.direction=\nb.direction)):b=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(c){a.showAlert(\"setOrientationProperties: \"+c+\", props = \"+b)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var c={};c.name=a;var d=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(d=d+\"_\"+b);window.imraid.broadcastEvent(d,\nc)};a.fireMediaErrorEvent=function(a,b){var c={name:\"error\"};c.code=b;var d=\"inmobi_media_\"+c.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(d=d+\"_\"+a);window.imraid.broadcastEvent(d,c)};a.fireMediaTimeUpdateEvent=function(a,b,c){var d={name:\"timeupdate\",target:{}};d.target.currentTime=b;d.target.duration=c;b=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,d)};a.saveContent=function(a,b,c){window.imraid.addEventListener(\"saveContent_\"+a,c);\nsdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",a)};a.fireGalleryImageSelectedEvent=function(a,b,c){var d=new Image;d.src=\"data:image/jpeg;base64,\"+a;d.width=b;d.height=c;window.imraid.broadcastEvent(\"galleryImageSelected\",d)};a.fireCameraPictureCatpturedEvent=function(a,b,c){var d=new Image;d.src=\"data:image/jpeg;base64,\"+\na;d.width=b;d.height=c;window.imraid.broadcastEvent(\"cameraPictureCaptured\",d)};a.fireMediaCloseEvent=function(a,b,c){var d={name:\"close\"};d.viaUserInteraction=b;d.target={};d.target.currentTime=c;b=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,d)};a.fireMediaVolumeChangeEvent=function(a,b,c){var d={name:\"volumechange\",target:{}};d.target.volume=b;d.target.muted=c;b=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+\na);window.imraid.broadcastEvent(b,d)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=function(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(b,c){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",b,c):sdkController.openExternal(\"window.imraidview\",\nb)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(b){try{sdkController.log(\"window.imraidview\",b)}catch(c){a.showAlert(\"log: \"+c)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(b){try{sdkController.asyncPing(\"window.imraidview\",b)}catch(c){a.showAlert(\"asyncPing: \"+c)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};\na.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};a.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=\nfunction(){for(var b=a.getSdkVersion().split(\".\"),c=b.length,d=\"\",e=0;e<c;e++)d+=b[e];return parseInt(d)};a.getSdkVersionInt=getSdkVersionInt;a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");if(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(b,c,d,e){window.imraid.broadcastEvent(\"error\",\n\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",JSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(b){a.showAlert(\"getOrientation: \"+b)}};a.acceptAction=\nfunction(b){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(b))}catch(c){a.showAlert(\"acceptAction: \"+c+\", params = \"+b)}};a.rejectAction=function(b){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(b))}catch(c){a.showAlert(\"rejectAction: \"+c+\", params = \"+b)}};a.updateToPassbook=function(b){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};\na.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,arguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):\nsdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};a.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,\nb,c){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,c)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=\ngetSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&sdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=\nfunction(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=function(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};\na.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};a.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=\nfunction(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.openInlineInstaller=function(b,c,d){try{\"undefined\"==typeof b&&(b=null),\"undefined\"==typeof d&&(d=null),sdkController.openInlineInstaller(\"window.imraidview\",\nb,c,d)}catch(e){a.showAlert(\"openInlineInstaller: \"+e)}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpandInNative=function(a,b,c){try{void 0==a||\"string\"!=typeof a?console.log(\"url called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"screenPercentage called with invalid params\"):void 0==c||\"boolean\"!=typeof c?console.log(\"hideCloseButton called with invalid params\"):sdkController.customExpandInNative(\"window.imraidview\",a,b,c)}catch(d){}};\na.customExpand=function(b,c,d,e,f){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==c||\"number\"!=typeof c?console.log(\"inputType called with invalid params\"):void 0==e||\"boolean\"!=typeof e?console.log(\"topNavBarVisible called with invalid params\"):void 0==f||\"boolean\"!=typeof f?console.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",b,c,d,e,f)}catch(k){a.showAlert(\"executeNativeCustomExpand: \"+\nk+\", input = \"+b+\", inputType = \"+c+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+f+\", topNavBarVisible = \"+e)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=function(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=\nfunction(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",a)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,\nvoid 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,c=void 0!=a.payload?a.payload:null;a=null;null!=c&&(a=mraidview.stringify(c));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(d){}};a.onUserAudioMuteInteraction=function(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=\nfunction(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),c=b.height;return 40<=b.width&&40<=c?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+d)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}};\na.loadWebView=function(b,c){try{\"string\"!==typeof b?a.showAlert(\"loadWebView: id parameter should be a string\"):\"string\"!==typeof c?a.showAlert(\"loadWebView: html parameter should be a string\"):sdkController.loadWebView(\"window.imraidview\",b,c)}catch(d){a.showAlert(\"loadWebView: \"+d)}};a.showWebView=function(b){try{\"string\"!==typeof b?a.showAlert(\"showWebView: id parameter should be a string\"):sdkController.showWebView(\"window.imraidview\",b)}catch(c){a.showAlert(\"showWebView: \"+c)}};a.sendMessage=\nfunction(b,c){try{\"string\"!==typeof b?a.showAlert(\"sendMessage: id parameter should be a string\"):\"string\"!==typeof c?a.showAlert(\"sendMessage: message parameter should be a string\"):sdkController.sendMessage(\"window.imraidview\",b,c)}catch(d){a.showAlert(\"sendMessage: \"+d)}};a.destroyWebView=function(b){try{\"string\"!==typeof b?a.showAlert(\"destroyWebView: id parameter should be a string\"):sdkController.destroyWebView(\"window.imraidview\",b)}catch(c){a.showAlert(\"destroyWebView: \"+c)}};a.pingV2=function(b){if(\"object\"===\ntypeof b&&null!==b)try{sdkController.pingV2(\"window.imraidview\",JSON.stringify(b))}catch(c){a.showAlert(\"pingV2: \"+c)}else a.showAlert(\"pingV2: pingJson is not a valid JSON object\")};a.enableNativeGestures=function(b){try{\"boolean\"!==typeof b?a.log(\"enableNativeGestures: 'enabled' must be a boolean.\"):sdkController.enableNativeGestures(\"window.imraidview\",b)}catch(c){a.showAlert(\"enableNativeGestures: \"+c)}};a.enableTouchBeginCallback=function(b){try{\"boolean\"!==typeof b?a.log(\"enableTouchEndCallback: 'enabled' must be a boolean.\"):\nsdkController.enableTouchBeginCallback(\"window.imraidview\",b)}catch(c){a.showAlert(\"enableTouchBeginCallback: \"+c)}};a.enableTouchEndCallback=function(b){try{\"boolean\"!==typeof b?a.log(\"enableTouchEndCallback: 'enabled' must be a boolean.\"):sdkController.enableTouchEndCallback(\"window.imraidview\",b)}catch(c){a.showAlert(\"enableTouchEndCallback: \"+c)}};var e=function(){try{var a=window.mraidview.getSdkVersionInt();return 1110===a||1111===a}catch(b){return!1}},d=0,k=function(a,b){var c=Number(a);return!isNaN(c)&&\nisFinite(c)?Math.round(c*b):a};a.createVideoPlayer=function(b){try{if(!(0<d))try{d=\"number\"===typeof window.devicePixelRatio&&0<window.devicePixelRatio?window.devicePixelRatio:1}catch(c){d=1}if(e())try{var f=b.config;\"undefined\"!==typeof f.playbackUpdateInterval&&null!==f.playbackUpdateInterval&&(f.playbackInterval=f.playbackUpdateInterval);var g=f.videoViewPosition;null!==g&&(\"undefined\"!==typeof g&&\"undefined\"!==typeof g.x&&null!==g.x)&&(g.x=k(g.x,d));null!==g&&(\"undefined\"!==typeof g&&\"undefined\"!==\ntypeof g.y&&null!==g.y)&&(g.y=k(g.y,d))}catch(l){a.showAlert(\"applyCreateVideoPlayerContractPatch: \"+l)}h();n();sdkController.createVideoPlayer(\"window.imraidview\",JSON.stringify(b))}catch(r){a.showAlert(\"createVideoPlayer: \"+r)}};a.updateVideoPosition=function(b){try{sdkController.updateVideoPosition(\"window.imraidview\",JSON.stringify(b))}catch(c){a.showAlert(\"updateVideoPosition: \"+c)}};a.executeVideoPlayerActions=function(b,d){try{if(!Object.values(c).includes(b))throw Error(\"Invalid videoCommand\");\nsdkController.executeVideoPlayerActions(\"window.imraidview\",b,JSON.stringify(d))}catch(e){a.showAlert(\"executeVideoPlayerActions: \"+e)}};a.getPlaybackState=function(){try{return sdkController.getPlaybackState(\"window.imraidview\")}catch(b){return a.showAlert(\"getPlaybackState: \"+b),null}};a.destroyVideoPlayer=function(){try{l(),sdkController.destroyVideoPlayer(\"window.imraidview\")}catch(b){a.showAlert(\"destroyVideoPlayer: \"+b)}};var f=null,g=!1,h=function(){if(!g&&e())try{f=window.imraid.broadcastEvent,\nwindow.imraid.broadcastEvent=function(b){try{if(1<arguments.length&&\"VideoPlayerPosition\"===arguments[0]&&window.mraidview){var c=arguments[1];c&&(\"undefined\"!==typeof c.x&&null!==c.x)&&(c.x=k(c.x,1/d));c&&(\"undefined\"!==typeof c.y&&null!==c.y)&&(c.y=k(c.y,1/d))}if(\"function\"===typeof f)return f.apply(this,arguments)}catch(e){a.showAlert(\"originalBroadcastEvent failed: \"+e)}},g=!0}catch(b){l(),a.showAlert(\"Registering listener failed: \"+b)}},l=function(){try{g&&(window.imraid.broadcastEvent=f,f=null,\ng=!1)}catch(b){a.showAlert(\"Unregistering listener failed: \"+b)}},n=function(){try{if(window.imraid&&!(\"function\"!==typeof window.imraid.addEventListener||\"function\"!==typeof window.imraid.broadcastEvent)&&!window.imraid.__videoErrorRelaysRegistered)window.imraid.addEventListener(\"VideoPlaybackError\",function(b){try{window.imraid.broadcastEvent(\"error\",{command:\"VideoPlayerError\",errorCode:b&&b.errorCode},\"VideoPlaybackError\")}catch(c){a.showAlert(\"VideoPlaybackError relay failed: \"+c)}}),window.imraid.addEventListener(\"VideoCommandError\",\nfunction(b){try{window.imraid.broadcastEvent(\"error\",{command:b&&b.jsCommand,errorMsg:b&&b.errorMessage},\"VideoCommandError\")}catch(c){a.showAlert(\"VideoCommandError relay failed: \"+c)}}),window.imraid.__videoErrorRelaysRegistered=!0}catch(b){a.showAlert(\"registerVideoErrorRelays failed: \"+b)}}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,e,f){var g=arguments.length,h,l=null;if(3>g){if(\"function\"===typeof arguments[g-1])h=arguments[g-1];else return;l={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],l={reason:11,url:arguments[1]});\"function\"!==!h&&(l?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(l))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,e,f)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,c){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,c)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,c,e,g){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,c,e,g)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.pingV2=b.pingV2;a.enableHitTest=b.enableHitTest;a.enableNativeGestures=b.enableNativeGestures;a.enableTouchBeginCallback=b.enableTouchBeginCallback;a.enableTouchEndCallback=b.enableTouchEndCallback;\na.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};a.isDeviceMuted=function(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};\na.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=b.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;\na.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;a.openWithoutTracker=b.openWithoutTracker;a.openInlineInstaller=b.openInlineInstaller;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.customExpandInNative=b.customExpandInNative;a.impressionFired=\nb.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;a.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=b.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea;a.onReceviedSKANCallback=b.onReceviedSKANCallback;a.getOpenMode=b.getOpenMode;a.loadWebView=b.loadWebView;a.showWebView=\nb.showWebView;a.sendMessage=b.sendMessage;a.destroyWebView=b.destroyWebView;a.createVideoPlayer=function(a){b.createVideoPlayer(a)};a.updateVideoPosition=function(a){b.updateVideoPosition(a)};a.executeVideoPlayerActions=function(a,c){b.executeVideoPlayerActions(a,c)};a.getPlaybackState=function(){return b.getPlaybackState()};a.destroyVideoPlayer=function(){b.destroyVideoPlayer()};try{a.addEventListener(\"onUserLandingCompleted\",function(){1080>b.getSdkVersionInt()&&a.broadcastEvent(\"onUserLandingInitialized\")})}catch(c){}try{a.addEventListener(\"orientationChange\",\nfunction(a){\"function\"===typeof b.fireSafeAreaChangeEventOnOrientationChange&&b.fireSafeAreaChangeEventOnOrientationChange(a)})}catch(e){b&&\"function\"===typeof b.log&&b.log(\"orientationChange listener registration failed: \"+e)}})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(e){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(a){try{\"number\"===typeof a&&Number.isFinite(a)&&1120<=getSdkVersionInt()?sdkController.fireAdFailed(\"window.imaiview\",a):sdkController.fireAdFailed(\"window.imaiview\")}catch(c){sdkController.fireAdFailed(\"window.imaiview\")}};\na.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(k){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,e,d){if(!imIsObjValid(e)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+e+\",\"+d):a+(\"&u-tap-o=\"+e+\",\"+d));return a};b.performAdClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var f=null,g=null,h=null,l=null,n=null,m=null,q=null,p=null;if(imIsObjValid(e))try{l=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(s){n=\nl=0}imIsObjValid(k)?imIsObjValid(d)?(m=k.url,q=k.fallbackUrl,p=k.urlType,f=d.url,g=d.pingWV,h=d.fr):(m=k.url,p=k.urlType):(m=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=!0;if(0>g||1<g)g=!0;if(\"number\"!=typeof p||null==p)p=0;f=b.appendTapParams(f,l,n);imIsObjValid(f)?!0==g?b.pingInWebView(f,h):b.ping(f,h):b.log(\"clickurl provided is null.\");if(imIsObjValid(m))switch(imIsObjValid(f)||\n(m=b.appendTapParams(m,l,n)),p){case 1:b.openEmbedded(m);break;case 2:\"ios\"==d?b.ios.openItunesProductView(m):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(m,q)}else b.log(\"Landing url provided is null.\")}catch(t){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var f=null,g=null,h=null,l=null,n=null;if(imIsObjValid(e))try{l=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(m){n=l=0}imIsObjValid(d)&&(f=d.url,g=d.pingWV,h=d.fr);try{if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=\n!0;if(0>g||1<g)g=!0;f=b.appendTapParams(f,l,n);imIsObjValid(f)?!0==g?b.pingInWebView(f,h):b.ping(f,h):b.log(\"clickurl provided is null.\");b.onUserInteraction(k)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,e){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,e)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();";
        }
        InterfaceC3213x9 interfaceC3213x11 = this.i;
        if (interfaceC3213x11 != null) {
            String str4 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            ((C3239y9) interfaceC3213x11).a(str4, "Returning fetched Mraid Js string.");
        }
        return string;
    }

    public final void m() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "dismissCurrentIntAdViewContainerInShowNextPodFlow " + this);
        }
        Jc jc = this.B;
        if (jc != null) {
            C3138uc c3138uc = jc.c;
            if (c3138uc != null) {
                c3138uc.b();
            }
            jc.c = null;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Default", this.A)) {
            setAndUpdateViewState("Hidden");
            if (getParent() instanceof ViewGroup) {
                this.k.b(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.wD
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj) {
                        return GestureDetectorOnGestureListenerC3222xi.b((com.inmobi.media.Fi) obj);
                    }
                });
            }
            SparseArray sparseArray = InMobiAdActivity.t;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "container");
            InMobiAdActivity.t.remove(hashCode());
        }
    }

    public final void o() {
        Activity fullScreenActivity;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "finishFullScreenActivity " + this);
        }
        SparseArray sparseArray = InMobiAdActivity.t;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, FVRkcAUBdBL.QIc);
        InMobiAdActivity.t.remove(hashCode());
        if (getFullScreenActivity() == null) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Default", this.A)) {
                setAndUpdateViewState("Hidden");
            }
            W();
            return;
        }
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        if (interfaceC3204x0 == null || !interfaceC3204x0.a(this)) {
            Activity fullScreenActivity2 = getFullScreenActivity();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(fullScreenActivity2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
            ((InMobiAdActivity) fullScreenActivity2).e = true;
            Activity fullScreenActivity3 = getFullScreenActivity();
            if (fullScreenActivity3 != null) {
                fullScreenActivity3.finish();
            }
            if (this.U == -1 || (fullScreenActivity = getFullScreenActivity()) == null) {
                return;
            }
            fullScreenActivity.overridePendingTransition(0, this.U);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent2, "e2");
        if (!this.n) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Fling gesture is disabled via enableNativeGestures API");
            }
            return false;
        }
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(6)) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).c(str2, IYMZFCeqcg.FgMRYnUDRJ);
            }
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(motionEvent == null ? new JSONArray() : new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent.getX())), Integer.valueOf(N3.c(motionEvent.getY())))));
            jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent2.getX())), Integer.valueOf(N3.c(motionEvent2.getY())))));
            jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Float.valueOf(f), Float.valueOf(f2))));
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).a(str3, "Exception in onFling", e);
            }
        }
        h("window.imraidview.onGestureDetected('6', '" + jSONArray + "');");
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GestureDetectorOnGestureListenerC3222xi(Context context, byte b, Set set, String str, boolean z, String str2, long j, Bi bi, InterfaceC3213x9 interfaceC3213x9, Yi yi, Jo jo, C2971o0 c2971o0, AdConfig adConfig) {
        C2653bi c2730ei;
        Uo uo;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "landingScheme");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(yi, "route");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jo, "webViewFactory");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adConfig, wOsbJFEvz.ESCRlVlfNKg);
        Context applicationContext = context.getApplicationContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
        super(applicationContext);
        this.b = b;
        this.c = set;
        this.d = str;
        this.e = z;
        this.f = str2;
        this.g = j;
        this.h = bi;
        this.i = interfaceC3213x9;
        this.j = yi;
        this.k = jo;
        this.l = c2971o0;
        this.m = adConfig;
        this.p = true;
        this.q = new C3118ti(this);
        this.s = new Fj(interfaceC3213x9);
        this.t = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.HD
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return GestureDetectorOnGestureListenerC3222xi.c(this.f16977hKqkFVOX);
            }
        });
        this.u = new WeakReference(null);
        this.v = new WeakReference(null);
        this.y = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
        this.A = "Default";
        this.F = true;
        this.G = true;
        this.I = true;
        this.J = EnumC2814ho.UNKNOWN;
        this.N = new AtomicBoolean(false);
        this.O = new Object();
        this.P = new Object();
        this.R = true;
        this.U = -1;
        this.a0 = Long.MIN_VALUE;
        this.c0 = new AtomicBoolean(false);
        this.f0 = AbstractC1274u2.m21560EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.A2.PUBLICATION, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ID
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return GestureDetectorOnGestureListenerC3222xi.b(this.f17016hKqkFVOX);
            }
        });
        this.h0 = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.uD
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return GestureDetectorOnGestureListenerC3222xi.A();
            }
        });
        this.v0 = new C2782gi(this);
        this.w0 = new C2885ki(this);
        this.x0 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.y0 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.J0 = new AtomicBoolean(true);
        this.R0 = new C2808hi(this);
        this.S0 = new C3196wi(this);
        this.T0 = "html";
        this.U0 = new C2937mi(this, context);
        this.V0 = new C2833ii(this);
        this.W0 = new C2756fi(this);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(i1, "TAG");
        toString();
        g1.getClass();
        j1.a();
        this.l0 = this;
        this.p0 = true;
        this.H0 = new Vf();
        GestureDetector gestureDetector = new GestureDetector(context, this);
        gestureDetector.setOnDoubleTapListener(this);
        gestureDetector.setIsLongpressEnabled(b == 1);
        this.A0 = gestureDetector;
        this.B0 = new Uk(this);
        if (this.n && this.z0 == null) {
            this.z0 = new Bc(this);
        }
        if (bi != null) {
            this.e0 = new Hi(bi);
        }
        AbstractC2627ai.a(this, interfaceC3213x9);
        if (c2971o0 != null) {
            setAdType(c2971o0.a);
            this.X0 = c2971o0.b;
            this.a0 = c2971o0.c;
            this.m0 = c2971o0.d;
            setCreativeId(c2971o0.e);
            this.n0 = c2971o0.i;
            this.r0 = c2971o0.j;
            this.T0 = c2971o0.g;
            String str3 = c2971o0.h;
            if (str3 != null) {
                setAdSize(str3);
            }
            setTelemetryManagerMap(c2971o0.k);
            b(c2971o0.f);
        }
        this.b1 = new C3170vi(this);
        this.c1 = new C2911li(this);
        this.d1 = new C3041qi(this);
        if (getAdConfig().getRendering().getDisableShowCustomView()) {
            c2730ei = new C2653bi(this);
        } else {
            c2730ei = new C2730ei(this);
        }
        this.e1 = c2730ei;
        if (!this.X0 && !N3.a(context)) {
            uo = new Uo(0, 0, 0, 0);
        } else {
            uo = new Uo(0, 44, 44, 0);
        }
        this.f1 = uo;
    }

    public final void j(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "loadScript " + this);
        }
        loadUrl(str);
    }

    public final void l() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "disableHardwareAcceleration called. " + this);
        }
        try {
            setLayerType(1, null);
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final void f(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "fireStateChange " + this + " " + str);
        }
        h("window.mraidview.broadcastEvent('stateChange','" + str + "');");
    }

    public final void g(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "json");
        if (getAdConfig().getPingV2().getEnabled()) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x9).a(str2, "handlePing " + this);
            }
            if (this.g0 == null) {
                this.g0 = new C3142ug(this.q, this.e0);
            }
            C3142ug c3142ug = this.g0;
            com.dev47apps.obsdroidcam.N.m18273ixm(c3142ug);
            c3142ug.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "json");
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C3090sg(c3142ug, str, null), 3, null);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x10).a(str3, "pings v2 is disabled " + this);
        }
        Hi hi = this.e0;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AppLovinMediationProvider.UNKNOWN, "priority");
            Map mapA = hi.a();
            mapA.put("errorCode", (short) 2257);
            mapA.put("trigger", AppLovinMediationProvider.UNKNOWN);
            mapA.put("retryCount", String.valueOf(0));
            AbstractC3272zg.a("PingFailed", mapA);
        }
        InterfaceC3064rg interfaceC3064rg = this.q;
        EnumC2796h6[] enumC2796h6Arr = EnumC2796h6.a;
        ((C3118ti) interfaceC3064rg).a("", -100, "Ping V2 is disabled from SDK config", System.currentTimeMillis(), 0);
    }

    public final void c(String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x9).c(str3, "sendTelemetryForAutoRedirectFraud " + this + " " + str + " " + str2);
        }
        HashMap map = new HashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            map.put("creativeId", creativeId);
        }
        map.put("trigger", str);
        String impressionId = getImpressionId();
        if (impressionId != null) {
            map.put("impressionId", impressionId);
        }
        map.put("adType", str2);
        a("BlockAutoRedirection", map);
    }

    public final void f(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "processUseCustomCloseRequest " + this + " " + z);
        }
        setUseCustomClose(z);
        U();
    }

    public final void i() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "completeFromInterActive " + this);
        }
        L4 l4 = this.Y0;
        if (l4 != null) {
            l4.g();
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "completeFromInterActive");
        }
    }

    public final void h() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "closeAll " + this);
        }
        InterfaceC3204x0 interfaceC3204x0 = this.n0;
        if (interfaceC3204x0 != null) {
            interfaceC3204x0.b();
        }
        x();
    }

    public final void c(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireViewableChange " + this + OinyKsWeRKQE.wOjjWis + z);
        }
        h("window.mraidview.broadcastEvent('viewableChange'," + z + ");");
    }

    public final void a(Bc bc, MotionEvent motionEvent, MotionEvent motionEvent2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bc, "movementGestureDetector");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "initialEvent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent2, "endEvent");
        if (!this.e && getRenderingConfig().getSupportedGestures().contains(4)) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).a(str, com.dev47apps.obsdroidcam.Fk.m17468fZsNJMl(" onScaleDetected\n " + motionEvent + " \n " + motionEvent2));
            }
            JSONArray jSONArray = new JSONArray();
            float f = 2;
            jSONArray.put(new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c((motionEvent2.getX(1) + motionEvent2.getX()) / f)), Integer.valueOf(N3.c((motionEvent2.getY(1) + motionEvent2.getY()) / f)))));
            h("window.imraidview.onGestureDetected('4', '" + jSONArray + "');");
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).c(str2, "Pinch gesture is disabled from config");
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho c(Fi fi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "it");
        fi.n();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void b(float f, float f2) {
        if (!this.o) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Touch End is disabled via enableTouchEnd API");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "onTouchEnd detected");
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(N3.c(f));
            jSONArray.put(N3.c(f2));
        } catch (JSONException e) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).a(str3, "Exception in onTouchEnd", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        h("window.imraidview.onGestureDetected('10', '" + jSONArray2 + "');");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:79:0x015b A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r6.equals("html5video") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0126, code lost:
    
        if (r6.equals("inlineVideo") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012b, code lost:
    
        if (r5.C == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012f, code lost:
    
        if (r5.R == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0131, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0132, code lost:
    
        r6 = r5.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0134, code lost:
    
        if (r6 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0136, code lost:
    
        r2 = com.inmobi.media.GestureDetectorOnGestureListenerC3222xi.i1;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(r2, "TAG");
        ((com.inmobi.media.C3239y9) r6).c(r2, "HTML5 video supported:" + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0151, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "supports " + this + " " + str);
        }
        boolean z = false;
        if (str != null) {
            switch (str.hashCode()) {
                case -1886160473:
                    if (str.equals("playVideo")) {
                        return true;
                    }
                    break;
                case -1647691422:
                    break;
                case -988153970:
                    if (str.equals("pingV2")) {
                        AdConfig.PingsV2Config pingV2 = getAdConfig().getPingV2();
                        InterfaceC3213x9 interfaceC3213x10 = this.i;
                        if (interfaceC3213x10 != null) {
                            String str3 = i1;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                            ((C3239y9) interfaceC3213x10).a(str3, "supports(pingV2) " + pingV2.getEnabled());
                        }
                        return pingV2.getEnabled();
                    }
                    break;
                case -315615134:
                    str.equals("streaming");
                    break;
                case -168584769:
                    if (str.equals("edge-to-edge")) {
                        if (getPlacementType() != 1) {
                            InterfaceC3213x9 interfaceC3213x11 = this.i;
                            if (interfaceC3213x11 != null) {
                                String str4 = i1;
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                                ((C3239y9) interfaceC3213x11).b(str4, "EDGE_TO_EDGE is only supported for fullscreen ads. supports(edge-to-edge) = false");
                            }
                            return false;
                        }
                        if (this.X0) {
                            InterfaceC3213x9 interfaceC3213x12 = this.i;
                            if (interfaceC3213x12 != null) {
                                String str5 = i1;
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
                                ((C3239y9) interfaceC3213x12).b(str5, "Ad is in Immersive mode. supports(edge-to-edge) = false");
                            }
                            return false;
                        }
                        Context context = getContext();
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
                        return N3.a(context);
                    }
                    break;
                case 886211909:
                    if (str.equals("openInlineInstaller")) {
                        return true;
                    }
                    break;
                case 1137617595:
                    if (str.equals("immersive")) {
                        return this.X0;
                    }
                    break;
                case 1509574865:
                    break;
                case 1511497695:
                    if (str.equals("hybridVideo") && getAdConfig().getHybridNative().getIsEnabled()) {
                        String maxSupportedPlayerVersion = getAdConfig().getHybridNative().getMaxSupportedPlayerVersion();
                        Hi hi = this.e0;
                        try {
                            AbstractC3071rn.a(maxSupportedPlayerVersion);
                            return true;
                        } catch (Ig e) {
                            if (hi != null) {
                                hi.a(e.a);
                            }
                        }
                    }
                    return false;
                case 1642189884:
                    if (str.equals("saveContent")) {
                        return true;
                    }
                    break;
                case 1772979069:
                    str.equals("redirectFraudDetection");
                    break;
            }
        }
        return false;
    }

    public final void c(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "evaluateScript " + this);
        }
        evaluateJavascript(str, null);
    }

    @Override // com.inmobi.media.Eh
    public final boolean c() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "canRedirectExternally Called");
        }
        if (getRenderingConfig().getAutoRedirectionEnforcement()) {
            return getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime();
        }
        return true;
    }

    public final void e(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "fireDetectAutoRedirectFraud " + this + " " + str);
        }
        h("window.mraidview.fireRedirectFraudBeacon('" + str + "')");
    }

    public final void c(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "callback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "blob");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str4 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            ((C3239y9) interfaceC3213x9).a(str4, "retrievedBlob");
        }
        a(str, str2 + "(" + str3 + ");");
    }

    public final void e(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "processDisableCloseRegionRequest " + this + " " + z);
        }
        this.K = z;
        U();
    }

    public final void c(int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "showPodAdAtIndex " + this + " " + i);
        }
        if (this.J == EnumC2814ho.VISIBLE && this.n0 != null && !this.N.get()) {
            InterfaceC3204x0 interfaceC3204x0 = this.n0;
            if (interfaceC3204x0 != null) {
                interfaceC3204x0.a(i, this, getFullScreenActivity());
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).b(str2, "Cannot show index pod ad as the current ad is not viewable");
        }
        b(false);
    }

    public static final Kk b(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        return new Kk(gestureDetectorOnGestureListenerC3222xi.getAdConfig().getRendering().getScrollThrottleInterval());
    }

    public final void a(float f, float f2) {
        if (!this.p) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).c(str, "Touch Begin is disabled via enableTouchBegin API");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "onTouchBegin detected");
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(N3.c(f));
            jSONArray.put(N3.c(f2));
        } catch (JSONException e) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x11).a(str3, "Exception in onTouchBegin", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        h("window.imraidview.onGestureDetected('9', '" + jSONArray2 + "');");
    }

    public void b() throws JSONException {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "destroyContainer " + this);
        }
        k();
        this.k.b(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.vD
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return GestureDetectorOnGestureListenerC3222xi.a((com.inmobi.media.Fi) obj);
            }
        });
        removeAllViews();
        AdConfig.OmidConfig omidConfig = getAdConfig().getViewability().getOmidConfig();
        if (this.p0 && omidConfig.isOmidEnabled()) {
            Rf.a.getClass();
            if (Omid.isActive()) {
                new Ci(this, omidConfig.getWebViewRetainTime()).a();
                return;
            }
        }
        super.destroy();
    }

    public final void c(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        if (getLandingPageConfig().getEnableOnLpLifeCycleEvent()) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).a(str, "onLpLifeCycleEvent " + this);
            }
            h("window.imraid.broadcastEvent('onLpLifeCycleEvent', " + jSONObject + ");");
        }
    }

    public final void c(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "sourceView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "targetId");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "fireShowWebViewSuccess " + this);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", str);
        gestureDetectorOnGestureListenerC3222xi.h("window.imraidview.broadcastEvent('webViewShown'," + jSONObject + ");");
    }

    @Override // com.inmobi.media.D2
    public final C2801hb d() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C3178w0 c3178w0;
        C3178w0 c3178w1;
        C3178w0 c3178w2;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str6 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "TAG");
            ((C3239y9) interfaceC3213x9).a(str6, "initLandingPageHandler " + this);
        }
        boolean z = this.e;
        String str7 = this.f;
        boolean cctEnabled = getAdConfig().getCctEnabled();
        boolean partialTabsEnabled = getAdConfig().getPartialTabsEnabled();
        Bi bi = this.h;
        C2827ib c2827ib = new C2827ib(z, str7, cctEnabled, partialTabsEnabled, bi != null ? bi.m : null);
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, heJnkK.JnpZ);
        C2833ii c2833ii = this.V0;
        C2930mb c2930mb = null;
        C2937mi c2937mi = this.U0;
        if (!this.e) {
            Bi bi2 = this.h;
            long j = (bi2 == null || (c3178w2 = bi2.a) == null) ? 0L : c3178w2.a;
            String impressionId = getImpressionId();
            String str8 = impressionId == null ? "" : impressionId;
            Bi bi3 = this.h;
            if (bi3 == null || (c3178w1 = bi3.a) == null || (str = c3178w1.f) == null) {
                str = "";
            }
            if (bi3 == null || (c3178w0 = bi3.a) == null || (str2 = c3178w0.e) == null) {
                str2 = "";
            }
            if (bi3 == null || (str3 = bi3.b) == null) {
                str3 = "";
            }
            if (bi3 == null || (str4 = bi3.f) == null) {
                str4 = "";
            }
            c2930mb = new C2930mb(j, str8, str, str2, str3, str4, (bi3 == null || (str5 = bi3.d) == null) ? "" : str5, bi3 != null ? bi3.h : false, this.f);
        }
        return new C2801hb(context, c2827ib, c2833ii, c2937mi, this, c2930mb, this.i, new WeakReference(this));
    }

    public static final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, byte[] bArr, WatermarkData watermarkData) {
        InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "adding overlay to renderview");
        }
        Context context = gestureDetectorOnGestureListenerC3222xi.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        FrameLayout frameLayoutA = AbstractC3280zo.a(context, bArr, watermarkData.getAlpha());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(frameLayoutA, "overlayLayout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (gestureDetectorOnGestureListenerC3222xi.getParent() != null) {
            ViewParent parent = gestureDetectorOnGestureListenerC3222xi.getParent();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).addView(frameLayoutA, 0);
        }
        gestureDetectorOnGestureListenerC3222xi.getViewableAd().a(frameLayoutA, FriendlyObstructionPurpose.NOT_VISIBLE);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = gestureDetectorOnGestureListenerC3222xi.d0;
        if (onGlobalLayoutListener != null) {
            gestureDetectorOnGestureListenerC3222xi.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            gestureDetectorOnGestureListenerC3222xi.d0 = null;
        }
    }

    public final void b(Tf tf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "handle orientationChange " + this + " " + tf);
        }
        a(Uf.a(tf));
    }

    public final void b(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x9).a(str3, "processMediaPlaybackRequest " + this);
        }
        if (this.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.i;
            if (interfaceC3213x10 != null) {
                String str4 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                ((C3239y9) interfaceC3213x10).b(str4, "Media playback is not allowed after unload! Ignoring request ...");
                return;
            }
            return;
        }
        if (1 != this.b) {
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                String str5 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
                ((C3239y9) interfaceC3213x11).b(str5, "Media playback is only supported on full screen ads! Ignoring request ...");
                return;
            }
            return;
        }
        Activity activity = (Activity) this.u.get();
        if (activity == null) {
            InterfaceC3213x9 interfaceC3213x12 = this.i;
            if (interfaceC3213x12 != null) {
                String str6 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "TAG");
                ((C3239y9) interfaceC3213x12).b(str6, "Media playback is  not allowed before it is visible! Ignoring request ...");
            }
            a(str, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
            return;
        }
        Jc jc = this.B;
        if (jc != null) {
            jc.a(activity, str2);
        }
    }

    public final void a(String str, String str2, boolean z) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        Exception exc;
        Activity activity;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "templateInfoStr");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                try {
                    String str3 = i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                    ((C3239y9) interfaceC3213x9).a(str3, "report - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
                } catch (Exception e) {
                    exc = e;
                    gestureDetectorOnGestureListenerC3222xi = this;
                }
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(getAdType(), "int") && Build.VERSION.SDK_INT >= 29 && (activity = (Activity) this.u.get()) != null) {
                InterfaceC1049p2 interfaceC1049p2 = F0.a;
                try {
                    F0.a(activity, this, str, z, jSONObject, this.R0);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    gestureDetectorOnGestureListenerC3222xi = this;
                }
            } else {
                gestureDetectorOnGestureListenerC3222xi = this;
                try {
                    InterfaceC1049p2 interfaceC1049p3 = F0.a;
                    F0.a(gestureDetectorOnGestureListenerC3222xi, this, str, z, jSONObject, gestureDetectorOnGestureListenerC3222xi.R0);
                    return;
                } catch (Exception e3) {
                    e = e3;
                }
            }
        } catch (Exception e4) {
            e = e4;
            gestureDetectorOnGestureListenerC3222xi = this;
        }
        exc = e;
        InterfaceC3213x9 interfaceC3213x10 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x10 != null) {
            String str4 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            ((C3239y9) interfaceC3213x10).a(str4, "issue wile reporting ad", exc);
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho b(Fi fi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "it");
        fi.n();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void b(int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "loadPodAd " + this);
        }
        if (this.J == EnumC2814ho.VISIBLE && this.n0 != null && !this.N.get()) {
            InterfaceC3204x0 interfaceC3204x0 = this.n0;
            if (interfaceC3204x0 != null) {
                interfaceC3204x0.a(i, this);
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).b(str2, "Cannot load index pod ad as the current ad is not viewable");
        }
        a(false);
    }

    public final void a(MotionEvent motionEvent) {
        Bc bc;
        if (this.e && !this.V) {
            this.V = true;
            SparseArray sparseArray = InMobiAdActivity.t;
            g1.getClass();
            JSONObject jSONObjectA = C2705di.a("IN_CUSTOM_BROWSER", "onInteraction");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObjectA, "jsonObject");
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = InMobiAdActivity.u;
            if (gestureDetectorOnGestureListenerC3222xi != null) {
                gestureDetectorOnGestureListenerC3222xi.c(jSONObjectA);
            }
        }
        if (this.b == 1 && (bc = this.z0) != null) {
            bc.a(motionEvent);
        }
        this.A0.onTouchEvent(motionEvent);
    }

    public final void b(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "fireNextAdShowComplete " + this);
        }
        String str2 = "window.imraidview.broadcastEvent('adShowSuccess'," + z + ");";
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x10).a(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        h(str2);
    }

    public final void b(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "creativeType " + this + " " + str);
        }
        this.G0 = str;
    }

    public final void a(AbstractC3274zi abstractC3274zi) {
        WatermarkData watermarkData;
        AdQualityControl adQualityControl;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "initialize " + this);
        }
        int i = Build.VERSION.SDK_INT;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.T0, "htmlUrl")) {
            getSettings().setMixedContentMode(2);
        }
        N();
        this.x = abstractC3274zi;
        ViewParent parent = getParent();
        this.w = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        setBackgroundColor(getRenderingConfig().getWebviewBackgroundColor());
        String url = getMraidConfig().getUrl();
        int maxRetries = getMraidConfig().getMaxRetries();
        int retryInterval = getMraidConfig().getRetryInterval();
        long expiry = getMraidConfig().getExpiry();
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        Dc dc = new Dc(url, maxRetries, retryInterval, expiry, interfaceC3213x10);
        if (url != null) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new Cc(dc, null), 3, null);
        } else if (interfaceC3213x10 != null) {
            String str2 = dc.f;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).b(str2, "MRAID Js Url provided is invalid.");
        }
        setImportantForAccessibility(2);
        setScrollable(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(getAdConfig().getRendering().getEnableDomStorage());
        getSettings().setGeolocationEnabled(true);
        e();
        if (this.e && getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setWebChromeClient(this.e1);
        if (!this.e) {
            Ha ha = new Ha(this.b, this);
            InterfaceC3213x9 interfaceC3213x11 = this.i;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC3213x11, "logger");
                ha.c = interfaceC3213x11;
            }
            addJavascriptInterface(ha, "sdkController");
        }
        this.B = new Jc(this, this.i);
        this.I0 = new M0(getAdConfig().getAdQuality(), this.i);
        if (i >= 29) {
            Di di = new Di(this.i, this.e0);
            Object value = AbstractC3184w6.c.getValue();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(value, "getValue(...)");
            setWebViewRenderProcessClient((ExecutorService) value, di);
        }
        C2971o0 c2971o0 = this.l;
        if (c2971o0 != null && (adQualityControl = c2971o0.n) != null) {
            M0 m0 = this.I0;
            if (m0 == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("adQualityManager");
                m0 = null;
            }
            m0.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityControl, "adQualityControl");
            m0.a("adQuality session setup");
            if (!m0.a.getEnabled()) {
                m0.a("config kill switch while setup - false. ad quality will skip");
            } else if (m0.c.get()) {
                m0.a("session already started. skip");
            } else {
                m0.a("verifying control flags");
                String beacon = adQualityControl.getBeacon();
                if (beacon != null && beacon.length() == 0) {
                    m0.a("no beacon received. aborting...");
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = F0.e;
                    if (interfaceC2206gwGPDjtfZsNJM != null) {
                        AbstractC2145VOXoBRSAa.m25056EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, new CancellationException("Shutdown"));
                    }
                    F0.e = null;
                    m0.a("session end - cleanup");
                    m0.g = null;
                    m0.f.clear();
                    m0.c.set(false);
                    m0.d.set(false);
                    m0.a("ad quality session is already in progress. skipping...");
                } else {
                    m0.g = adQualityControl;
                }
            }
        }
        C2971o0 c2971o1 = this.l;
        if (c2971o1 != null && (watermarkData = c2971o1.m) != null) {
            setWatermark(watermarkData);
        }
        C2971o0 c2971o2 = this.l;
        if (c2971o2 != null ? com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2971o2.l, Boolean.TRUE) : false) {
            l();
        }
    }

    public final void d(JSONObject jSONObject) {
        short s;
        final String strOptString = jSONObject.optString("errorCode");
        Object objA = P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.GD
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Short.valueOf(GestureDetectorOnGestureListenerC3222xi.m(strOptString));
            }
        });
        if (C0227Gf.m17579puWeUzyhK(objA)) {
            short sShortValue = ((Number) objA).shortValue();
            Hi hi = this.e0;
            if (hi != null) {
                Map mapA = hi.a();
                switch (sShortValue) {
                    case 101:
                        s = 2261;
                        break;
                    case 102:
                        s = 2262;
                        break;
                    case 103:
                        s = 2263;
                        break;
                    case 104:
                        s = 2267;
                        break;
                    case 105:
                        s = 2266;
                        break;
                    case 106:
                        s = 2265;
                        break;
                    case 107:
                        s = 2264;
                        break;
                    default:
                        switch (sShortValue) {
                            case MRAID_ERROR_VALUE:
                                s = 2268;
                                break;
                            case INVALID_IFA_STATUS_VALUE:
                                s = 2269;
                                break;
                            case 303:
                                s = 2270;
                                break;
                            case AD_EXPIRED_VALUE:
                                s = 2271;
                                break;
                            case MRAID_BRIDGE_ERROR_VALUE:
                                s = 2272;
                                break;
                            case 306:
                                s = 2273;
                                break;
                            case 307:
                                s = 2274;
                                break;
                            case 308:
                                s = 2275;
                                break;
                            case ASSET_FAILED_TO_DELETE_VALUE:
                                s = 2276;
                                break;
                            case AD_HTML_FAILED_TO_LOAD_VALUE:
                                s = 2277;
                                break;
                            case MRAID_JS_CALL_EMPTY_VALUE:
                                s = 2278;
                                break;
                            case DEEPLINK_OPEN_FAILED_VALUE:
                                s = 2280;
                                break;
                            case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                                s = 2281;
                                break;
                            default:
                                s = sShortValue;
                                break;
                        }
                        break;
                }
                mapA.put("errorCode", Short.valueOf(s));
                long j = hi.c;
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("CompanionWebViewLoadFailed", mapA, EnumC3276zk.SDK);
            }
        }
    }

    public final void b(String str, String str2, String str3) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str4 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            ((C3239y9) interfaceC3213x9).a(str4, "onUserLandingInitialized " + this + " isInAppBrowser: " + this.e);
        }
        h("window.imraid.broadcastEvent('onUserLandingInitialized');");
        if (str2 == null) {
            return;
        }
        a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
    }

    public final void b(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onCTLifeCycleEvent " + this);
        }
        h("window.imraid.broadcastEvent('onCTLifeCycleEvent', " + jSONObject + ");");
    }

    public final void b(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, wpHIHuNE.bZXZ);
            ((C3239y9) interfaceC3213x9).a(str2, MQgzfL.hZDSUIldlhVCz + this);
        }
        getListener().a(this, str, map);
    }

    public final void b(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "sourceView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "targetId");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "fireLoadWebViewSuccess " + this);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", str);
        Hi hi = this.e0;
        jSONObject.put("latency", hi != null ? hi.h : 0L);
        gestureDetectorOnGestureListenerC3222xi.h("window.imraidview.broadcastEvent('webViewLoaded', " + jSONObject + ");");
    }

    public final void k(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        Hi hi = this.e0;
        if (hi != null) {
            hi.b();
        }
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "loadUrlInWebView " + this);
        }
        this.Q = false;
        if (this.N.get()) {
            return;
        }
        loadUrl(str);
    }

    public static final void d(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        try {
            if (gestureDetectorOnGestureListenerC3222xi.N.get()) {
                return;
            }
            String str2 = "javascript:try{" + str + "}catch(e){}";
            InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
            if (interfaceC3213x9 != null) {
                String str3 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x9).a(str3, "Injecting javascript");
            }
            gestureDetectorOnGestureListenerC3222xi.c(str2);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x10 = gestureDetectorOnGestureListenerC3222xi.i;
            if (interfaceC3213x10 != null) {
                String str4 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
                ((C3239y9) interfaceC3213x10).b(str4, "SDK encountered an unexpected error injecting JavaScript in the Ad container; " + e.getMessage());
            }
        }
    }

    public final void d(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "errorCode");
        if (this.P0) {
            InterfaceC3213x9 interfaceC3213x9 = this.i;
            if (interfaceC3213x9 != null) {
                String str2 = i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x9).a(str2, "fireAdFailed " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        this.D0 = true;
        Hi hi = this.e0;
        if (hi != null) {
            Map mapA = hi.a();
            long j = hi.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = hi.a("FireAdFailed");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        getListener().a(this, str);
    }

    public static String d(int i) {
        return "SDK_" + i;
    }

    public final void a(RelativeLayout relativeLayout) {
        Mf mf;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "adBackgroundView");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HtmlVideoPlayer", "inflateVideoPlayer " + this);
        }
        D8 d8 = this.Z0;
        if (d8 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "parentView");
            if (d8.g.get()) {
                return;
            }
            InterfaceC3213x9 interfaceC3213x10 = d8.c;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).b("HybridVideoPlayerHandler", "Inflate called");
            }
            if (d8.i && (mf = d8.p) != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "parentView");
                InterfaceC3213x9 interfaceC3213x11 = mf.g;
                if (interfaceC3213x11 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
                    ((C3239y9) interfaceC3213x11).c("Mf", "startOmidSession");
                }
                Oe oe = mf.e;
                if (oe != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "adView");
                    if (oe.c == null) {
                        InterfaceC3213x9 interfaceC3213x12 = oe.b;
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(AbstractC2739f1.f, "Failed to registerAdView. adSession is null");
                        }
                    } else {
                        InterfaceC3213x9 interfaceC3213x13 = oe.b;
                        if (interfaceC3213x13 != null) {
                            ((C3239y9) interfaceC3213x13).a(AbstractC2739f1.f, "registerAdView");
                        }
                        X4.a(oe.a, new Z0(oe, relativeLayout, null));
                    }
                }
                Oe oe2 = mf.e;
                if (oe2 != null) {
                    if (oe2.c == null) {
                        InterfaceC3213x9 interfaceC3213x14 = oe2.b;
                        if (interfaceC3213x14 != null) {
                            ((C3239y9) interfaceC3213x14).a(AbstractC2739f1.f, "Failed to startAdSession. adSession is null");
                        }
                    } else {
                        InterfaceC3213x9 interfaceC3213x15 = oe2.b;
                        if (interfaceC3213x15 != null) {
                            ((C3239y9) interfaceC3213x15).a(AbstractC2739f1.f, "startAdSession");
                        }
                        X4.a(oe2.a, new C2662c1(oe2, null));
                    }
                }
            }
            d8.k.a(relativeLayout);
            d8.k.e();
            d8.o = true;
        }
    }

    public final void a(EnumC3212x8 enumC3212x8, Object obj) {
        if (obj instanceof String) {
            obj = "'" + obj + "'";
        }
        String str = "window.imraid.broadcastEvent('" + enumC3212x8.a + "', " + obj + NSeizlmZ.uAJxveJrRaSaQQ;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).b(str2, "fireHtmlVideoEvents: " + str);
        }
        h(str);
    }

    public final void a(HashMap map) {
        Mf mf;
        Oe oe;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        getListener().a(map);
        D8 d8 = this.Z0;
        if (d8 == null || (mf = d8.p) == null || (oe = mf.e) == null) {
            return;
        }
        oe.a(InteractionType.CLICK);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "it");
        SparseArray sparseArray = InMobiAdActivity.t;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = InMobiAdActivity.u;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.c(jSONObject);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        SparseArray sparseArray = InMobiAdActivity.t;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = InMobiAdActivity.u;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.b(str, map);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(com.inmobi.media.ads.network.common.model.Ad ad) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, hMPwF.gXszavcORGJa);
            ((C3239y9) interfaceC3213x9).c(str, "initContextualData " + this);
        }
        this.Y0 = new L4(ad != null ? ad.getContextData() : null, this.a0);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Fi fi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "it");
        fi.b();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(String str, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        if (!z) {
            k(str);
            return;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "loadHtmlUrl: prefetching URL content before WebView load");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Hi hi = this.e0;
        if (hi != null) {
            Map mapA = hi.a();
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("HtmlUrlPrefetchStarted", mapA, EnumC3276zk.SDK);
        }
        this.z = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2989oi(str, this, jElapsedRealtime, null), 3, null);
    }

    @Override // com.inmobi.media.Eh
    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mraidApi");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "sendFraudBeaconAndTelemetryEvent " + this);
        }
        e(str);
        String adType = getAdType();
        if (adType == null) {
            adType = "banner";
        }
        c(str, adType);
    }

    public final void a(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireNextAdLoadComplete " + this);
        }
        String str2 = "window.imraidview.broadcastEvent('adLoadSuccess'," + z + ");";
        InterfaceC3213x9 interfaceC3213x10 = this.i;
        if (interfaceC3213x10 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x10).c(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        h(str2);
    }

    public final void a(int i, int i2) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireSizeChanged " + this + " w-" + i + " h-" + i2);
        }
        h("window.mraidview.broadcastEvent('sizeChange'," + i + "," + i2 + ");");
    }

    public final void a(int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "fireOrientationChange " + this + " " + i);
        }
        h("window.imraid.broadcastEvent('orientationChange','" + i + "');");
    }

    public final void a(String str, JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "message");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "fireError " + this + " - " + jSONObject);
        }
        h("window.imraidview.broadcastEvent('error','" + jSONObject + "', '" + str + "');");
        d(jSONObject);
    }

    public final void a(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str4 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "TAG");
            ((C3239y9) interfaceC3213x9).a(str4, "fireError " + this + " - " + str2 + " - " + str3);
        }
        if (str == null || str3 == null) {
            return;
        }
        a(str, "broadcastEvent('error',\"" + str2 + "\", \"" + str3 + "\")");
    }

    public final void a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "callback");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str3 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            ((C3239y9) interfaceC3213x9).a(str3, "fireJavaScriptCallback " + this);
        }
        if (str == null) {
            return;
        }
        h(str + "." + str2);
    }

    public final void a(String str, HashMap map) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).a(str2, "processTelemetryEvent " + this);
        }
        getListener().a(str, map);
    }

    public void a(Vf vf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vf, "orientationProperties");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "setOrientationProperties " + this);
        }
        this.H0 = vf;
        Y();
    }

    public static final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        gestureDetectorOnGestureListenerC3222xi.getListener().j(gestureDetectorOnGestureListenerC3222xi);
    }

    @Override // com.inmobi.media.Wf
    public final void a(Tf tf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onOrientationUpdate " + this);
        }
    }

    public final void a(Tf tf, Vo vo) {
        JSONObject jSONObjectA;
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "fireOnSafeAreaChanged " + this);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vo, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        try {
            vo.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
            Uo uo = (Uo) vo.a.get(tf);
            if (uo != null) {
                jSONObjectA = uo.a();
                jSONObjectA.put("orientation", Uf.a(tf));
            } else {
                jSONObjectA = null;
            }
        } catch (Exception unused) {
        }
        h("window.imraid.broadcastEvent('onSafeAreaChange', " + jSONObjectA + ")");
    }

    public final boolean a(JsResult jsResult) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "shouldRenderPopup " + this);
        }
        if (getRenderingConfig().getShouldRenderPopup()) {
            return true;
        }
        jsResult.cancel();
        w();
        return false;
    }

    @Override // com.inmobi.media.Eh
    public final boolean a() {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "hasUserInteracted " + getViewTouchTimestamp() + " " + getRenderingConfig().getUserTouchResetTime());
        }
        if (!getRenderingConfig().getAutoRedirectionEnforcement() || this.m0) {
            return true;
        }
        return getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime();
    }

    public final void a(Exception exc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exc, "e");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "handlePingException " + this, exc);
        }
        InterfaceC3064rg interfaceC3064rg = this.q;
        EnumC2796h6[] enumC2796h6Arr = EnumC2796h6.a;
        ((C3118ti) interfaceC3064rg).a("", -107, "Ping exception occurred", System.currentTimeMillis(), 0);
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC3109t9.a(exc);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, SqRlGGiSd.xLgNEuWz);
        }
        gestureDetectorOnGestureListenerC3222xi.getListener().a(gestureDetectorOnGestureListenerC3222xi, z);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(boolean z, short s) {
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).c(str, "fireRenderProcessGoneTelemetry");
        }
        Hi hi = this.e0;
        if (hi != null) {
            hi.a(z, s);
        }
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "sourceView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "targetId");
        InterfaceC3213x9 interfaceC3213x9 = this.i;
        if (interfaceC3213x9 != null) {
            String str2 = i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x9).c(str2, "fireDestroyWebViewSuccess " + this);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", str);
        gestureDetectorOnGestureListenerC3222xi.h("window.imraidview.broadcastEvent('destroyWebView'," + jSONObject + ");");
    }
}
