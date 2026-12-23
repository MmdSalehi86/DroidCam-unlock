package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class B2 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2 a;
    public final /* synthetic */ AbstractC3045qm b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2(C2 c2, AbstractC3045qm abstractC3045qm, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2;
        this.b = abstractC3045qm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new B2(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new B2(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2 c2 = this.a;
        AbstractC3045qm abstractC3045qm = this.b;
        int i = C2.h;
        c2.b(abstractC3045qm);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
