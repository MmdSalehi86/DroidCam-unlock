package com.inmobi.media;

import android.view.View;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.y7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3237y7 {
    public static final C3159v7 k = new C3159v7();
    public final byte a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final InterfaceC3213x9 f;
    public R8 g;
    public C2643b8 h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final C3185w7 j = new C3185w7(this);

    public C3237y7(byte b, String str, int i, int i2, int i3, InterfaceC3213x9 interfaceC3213x9) {
        this.a = b;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = interfaceC3213x9;
    }

    public final void a(View view) {
        R8 r8;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "stopTrackingForImpression");
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, "video") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, "audio") || (r8 = this.g) == null) {
            return;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        r8.a.remove(view);
        r8.b.remove(view);
        r8.c.a(view);
        if (r8.a.isEmpty()) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("HtmlAdTracker", "Impression tracker is free, removing it");
            }
            R8 r9 = this.g;
            if (r9 != null) {
                r9.a.clear();
                r9.b.clear();
                r9.c.a();
                r9.e.removeMessages(0);
                r9.c.b();
            }
            this.g = null;
        }
    }

    public final void b(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "stopTrackingForVisibility");
        }
        C2643b8 c2643b8 = this.h;
        if (c2643b8 != null) {
            c2643b8.a(view);
            if (c2643b8.a.isEmpty()) {
                InterfaceC3213x9 interfaceC3213x10 = this.f;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).a("HtmlAdTracker", "Visibility tracker is free, removing it");
                }
                C2643b8 c2643b9 = this.h;
                if (c2643b9 != null) {
                    c2643b9.b();
                }
                this.h = null;
            }
        }
        this.i.remove(view);
    }

    public final void a(View view, View view2, InterfaceC2917lo interfaceC2917lo, AdConfig.ViewabilityConfig viewabilityConfig, boolean z) {
        int companionVisibilityMinPercentageViewed;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view2, "token");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2917lo, "listener");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewabilityConfig, "config");
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "startTrackingForVisibility");
        }
        C2643b8 c2643b8 = this.h;
        if (c2643b8 == null) {
            if (z) {
                c2643b8 = new C2613a4(viewabilityConfig, this.f);
            } else {
                c2643b8 = new C2643b8(viewabilityConfig, (byte) 1, this.f);
            }
            this.h = c2643b8;
        }
        C3211x7 c3211x7 = new C3211x7(this);
        InterfaceC3213x9 interfaceC3213x10 = c2643b8.d;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        c2643b8.h = c3211x7;
        this.i.put(view, interfaceC2917lo);
        if (z) {
            companionVisibilityMinPercentageViewed = viewabilityConfig.getCompanionVisibilityMinPercentageViewed();
        } else {
            companionVisibilityMinPercentageViewed = this.e;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        c2643b8.a(view, view, view2, companionVisibilityMinPercentageViewed);
    }

    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "onActivityStarted");
        }
        R8 r8 = this.g;
        if (r8 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(r8.d, "TAG");
            for (Map.Entry entry : r8.a.entrySet()) {
                View view = (View) entry.getKey();
                P8 p8 = (P8) entry.getValue();
                C2643b8 c2643b8 = r8.c;
                View view2 = p8.a;
                int i = p8.b;
                c2643b8.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
                c2643b8.a(view, view, view2, i);
            }
            if (!r8.e.hasMessages(0)) {
                r8.e.postDelayed(r8.f, r8.g);
            }
            r8.c.f();
        }
        C2643b8 c2643b9 = this.h;
        if (c2643b9 != null) {
            c2643b9.f();
        }
    }

    public final R8 a(byte b, AdConfig.ViewabilityConfig viewabilityConfig) {
        R8 r8 = this.g;
        if (r8 != null) {
            return r8;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "creating Visibility Tracker for " + ((int) b));
        }
        C2643b8 c2643b8 = new C2643b8(viewabilityConfig, b, this.f);
        InterfaceC3213x9 interfaceC3213x10 = this.f;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).c("HtmlAdTracker", "creating Impression Tracker for " + ((int) b));
        }
        R8 r9 = new R8(viewabilityConfig, c2643b8, this.j);
        this.g = r9;
        return r9;
    }
}
