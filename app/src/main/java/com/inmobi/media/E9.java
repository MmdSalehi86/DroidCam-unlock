package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class E9 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ F9 b;
    public final /* synthetic */ AbstractC2624af c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E9(F9 f9, AbstractC2624af abstractC2624af, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = f9;
        this.c = abstractC2624af;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new E9(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new E9(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return obj;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        F4 f4 = this.b.a;
        AbstractC2624af abstractC2624af = this.c;
        this.a = 1;
        Object objA = f4.a(abstractC2624af, this);
        return objA == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objA;
    }
}
