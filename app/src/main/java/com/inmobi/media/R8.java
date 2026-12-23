package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class R8 {
    public final WeakHashMap a;
    public final WeakHashMap b;
    public final C2643b8 c;
    public final String d;
    public final Handler e;
    public final Q8 f;
    public final long g;
    public final C3185w7 h;

    public R8(AdConfig.ViewabilityConfig viewabilityConfig, C2643b8 c2643b8, C3185w7 c3185w7) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewabilityConfig, "viewabilityConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2643b8, "visibilityTracker");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3185w7, "listener");
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.b = weakHashMap2;
        this.c = c2643b8;
        this.d = R8.class.getSimpleName();
        this.g = viewabilityConfig.getImpressionPollIntervalMillis();
        O8 o8 = new O8(this);
        InterfaceC3213x9 interfaceC3213x9 = c2643b8.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        c2643b8.h = o8;
        this.e = handler;
        this.f = new Q8(this);
        this.h = c3185w7;
    }

    public final void a(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        this.a.remove(view);
        this.b.remove(view);
        this.c.a(view);
    }
}
