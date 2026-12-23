package com.inmobi.media;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class T8 implements InterfaceC2615a6 {
    public final /* synthetic */ V8 a;

    public T8(V8 v8) {
        this.a = v8;
    }

    public final void a(String str, Z5 z5, float f, boolean z, long j, C2904lb c2904lb) {
        String adType;
        String creativeId;
        String impressionId;
        Y5 y5;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "expandInput");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z5, "inputType");
        V8 v8 = this.a;
        Activity activity = (Activity) v8.a.get();
        if (activity == null) {
            return;
        }
        if (v8.e == null) {
            Y5 y6 = new Y5(activity);
            InterfaceC3213x9 interfaceC3213x9 = v8.h;
            if (interfaceC3213x9 != null) {
                y6.setLogger(interfaceC3213x9);
            }
            y6.setId(65518);
            y6.setEmbeddedBrowserUpdateListener(v8.i);
            v8.e = y6;
        }
        C c = v8.b;
        if ((c instanceof GestureDetectorOnGestureListenerC3222xi) && (y5 = v8.e) != null) {
            y5.setUserLeftApplicationListener(((GestureDetectorOnGestureListenerC3222xi) c).getListener());
        }
        Y5 y7 = v8.e;
        if (y7 != null) {
            C c2 = v8.b;
            if (c2 == null || (adType = ((GestureDetectorOnGestureListenerC3222xi) c2).getAdType()) == null) {
                adType = "banner";
            }
            String str2 = adType;
            C c3 = v8.b;
            String str3 = (c3 == null || (impressionId = ((GestureDetectorOnGestureListenerC3222xi) c3).getImpressionId()) == null) ? "" : impressionId;
            C c4 = v8.b;
            y7.a(str, z5, z, j, str2, str3, (c4 == null || (creativeId = ((GestureDetectorOnGestureListenerC3222xi) c4).getCreativeId()) == null) ? "" : creativeId, c2904lb);
        }
        float f2 = 1 - f;
        v8.g = f2;
        C3263z7 c3263z7 = v8.c;
        if (c3263z7 != null) {
            c3263z7.c = f2;
            c3263z7.c();
        }
        v8.b();
    }
}
