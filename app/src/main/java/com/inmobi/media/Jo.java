package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Jo {
    public final InterfaceC3213x9 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public Jo(InterfaceC3213x9 interfaceC3213x9) {
        this.a = interfaceC3213x9;
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        this.b.put(str, gestureDetectorOnGestureListenerC3222xi);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("SiblingWebViewManager", "Registered bridge for WebView ID: " + str);
        }
    }

    public final void b(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "action");
        ConcurrentHashMap concurrentHashMap = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((GestureDetectorOnGestureListenerC3222xi) entry.getValue()) instanceof Fi) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) ((Map.Entry) it.next()).getValue();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(gestureDetectorOnGestureListenerC3222xi, "null cannot be cast to non-null type com.inmobi.ads.containers.companions.RenderViewSibling");
            interfaceC1907DjtfZs.invoke((Fi) gestureDetectorOnGestureListenerC3222xi);
        }
    }

    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        this.b.remove(str);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("SiblingWebViewManager", "Unregistered bridge for WebView ID: " + str);
        }
    }

    public final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "action");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.b.get("default");
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            interfaceC1907DjtfZs.invoke(gestureDetectorOnGestureListenerC3222xi);
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(entry.getKey(), "default")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            interfaceC1907DjtfZs.invoke((GestureDetectorOnGestureListenerC3222xi) ((Map.Entry) it.next()).getValue());
        }
    }

    public final GestureDetectorOnGestureListenerC3222xi a(Yi yi, Context context, short s, C2971o0 c2971o0, AdConfig adConfig) {
        GestureDetectorOnGestureListenerC3222xi fi;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(yi, "route");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2971o0, "adMetaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adConfig, "adConfig");
        if (s == 0) {
            InterfaceC3213x9 interfaceC3213x9 = this.a;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("SiblingWebViewManager", "Creating standard WebView with ID: " + yi.b);
            }
            fi = new GestureDetectorOnGestureListenerC3222xi(context, c2971o0.o, c2971o0.p, c2971o0.q, c2971o0.r, 0L, c2971o0.s, c2971o0.t, yi, this, c2971o0, adConfig, 80);
        } else if (s == 1) {
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("SiblingWebViewManager", "Creating Sibling WebView with ID: " + yi.b);
            }
            fi = new Fi(context, c2971o0.o, c2971o0.t, C2971o0.a(c2971o0, null, 4194047), this, yi, adConfig);
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.a;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).b("SiblingWebViewManager", "Unsupported WebView type: " + ((int) s));
            }
            throw new IllegalArgumentException("Unsupported WebView type: " + ((int) s));
        }
        a(fi, yi.b);
        return fi;
    }
}
