package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Timer;

/* JADX INFO: loaded from: classes3.dex */
public final class Nk {
    public final AbstractC2920m1 a;
    public final HashMap b;

    public Nk(AbstractC2920m1 abstractC2920m1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2920m1, "timeOutInformer");
        this.a = abstractC2920m1;
        this.b = new HashMap();
    }

    public final boolean a(byte b, long j) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Nk", "TAG");
        if (this.b.containsKey(Byte.valueOf(b))) {
            a(b);
        }
        try {
            Timer timer = new Timer("Nk");
            this.b.put(Byte.valueOf(b), timer);
            timer.schedule(new Mk(this, b), j);
            return true;
        } catch (InternalError e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Nk", "TAG");
            e.toString();
            return false;
        }
    }

    public final void b(final byte b) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.aa
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Nk.a(this.f18425hKqkFVOX, b);
            }
        });
    }

    public static final void a(Nk nk, byte b) {
        nk.a.a(b);
    }

    public final void a(byte b) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Nk", "TAG");
        Timer timer = (Timer) this.b.get(Byte.valueOf(b));
        if (timer != null) {
            timer.cancel();
            this.b.remove(Byte.valueOf(b));
        }
    }
}
