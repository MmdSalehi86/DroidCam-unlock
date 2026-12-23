package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Xn implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ InterfaceC2206gwGPDjtfZsNJM a;
    public final /* synthetic */ C2633ao b;

    public Xn(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C2633ao c2633ao) {
        this.b = c2633ao;
        this.a = interfaceC2206gwGPDjtfZsNJM;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = this.a;
        boolean z = true;
        if (((EnumC2943mo) obj) == EnumC2943mo.VISIBLE) {
            C2659bo c2659bo = this.b.d;
            if (!c2659bo.b) {
                InterfaceC0912m0 interfaceC0912m0 = c2659bo.a;
                if (!(interfaceC0912m0 != null ? interfaceC0912m0.mo20345ixm() : false)) {
                    z = false;
                }
            }
            if (!z) {
                C2633ao c2633ao = this.b;
                c2633ao.d.a = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new Zn(c2633ao, null), 3, null);
            }
        } else {
            C2633ao c2633ao2 = this.b;
            InterfaceC0912m0 interfaceC0912m1 = c2633ao2.d.a;
            if (interfaceC0912m1 != null) {
                InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m1, null, 1, null);
            }
            c2633ao2.d.a = null;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
