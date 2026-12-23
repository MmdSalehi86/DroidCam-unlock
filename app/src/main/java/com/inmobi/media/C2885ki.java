package com.inmobi.media;

import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2885ki implements N {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C2885ki(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a(M6 m6) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(m6, "metrics");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        float f = m6.a;
        N6 n6 = m6.b;
        Object jSONArray = "null";
        Object objA = n6 != null ? O6.a(n6) : "null";
        ArrayList arrayList = m6.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(O6.a((N6) obj));
            }
            jSONArray = new JSONArray((Collection) arrayList2);
        }
        gestureDetectorOnGestureListenerC3222xi.h("window.mraidview.broadcastEvent('exposureChange', " + f + ", " + objA + ", " + jSONArray + ");");
    }
}
