package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C3026q3;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3026q3 {
    public final InterfaceC3103t3 a;

    public C3026q3(InterfaceC3103t3 interfaceC3103t3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC3103t3, "mEventHandler");
        this.a = interfaceC3103t3;
    }

    public static final com.dev47apps.obsdroidcam.Ho b(Z2 z2) {
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        String str = z2.b;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(final Z2 z2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.gB
            @Override // java.lang.Runnable
            public final void run() {
                C3026q3.a(z2, this);
            }
        });
    }

    public static final void a(final Z2 z2, C3026q3 c3026q3) {
        Xe xe = new Xe(z2.b, E3.a(z2), null, null, null, false, 60);
        int pingTimeout = E3.c().getPingTimeout();
        C0365Ye c0365Ye = new C0365Ye();
        Lo lo = new Lo(xe, new C3000p3(new AtomicBoolean(false), c0365Ye, c3026q3, z2), pingTimeout * 1000, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.hB
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3026q3.b(z2);
            }
        });
        c0365Ye.f18220hKqkFVOX = lo;
        lo.b();
    }

    public static final void a(AtomicBoolean atomicBoolean, C0365Ye c0365Ye, C3026q3 c3026q3, Z2 z2, boolean z) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Lo lo = (Lo) c0365Ye.f18220hKqkFVOX;
            if (lo != null) {
                lo.a();
            }
            if (z) {
                c3026q3.a.a(z2);
            } else {
                c3026q3.a.a(z2, EnumC2822i6.d);
            }
        }
    }
}
