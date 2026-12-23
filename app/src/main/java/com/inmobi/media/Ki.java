package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ki extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Mi a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ki(Mi mi, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = mi;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ki(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ki(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Mi mi = this.a;
        if (mi.a(mi.c.b)) {
            InterfaceC3213x9 interfaceC3213x9L = this.a.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).b("AUM-RenderedState", "onAdImpression callback blocked.");
            }
        } else {
            this.a.d.onAdImpression(null);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
