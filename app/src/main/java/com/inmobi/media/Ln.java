package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ln implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ On a;

    public Ln(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, On on) {
        this.a = on;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C3239y9 c3239y9 = this.a.c;
        if (c3239y9 != null) {
            c3239y9.a("VideoSurfaceViewabilityController", "Viewability " + zBooleanValue);
        }
        if (zBooleanValue) {
            InterfaceC2810hk interfaceC2810hk = this.a.h;
            if (interfaceC2810hk != null) {
                interfaceC2810hk.a();
            }
        } else {
            InterfaceC2810hk interfaceC2810hk2 = this.a.h;
            if (interfaceC2810hk2 != null) {
                interfaceC2810hk2.b();
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
