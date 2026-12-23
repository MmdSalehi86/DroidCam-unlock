package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Wo implements Ro {
    public static final WeakHashMap g = new WeakHashMap();
    public final To a;
    public final InterfaceC3213x9 b;
    public View c;
    public final ConcurrentHashMap d;
    public final WeakReference e;
    public Tf f;

    public Wo(Activity activity, To to, InterfaceC3213x9 interfaceC3213x9) {
        Window window;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(to, "windowInsetListener");
        this.a = to;
        this.b = interfaceC3213x9;
        this.d = new ConcurrentHashMap();
        WeakReference weakReference = new WeakReference(activity);
        this.e = weakReference;
        F5.a.getClass();
        if (!F5.w()) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
                return;
            }
            return;
        }
        Activity activity2 = (Activity) weakReference.get();
        View decorView = (activity2 == null || (window = activity2.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            this.c = decorView;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "startListeningToInsets");
            }
            WeakHashMap weakHashMap = g;
            Object so = weakHashMap.get(decorView);
            if (so == null) {
                so = new So(decorView);
                weakHashMap.put(decorView, so);
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "listener");
            ((So) so).a.add(this);
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler_INSTANCE", this + " created - " + weakHashMap.size());
            }
        }
    }

    public final void a(WindowInsets windowInsets) {
        try {
            Activity activity = (Activity) this.e.get();
            if (!this.a.a()) {
                InterfaceC3213x9 interfaceC3213x9 = this.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "listener is not interested in computing insets, skipping");
                    return;
                }
                return;
            }
            if (activity == null) {
                InterfaceC3213x9 interfaceC3213x10 = this.b;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).b("WindowInsetsHandler", "Activity is null, skipping safeArea computation");
                    return;
                }
                return;
            }
            Uo uoB = N3.a(activity) ? Oi.b(windowInsets) : Oi.a(windowInsets);
            Integer numF = R5.f();
            int iIntValue = numF != null ? numF.intValue() : R5.a(windowInsets);
            R5.a(Integer.valueOf(iIntValue));
            a(uoB, iIntValue);
        } catch (Error e) {
            InterfaceC3213x9 interfaceC3213x11 = this.b;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).b("WindowInsetsHandler", "Error in getting safeArea " + e.getMessage());
            }
        } catch (Exception e2) {
            InterfaceC3213x9 interfaceC3213x12 = this.b;
            if (interfaceC3213x12 != null) {
                ((C3239y9) interfaceC3213x12).a("WindowInsetsHandler", "Exception in getting safeArea", e2);
            }
        }
    }

    public final void a(Uo uo, int i) {
        Tf tfA = Uf.a(R5.g());
        Vo vo = (Vo) this.d.get(Integer.valueOf(i));
        if (vo == null) {
            vo = new Vo();
            this.d.put(Integer.valueOf(i), vo);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tfA, "orientation");
        Uo uo2 = (Uo) vo.a.get(tfA);
        if (uo2 != null && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uo, uo2)) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "SafeArea - Same value, no need to update");
            }
        } else {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("WindowInsetsHandler", "safeArea - New value, updating to KV store");
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tfA, "orientation");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo, "insets");
            vo.a.put(tfA, uo);
            ConcurrentHashMap concurrentHashMap = this.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(com.dev47apps.obsdroidcam.U4.m18932EcrQTnpuWeUzy(concurrentHashMap.size()));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((Vo) entry.getValue()).a());
            }
            R5.a(linkedHashMap);
        }
        if (this.f != tfA) {
            this.f = tfA;
            To to = this.a;
            Object obj = this.d.get(Integer.valueOf(i));
            com.dev47apps.obsdroidcam.N.m18273ixm(obj);
            to.a(tfA, (Vo) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Wo(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, To to, InterfaceC3213x9 interfaceC3213x9) {
        this((Activity) null, to, interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(to, "windowInsetListener");
        F5.a.getClass();
        if (!F5.w()) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
                return;
            }
            return;
        }
        this.c = gestureDetectorOnGestureListenerC3222xi;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler", "startListeningToInsets");
        }
        WeakHashMap weakHashMap = g;
        Object so = weakHashMap.get(gestureDetectorOnGestureListenerC3222xi);
        if (so == null) {
            so = new So(gestureDetectorOnGestureListenerC3222xi);
            weakHashMap.put(gestureDetectorOnGestureListenerC3222xi, so);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "listener");
        ((So) so).a.add(this);
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler_INSTANCE", this + " created - " + weakHashMap.size());
        }
    }

    public final void a() {
        View view = this.c;
        if (view != null) {
            WeakHashMap weakHashMap = g;
            So so = (So) weakHashMap.get(view);
            if (so != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "listener");
                so.a.remove(this);
                if (so.a.isEmpty()) {
                    so.a();
                    weakHashMap.remove(view);
                }
            }
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowInsetsHandler_INSTANCE", this + " destroy - " + weakHashMap.size());
            }
        }
        this.c = null;
        this.d.clear();
    }
}
