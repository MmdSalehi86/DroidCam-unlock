package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: renamed from: com.inmobi.media.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3265z9 {
    public static void a() {
        Context context;
        try {
            Iterator it = B9.a.iterator();
            while (it.hasNext()) {
                Wb wb = (Wb) ((WeakReference) it.next()).get();
                if (wb != null && (context = (Context) wb.f.get()) != null) {
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
                    AbstractC2724ec.a(new Vb(wb, context, null));
                }
            }
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }
}
