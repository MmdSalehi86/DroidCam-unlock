package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class O8 implements InterfaceC3021po {
    public final /* synthetic */ R8 a;

    public O8(R8 r8) {
        this.a = r8;
    }

    @Override // com.inmobi.media.InterfaceC3021po
    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "visibleViews");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList2, "invisibleViews");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            P8 p8 = (P8) this.a.a.get(view);
            if (p8 == null) {
                this.a.a(view);
            } else {
                P8 p9 = (P8) this.a.b.get(view);
                if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(p8.a, p9 != null ? p9.a : null)) {
                    p8.d = SystemClock.uptimeMillis();
                    this.a.b.put(view, p8);
                }
            }
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.a.b.remove((View) obj2);
        }
        R8 r8 = this.a;
        if (r8.e.hasMessages(0)) {
            return;
        }
        r8.e.postDelayed(r8.f, r8.g);
    }
}
