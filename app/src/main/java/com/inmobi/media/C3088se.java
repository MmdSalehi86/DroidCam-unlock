package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3088se implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ He a;

    public C3088se(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, He he) {
        this.a = he;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        AbstractC2983oc abstractC2983oc = (AbstractC2983oc) obj;
        C2622ad c2622ad = this.a.b.f;
        c2622ad.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "mediaEvent");
        if (abstractC2983oc instanceof C2710dn) {
            c2622ad.a.d = Gl.a(((C2710dn) abstractC2983oc).a);
        } else if (abstractC2983oc instanceof C3201wn) {
            c2622ad.a.e = ((C3201wn) abstractC2983oc).a;
        }
        if (!(abstractC2983oc instanceof C3201wn)) {
            InterfaceC3213x9 interfaceC3213x9L = this.a.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "listenMediaEvents - processing media event: " + abstractC2983oc);
            }
            ((C2751fd) this.a.b.m.getValue()).a(abstractC2983oc);
            Ii ii = (Ii) this.a.b.n.getValue();
            ii.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "event");
            if (abstractC2983oc instanceof AbstractC3045qm) {
                ii.b.a((AbstractC3045qm) abstractC2983oc);
            }
            Ii ii2 = (Ii) this.a.b.n.getValue();
            ii2.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "event");
            Nc nc = ii2.c.c;
            if (abstractC2983oc instanceof Jn) {
                nc.f();
            } else if (abstractC2983oc instanceof Gn) {
                nc.i();
            } else if (abstractC2983oc instanceof C2968nn) {
                nc.b();
            } else if (abstractC2983oc instanceof C2993om) {
                nc.h();
            } else if (abstractC2983oc instanceof W1) {
                nc.a(((W1) abstractC2983oc).a);
            }
            Ii ii3 = (Ii) this.a.b.n.getValue();
            ii3.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "mediaEvent");
            if (abstractC2983oc instanceof C2993om) {
                ii3.a.g();
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
