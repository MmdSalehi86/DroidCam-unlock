package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Zn extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C2633ao b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zn(C2633ao c2633ao, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c2633ao;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Zn(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Zn(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r7.emit(r1, r6) == r0) goto L15;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            long j = this.b.b.b;
            this.a = 1;
            if (AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(j, this) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        C2633ao c2633ao = this.b;
        c2633ao.d.b = true;
        com.dev47apps.obsdroidcam.S8 s8 = c2633ao.c;
        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        this.a = 2;
    }
}
