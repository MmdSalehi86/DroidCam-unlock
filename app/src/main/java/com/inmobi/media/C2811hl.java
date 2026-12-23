package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2811hl extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public C2811hl(vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C2811hl(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C2811hl((vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC2437x288c8471 interfaceC2437x288c8471 = C2836il.d;
        if (interfaceC2437x288c8471 != null) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC2437x288c8471, null, 1, null);
        }
        C2836il.d = null;
        C2836il.c.clear();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
