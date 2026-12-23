package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class B3 implements InterfaceC3103t3 {
    @Override // com.inmobi.media.InterfaceC3103t3
    public final void a(Z2 z2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        String str = z2.b;
        LinkedHashMap linkedHashMap = E3.j;
        C2609a0 c2609a0 = (C2609a0) linkedHashMap.get(Integer.valueOf(z2.a));
        if (c2609a0 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
            c2609a0.a.a(c2609a0.b);
        }
        linkedHashMap.remove(Integer.valueOf(z2.a));
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new A3(z2, null), 1, null);
    }

    @Override // com.inmobi.media.InterfaceC3103t3
    public final void a(Z2 z2, EnumC2822i6 enumC2822i6) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "errorCode");
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        String str = z2.b;
        if (z2.f == 0) {
            E3.a(z2, enumC2822i6.name());
        }
        E3.b(z2);
        E3.f();
    }
}
