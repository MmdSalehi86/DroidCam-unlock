package com.inmobi.media;

import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0627fk;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0538dk;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1478yi;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.jtfZsNJMl;

/* JADX INFO: loaded from: classes3.dex */
public final class Xo {
    public final InterfaceC0912m0 a;
    public final com.dev47apps.obsdroidcam.T8 b;

    public Xo(long j, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, ViewGroup viewGroup, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "observableView");
        com.dev47apps.obsdroidcam.T8 t8M20307zyhKqkFVOX = AbstractC0627fk.m20307zyhKqkFVOX(Boolean.FALSE);
        this.b = t8M20307zyhKqkFVOX;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowLifecycleHandler", "WindowLifecycleHandler init - observableView: " + viewGroup + ", isAttachedToWindow: " + viewGroup.isAttachedToWindow());
        }
        InterfaceC0538dk interfaceC0538dkM22696xm = jtfZsNJMl.m22696xm(jtfZsNJMl.m22682EcrQTnpuWeU(jtfZsNJMl.m22690ixm(new Zo(viewGroup, null)), C2350wGPDjtfZsNJMl.m25590ixm()), interfaceC2206gwGPDjtfZsNJM, InterfaceC1478yi.f20361zyhKqkFVOX.m21965zyhKqkFVOX(), Boolean.valueOf(viewGroup.isAttachedToWindow()));
        Q1 q1 = new Q1(j, viewGroup, interfaceC3213x9, interfaceC2206gwGPDjtfZsNJM, t8M20307zyhKqkFVOX);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0538dkM22696xm, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(q1, "collector");
        this.a = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new V4(interfaceC0538dkM22696xm, q1, null), 3, null);
    }
}
