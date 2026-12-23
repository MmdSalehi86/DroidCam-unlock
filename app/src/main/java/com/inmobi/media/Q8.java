package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class Q8 implements Runnable {
    public final String a;
    public final ArrayList b;
    public final WeakReference c;

    public Q8(R8 r8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(r8, "impressionTracker");
        this.a = Q8.class.getSimpleName();
        this.b = new ArrayList();
        this.c = new WeakReference(r8);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "TAG");
        R8 r8 = (R8) this.c.get();
        if (r8 != null) {
            for (Map.Entry entry : r8.b.entrySet()) {
                View view = (View) entry.getKey();
                P8 p8 = (P8) entry.getValue();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "TAG");
                Objects.toString(p8);
                if (SystemClock.uptimeMillis() - p8.d >= p8.c) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "TAG");
                    C3185w7 c3185w7 = r8.h;
                    c3185w7.getClass();
                    if (view instanceof GestureDetectorOnGestureListenerC3222xi) {
                        InterfaceC3213x9 interfaceC3213x9 = c3185w7.a.f;
                        if (interfaceC3213x9 != null) {
                            ((C3239y9) interfaceC3213x9).a("HtmlAdTracker", wpHIHuNE.iSoomszVAUPF);
                        }
                        ((GestureDetectorOnGestureListenerC3222xi) view).u();
                    }
                    this.b.add(view);
                }
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r8.a((View) obj);
            }
            this.b.clear();
            if (r8.b.isEmpty() || r8.e.hasMessages(0)) {
                return;
            }
            r8.e.postDelayed(r8.f, r8.g);
        }
    }
}
