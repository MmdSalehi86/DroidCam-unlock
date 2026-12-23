package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Cj extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public com.dev47apps.obsdroidcam.U8 a;
    public Ej b;
    public Bj c;
    public Bj d;
    public int e;
    public final /* synthetic */ Ej f;
    public final /* synthetic */ Bj g;
    public final /* synthetic */ Bj h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cj(Ej ej, Bj bj, Bj bj2, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f = ej;
        this.g = bj;
        this.h = bj2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Cj(this.f, this.g, this.h, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Cj) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.U8 u8;
        Bj bj;
        Ej ej;
        Bj bj2;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.e;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Ej ej2 = this.f;
            u8 = ej2.b;
            bj = this.g;
            Bj bj3 = this.h;
            this.a = u8;
            this.b = ej2;
            this.c = bj;
            this.d = bj3;
            this.e = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            ej = ej2;
            bj2 = bj3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bj2 = this.d;
            bj = this.c;
            ej = this.b;
            u8 = this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            ej.b(bj, bj2);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }
}
