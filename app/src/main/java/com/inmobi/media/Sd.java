package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;

/* JADX INFO: loaded from: classes3.dex */
public final class Sd implements G8 {
    public final G8 a;

    public Sd(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, AbstractC2828ic abstractC2828ic, com.dev47apps.obsdroidcam.T8 t8) {
        G8 wd;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2828ic, "mrC50Model");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "lifecycleObserver");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2828ic, "mrC50Model");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "lifecycleObserver");
        if (abstractC2828ic instanceof S5) {
            wd = new Rd(interfaceC2206gwGPDjtfZsNJM, (S5) abstractC2828ic, t8);
        } else {
            if (!(abstractC2828ic instanceof C2942mn)) {
                throw new C0572ea();
            }
            wd = new Wd((C2942mn) abstractC2828ic);
        }
        this.a = wd;
    }

    @Override // com.inmobi.media.G8
    public final void a() {
        this.a.a();
    }

    @Override // com.inmobi.media.G8
    public final crQTnpuWeUzyh b() {
        return this.a.b();
    }
}
