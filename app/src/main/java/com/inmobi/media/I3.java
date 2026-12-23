package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class I3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ InterfaceC2437x288c8471 b;
    public final /* synthetic */ InterfaceC1907DjtfZs c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I3(InterfaceC2437x288c8471 interfaceC2437x288c8471, InterfaceC1907DjtfZs interfaceC1907DjtfZs, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = interfaceC2437x288c8471;
        this.c = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new I3(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new I3(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2437x288c8471 interfaceC2437x288c8471 = this.b;
            this.a = 1;
            obj = interfaceC2437x288c8471.mo22120RSAaY(this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (obj != null) {
            this.c.invoke(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
