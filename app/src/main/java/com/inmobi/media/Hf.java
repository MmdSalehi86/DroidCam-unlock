package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class Hf extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Xe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hf(Xe xe, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = xe;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Hf(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Hf(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            F9 f9 = (F9) Ve.c.getValue();
            Xe xe = this.b;
            this.a = 1;
            obj = f9.a.a(xe, this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) obj;
        if (!Fl.a(interfaceC2650bf)) {
            throw new IOException();
        }
        C1451y c1451y = AbstractC2779gf.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
        return interfaceC2650bf.d().mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy);
    }
}
