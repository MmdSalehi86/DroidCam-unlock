package com.inmobi.media;

import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.inmobi.media.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3157v5 implements InterfaceC2909lg {
    public final /* synthetic */ C3209x5 a;

    public C3157v5(C3209x5 c3209x5) {
        this.a = c3209x5;
    }

    @Override // com.inmobi.media.InterfaceC2909lg
    public final Object a(C2961ng c2961ng, vIEcrQTn viecrqtn) throws Throwable {
        WeakReference weakReference = (WeakReference) this.a.b.get(c2961ng.a.h);
        InterfaceC3168vg interfaceC3168vg = weakReference != null ? (InterfaceC3168vg) weakReference.get() : null;
        if (!AbstractC3039qg.a(c2961ng)) {
            Object objA = this.a.a(c2961ng, interfaceC3168vg, viecrqtn);
            return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        C3209x5 c3209x5 = this.a;
        c3209x5.getClass();
        AbstractC3246yg.a(c2961ng, interfaceC3168vg);
        Object objA2 = c3209x5.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, viecrqtn);
        if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA2 : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
