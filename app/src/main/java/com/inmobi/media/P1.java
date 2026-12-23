package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class P1 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ Q1 a;

    public P1(Q1 q1) {
        this.a = q1;
    }

    public final com.dev47apps.obsdroidcam.Ho a(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.a.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowLifecycleHandler", "startObservingVisibility - Window visibility changed: " + z);
        }
        this.a.c.setValue(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final /* bridge */ /* synthetic */ Object emit(Object obj, vIEcrQTn viecrqtn) {
        return a(((Boolean) obj).booleanValue());
    }
}
