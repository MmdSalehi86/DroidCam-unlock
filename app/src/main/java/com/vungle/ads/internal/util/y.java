package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static boolean a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }

    public static final void b(gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "$tmp0");
        gwgpdjtfz.invoke();
    }

    public static void a(final gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "block");
        if (a()) {
            gwgpdjtfz.invoke();
        } else {
            a.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.JD
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.util.y.b(gwgpdjtfz);
                }
            });
        }
    }
}
