package com.inmobi.media;

import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class M8 implements InterfaceC2909lg {
    public final /* synthetic */ N8 a;

    public M8(N8 n8) {
        this.a = n8;
    }

    @Override // com.inmobi.media.InterfaceC2909lg
    public final Object a(C2961ng c2961ng, vIEcrQTn viecrqtn) throws Throwable {
        WeakReference weakReference = (WeakReference) this.a.b.get(c2961ng.a.h);
        InterfaceC3168vg interfaceC3168vg = weakReference != null ? (InterfaceC3168vg) weakReference.get() : null;
        if (!AbstractC3039qg.a(c2961ng)) {
            Object objA = this.a.a(c2961ng, interfaceC3168vg, viecrqtn);
            return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        N8 n8 = this.a;
        n8.getClass();
        AbstractC3246yg.a(c2961ng, interfaceC3168vg);
        Object objA2 = n8.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, viecrqtn);
        if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA2 : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
