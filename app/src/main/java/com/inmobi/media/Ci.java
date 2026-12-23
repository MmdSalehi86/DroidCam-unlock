package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class Ci {
    public GestureDetectorOnGestureListenerC3222xi a;
    public final long b;

    public Ci(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, long j) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "view");
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = j;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.㒈B㘀í㰸ü㷏Î㨬ÔᲡýきR㲹S㸓AⰌÑᓞa㰇êᏨãᶱæ㛃Y㕈Ð㠥b㕣Ó㿙LᎯdᒺHᣪì㿬gᓝwᅞáᣈGἒPၓD㩶j㓋Çᨼt㪛âṋÛ㔛f
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ci.a(this.f22479hKqkFVOX);
            }
        }, this.b);
    }

    public static final void a(Ci ci) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = ci.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.j();
        }
        ci.a = null;
    }
}
