package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ho extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ InterfaceC3213x9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC2437x288c8471 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ho(InterfaceC3213x9 interfaceC3213x9, String str, InterfaceC2437x288c8471 interfaceC2437x288c8471, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = interfaceC3213x9;
        this.c = str;
        this.d = interfaceC2437x288c8471;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ho(this.b, this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Ho) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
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
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("WebResourceHandler", "Waiting for response to finish download: " + this.c);
        }
        InterfaceC2437x288c8471 interfaceC2437x288c8471 = this.d;
        this.a = 1;
        Object objMo22120RSAaY = interfaceC2437x288c8471.mo22120RSAaY(this);
        return objMo22120RSAaY == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objMo22120RSAaY;
    }
}
