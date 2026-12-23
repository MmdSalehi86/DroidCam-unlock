package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class E4 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C0333Ua b;
    public final /* synthetic */ C1250tf c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4(C0333Ua c0333Ua, C1250tf c1250tf, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c0333Ua;
        this.c = c1250tf;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new E4(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new E4(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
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
        InterfaceC2377fZsNJMl interfaceC2377fZsNJMlMo18975zyhKqkFVOX = this.b.mo18975zyhKqkFVOX(this.c);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(interfaceC2377fZsNJMlMo18975zyhKqkFVOX, "newCall(...)");
        this.a = 1;
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(com.dev47apps.obsdroidcam.O.m18337ixm(this), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        c2502rQTnpuWeU.mo19477lCixm(new Bl(interfaceC2377fZsNJMlMo18975zyhKqkFVOX));
        interfaceC2377fZsNJMlMo18975zyhKqkFVOX.mo18467EcrQTnpuWeUz(new Cl(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(this);
        }
        return objM25889VOXoBRSAa == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objM25889VOXoBRSAa;
    }
}
