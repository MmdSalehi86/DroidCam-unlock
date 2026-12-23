package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class Cl implements InterfaceC2555ZsNJMl {
    public final /* synthetic */ C2502rQTnpuWeU a;

    public Cl(C2502rQTnpuWeU c2502rQTnpuWeU) {
        this.a = c2502rQTnpuWeU;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl
    public final void onFailure(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl, IOException iOException) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "call");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iOException, "e");
        C2502rQTnpuWeU c2502rQTnpuWeU = this.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2502rQTnpuWeU, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iOException, "t");
        if (c2502rQTnpuWeU.m25894eUzyhK()) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(iOException)));
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl
    public final void onResponse(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl, C0187Bf c0187Bf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "call");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c0187Bf, "response");
        X4.a(this.a, c0187Bf);
    }
}
