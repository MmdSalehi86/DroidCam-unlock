package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Em extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ crQTnpuWeUzyh c;
    public final /* synthetic */ Nm d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Em(crQTnpuWeUzyh crqtnpuweuzyh, vIEcrQTn viecrqtn, Nm nm) {
        super(2, viecrqtn);
        this.c = crqtnpuweuzyh;
        this.d = nm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Em em = new Em(this.c, viecrqtn, this.d);
        em.b = obj;
        return em;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Em) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
            crQTnpuWeUzyh crqtnpuweuzyh = this.c;
            Dm dm = new Dm(interfaceC2206gwGPDjtfZsNJM, this.d);
            this.a = 1;
            if (crqtnpuweuzyh.collect(dm, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
