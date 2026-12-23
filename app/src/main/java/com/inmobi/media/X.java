package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0572ea;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class X {
    public final C2661c0 a;
    public final C2919m0 b;

    public X(C2661c0 c2661c0, C2919m0 c2919m0) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2661c0, "adLifecycleData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2919m0, "adManagerTelemetryHelper");
        this.a = c2661c0;
        this.b = c2919m0;
    }

    public final void a(W w) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(w, "adFetchEvent");
        if (w instanceof C3111tb) {
            C2661c0 c2661c0 = this.a;
            c2661c0.getClass();
            c2661c0.b = SystemClock.elapsedRealtime();
        } else if (w instanceof Yf) {
            C2661c0 c2661c1 = this.a;
            c2661c1.getClass();
            c2661c1.f = SystemClock.elapsedRealtime();
        } else {
            if (!(w instanceof C2886kj)) {
                throw new C0572ea();
            }
            C2919m0 c2919m0 = this.b;
            Map map = ((C2886kj) w).a;
            c2919m0.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "payload");
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2867k0(c2919m0, map, null), 3, null);
        }
    }
}
