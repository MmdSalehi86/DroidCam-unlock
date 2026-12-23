package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Ji extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Mi a;
    public final /* synthetic */ Map b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ji(Mi mi, Map map, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = mi;
        this.b = map;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ji(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ji(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Mi mi = this.a;
        if (mi.a(mi.c.b)) {
            InterfaceC3213x9 interfaceC3213x9L = this.a.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).b("AUM-RenderedState", "onAdClicked callback blocked.");
            }
        } else {
            this.a.d.onAdClicked(this.b);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
