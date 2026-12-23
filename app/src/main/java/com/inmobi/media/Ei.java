package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class Ei extends AbstractC3274zi {
    public final /* synthetic */ Fi a;
    public final /* synthetic */ Jo b;
    public final /* synthetic */ Yi c;

    public Ei(Fi fi, Jo jo, Yi yi) {
        this.a = fi;
        this.b = jo;
        this.c = yi;
    }

    public static final void a(Jo jo, Yi yi, Fi fi, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        String str = yi.a;
        jo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) jo.b.get(str);
        if (gestureDetectorOnGestureListenerC3222xi2 == null) {
            InterfaceC3213x9 logger = fi.getLogger();
            if (logger != null) {
                ((C3239y9) logger).b(fi.m1, "Source RenderView not found for id: " + yi.a);
                return;
            }
            return;
        }
        Integer numA = gestureDetectorOnGestureListenerC3222xi.getWvStateMachine().a(3);
        if (numA != null) {
            int iIntValue = numA.intValue();
            InterfaceC3213x9 logger2 = fi.getLogger();
            if (logger2 != null) {
                ((C3239y9) logger2).b(fi.m1, "Failed to transition to FIRE_AD_FAILED state: " + iIntValue);
            }
            gestureDetectorOnGestureListenerC3222xi2.a("loadWebView", Oi.a(gestureDetectorOnGestureListenerC3222xi.getRoute().b, iIntValue));
        }
    }

    public static final void b(Jo jo, Yi yi, Fi fi, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) throws JSONException {
        String str = yi.a;
        jo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) jo.b.get(str);
        if (gestureDetectorOnGestureListenerC3222xi2 == null) {
            InterfaceC3213x9 logger = fi.getLogger();
            if (logger != null) {
                ((C3239y9) logger).b(fi.m1, "Source RenderView not found for id: " + yi.a);
                return;
            }
            return;
        }
        Integer numA = gestureDetectorOnGestureListenerC3222xi.getWvStateMachine().a(2);
        if (numA == null) {
            fi.b(gestureDetectorOnGestureListenerC3222xi2, yi.b);
            return;
        }
        int iIntValue = numA.intValue();
        InterfaceC3213x9 logger2 = fi.getLogger();
        if (logger2 != null) {
            ((C3239y9) logger2).b(fi.m1, "Failed to transition to FIRE_AD_READY state: " + iIntValue);
        }
        gestureDetectorOnGestureListenerC3222xi2.a("loadWebView", Oi.a(gestureDetectorOnGestureListenerC3222xi.getRoute().b, iIntValue));
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void c() {
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void e(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().e(adRenderView);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void f(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void g(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void h(final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        final Jo jo = this.b;
        final Yi yi = this.c;
        final Fi fi = this.a;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ṢïឥÝᖈh㷄ôዔKᥝÏ㐅Â㾹qⴻÍ㰈kრFᐅV㬘çᥧOẕÕ㶣ØኒX㪮Þ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.inmobi.media.Ei.b(jo, yi, fi, gestureDetectorOnGestureListenerC3222xi);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void i(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void j(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().j(adRenderView);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, final boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        final Fi fi = this.a;
        final Yi yi = this.c;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㵚uㅊWចõ㑑eⅫUርÈゅÉᣌÚ㦉z㜧ûពyᭇÅ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ei.a(fi, yi, z);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void b(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().b(adRenderView);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(Fk fk) {
        AbstractC3274zi listener;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fk, "telemetryOnAdImpression");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(fk);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "errorCode");
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        final Jo jo = this.b;
        final Yi yi = this.c;
        final Fi fi = this.a;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ሚÊ㠻ÜᠼÆⱏª㛣º㜺E㺛c㓏rኣîᗶQ㼱øᔹTᛃnᴞÌᓿp㻴u㪘WᡯõᑞeṜUᠦÈ㕅ÉᆅÚ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ei.a(jo, yi, fi, gestureDetectorOnGestureListenerC3222xi);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.a(map);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(String str, HashMap map) {
        AbstractC3274zi listener;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "kv");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(str, map);
    }

    @Override // com.inmobi.media.AbstractC3274zi, com.inmobi.media.InterfaceC3277zl
    public final void a() {
        AbstractC3274zi listener;
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a();
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, str, map);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(Z1 z1) {
        AbstractC3274zi listener;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z1, "audioStatusInternal");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(z1);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(boolean z) {
        AbstractC3274zi listener;
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(z);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(String str) {
        AbstractC3274zi listener;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "data");
        GestureDetectorOnGestureListenerC3222xi adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(str);
    }

    public static final void a(Fi fi, Yi yi, boolean z) {
        if (fi.getWvStateMachine().a(4) != null) {
            fi.a("loadWebView", Oi.a(yi.b, 307));
        }
        GestureDetectorOnGestureListenerC3222xi adRenderView = fi.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, z);
        }
    }
}
