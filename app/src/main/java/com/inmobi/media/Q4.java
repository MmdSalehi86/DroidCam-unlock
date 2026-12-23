package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Q4 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C2718e6 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(C2718e6 c2718e6, long j, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c2718e6;
        this.c = j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Q4(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Q4(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            S4 s4 = S4.a;
            C2718e6 c2718e6 = this.b;
            int maxAdRecords = S4.c().getContextualData().getMaxAdRecords();
            long j = this.c;
            this.a = 1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            K4 k4 = (K4) S4.b.getValue();
            C3057r9 c3057r9 = k4.a;
            J4 j4 = new J4(k4, c2718e6, j, maxAdRecords, null);
            c3057r9.getClass();
            Object objA = c3057r9.a(new C3032q9(c3057r9, j4, null), this);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA == objM18390jtfZsNJMlC) {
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
