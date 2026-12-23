package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3253yn extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ com.dev47apps.obsdroidcam.S8 c;
    public final /* synthetic */ An d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3253yn(com.dev47apps.obsdroidcam.S8 s8, vIEcrQTn viecrqtn, An an) {
        super(2, viecrqtn);
        this.c = s8;
        this.d = an;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C3253yn c3253yn = new C3253yn(this.c, viecrqtn, this.d);
        c3253yn.b = obj;
        return c3253yn;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3253yn) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
            com.dev47apps.obsdroidcam.S8 s8 = this.c;
            C3227xn c3227xn = new C3227xn(interfaceC2206gwGPDjtfZsNJM, this.d);
            this.a = 1;
            if (s8.collect(c3227xn, this) == objM18390jtfZsNJMlC) {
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
