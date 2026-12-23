package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Z7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2617a8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z7(C2617a8 c2617a8, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2617a8;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Z7(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Z7(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (this.a.d.e()) {
            C2617a8 c2617a8 = this.a;
            c2617a8.b.mo7494jtfZsNJMlC(1.0f);
            X4.a(c2617a8.c, c2617a8.a, new W1(1.0f, false));
            c2617a8.e = false;
        } else {
            this.a.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
