package com.inmobi.media;

import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.d7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2694d7 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final ViewGroup b;
    public final long c;
    public final com.dev47apps.obsdroidcam.T8 d;
    public final InterfaceC3213x9 e;
    public InterfaceC0912m0 f;

    public C2694d7(long j, ViewGroup viewGroup, InterfaceC3213x9 interfaceC3213x9, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "visibilityStateFlow");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = viewGroup;
        this.c = j;
        this.d = t8;
        this.e = interfaceC3213x9;
    }

    public final com.dev47apps.obsdroidcam.Ho a(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowLifecycleHandler", "FocusStateCollector - window focus changed: " + z);
        }
        if (z) {
            InterfaceC3213x9 interfaceC3213x10 = this.e;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("WindowLifecycleHandler", "FocusStateCollector - window gained focus, stopping polling");
            }
            P6.a(this.f);
            this.f = null;
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.e;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a("WindowLifecycleHandler", "FocusStateCollector - window lost focus, starting polling");
            }
            this.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new C2668c7(this, null), 3, null);
        }
        boolean z2 = this.b.getWindowVisibility() == 0;
        InterfaceC3213x9 interfaceC3213x12 = this.e;
        if (interfaceC3213x12 != null) {
            ((C3239y9) interfaceC3213x12).a("WindowLifecycleHandler", "FocusStateCollector - setting visibility state: " + z2);
        }
        this.d.setValue(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z2));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final /* bridge */ /* synthetic */ Object emit(Object obj, vIEcrQTn viecrqtn) {
        return a(((Boolean) obj).booleanValue());
    }
}
