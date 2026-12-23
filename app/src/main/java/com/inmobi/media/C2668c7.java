package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2668c7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C2694d7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2668c7(C2694d7 c2694d7, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = c2694d7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2668c7 c2668c7 = new C2668c7(this.c, viecrqtn);
        c2668c7.b = obj;
        return c2668c7;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C2668c7 c2668c7 = new C2668c7(this.c, (vIEcrQTn) obj2);
        c2668c7.b = (InterfaceC2206gwGPDjtfZsNJM) obj;
        return c2668c7.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        while (AbstractC2145VOXoBRSAa.m25060jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM)) {
            C2694d7 c2694d7 = this.c;
            c2694d7.d.setValue(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(c2694d7.b.getWindowVisibility() == 0));
            long j = this.c.c;
            this.b = interfaceC2206gwGPDjtfZsNJM;
            this.a = 1;
            if (AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(j, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
