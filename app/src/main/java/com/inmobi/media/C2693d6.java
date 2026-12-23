package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.webkit.CookieManager;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C2693d6;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.d6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2693d6 extends D2 implements Eh {
    public long b;
    public final String c;
    public final String d;
    public final String e;
    public final InterfaceC1907DjtfZs f;
    public final InterfaceC3213x9 g;
    public C2667c6 h;
    public final String i;
    public C2904lb j;
    public boolean k;
    public boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2693d6(Context context, long j, String str, String str2, String str3, InterfaceC1907DjtfZs interfaceC1907DjtfZs, InterfaceC3213x9 interfaceC3213x9) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "placementType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "impressionId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "creativeId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onLpLifecycleEvent");
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = interfaceC1907DjtfZs;
        this.g = interfaceC3213x9;
        this.i = C2693d6.class.getSimpleName();
        setImportantForAccessibility(2);
        getSettings().setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        e();
        if (getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2693d6 c2693d6) {
        InterfaceC2641b6 interfaceC2641b6;
        ViewParent parent = c2693d6.getParent();
        Y5 y5 = parent instanceof Y5 ? (Y5) parent : null;
        if (y5 != null && (interfaceC2641b6 = y5.d) != null) {
            C c = ((U8) interfaceC2641b6).a.b;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c instanceof GestureDetectorOnGestureListenerC3222xi ? (GestureDetectorOnGestureListenerC3222xi) c : null;
            if (gestureDetectorOnGestureListenerC3222xi != null) {
                gestureDetectorOnGestureListenerC3222xi.D();
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    private final AdConfig getAdConfig() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
    }

    private final AdConfig.RenderingConfig getRenderingConfig() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getRendering();
    }

    @Override // com.inmobi.media.Eh
    public final boolean c() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        return !getRenderingConfig().getAutoRedirectionEnforcement() || ((getViewTouchTimestamp() > (-1L) ? 1 : (getViewTouchTimestamp() == (-1L) ? 0 : -1)) != 0 && ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) > getRenderingConfig().getUserTouchResetTime() ? 1 : ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) == getRenderingConfig().getUserTouchResetTime() ? 0 : -1)) < 0);
    }

    @Override // com.inmobi.media.D2
    public final C2801hb d() {
        C2827ib c2827ib = new C2827ib(true, null, getAdConfig().getCctEnabled(), 18);
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        return new C2801hb(context, c2827ib, null, this, null, this.g, 140);
    }

    public final void e() {
        C2667c6 c2667c6 = new C2667c6("IN_CUSTOM_EXPAND", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.dv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2693d6.a(this.f18864hKqkFVOX);
            }
        }, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ev
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C2693d6.a(this.f18964hKqkFVOX, (JSONObject) obj);
            }
        }, new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.fv
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return C2693d6.a(this.f19026hKqkFVOX, (String) obj, (Map) obj2);
            }
        }, this.g, null, 0L);
        setWebViewClient(c2667c6);
        this.h = c2667c6;
    }

    public final C2904lb getLandingPageTelemetryControlInfo() {
        return this.j;
    }

    @Override // com.inmobi.media.Eh
    public long getViewTouchTimestamp() {
        return this.b;
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "data");
        super.loadData(str, str2, str3);
        C2667c6 c2667c6 = this.h;
        if (c2667c6 != null) {
            c2667c6.d = true;
        }
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        super.loadUrl(str);
        C2667c6 c2667c6 = this.h;
        if (c2667c6 != null) {
            c2667c6.d = true;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.l) {
            this.l = true;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f;
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            interfaceC1907DjtfZs.invoke(C2705di.a("IN_CUSTOM_EXPAND", "onScroll"));
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (!this.k) {
            this.k = true;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.f;
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            interfaceC1907DjtfZs.invoke(C2705di.a("IN_CUSTOM_EXPAND", "onInteraction"));
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setLandingPageTelemetryControlInfo(C2904lb c2904lb) {
        this.j = c2904lb;
        C2667c6 c2667c6 = this.h;
        if (c2667c6 != null) {
            c2667c6.k = c2904lb;
            c2667c6.l = new C2852jb(c2904lb, c2667c6);
        }
    }

    public void setViewTouchTimestamp(long j) {
        this.b = j;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2693d6 c2693d6, JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "it");
        c2693d6.f.invoke(jSONObject);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2693d6 c2693d6, String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        ViewParent parent = c2693d6.getParent();
        Y5 y5 = parent instanceof Y5 ? (Y5) parent : null;
        if (y5 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
            InterfaceC2641b6 interfaceC2641b6 = y5.d;
            if (interfaceC2641b6 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
                C c = ((U8) interfaceC2641b6).a.b;
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c instanceof GestureDetectorOnGestureListenerC3222xi ? (GestureDetectorOnGestureListenerC3222xi) c : null;
                if (gestureDetectorOnGestureListenerC3222xi != null) {
                    gestureDetectorOnGestureListenerC3222xi.b(str, map);
                }
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.Eh
    public final boolean a() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.i, "TAG");
        return !getRenderingConfig().getAutoRedirectionEnforcement() || ((getViewTouchTimestamp() > (-1L) ? 1 : (getViewTouchTimestamp() == (-1L) ? 0 : -1)) != 0 && ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) > getRenderingConfig().getUserTouchResetTime() ? 1 : ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) == getRenderingConfig().getUserTouchResetTime() ? 0 : -1)) < 0);
    }

    @Override // com.inmobi.media.Eh
    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        HashMap map = new HashMap();
        map.put("creativeId", this.e);
        map.put("trigger", str);
        map.put("impressionId", this.d);
        map.put("adType", this.c);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("BlockAutoRedirection", map, EnumC3276zk.SDK);
    }
}
