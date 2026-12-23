package com.inmobi.media;

import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class C3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;

    public C3(vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3((vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2690d3 c2690d3 = (C2690d3) E3.b.getValue();
            this.a = 1;
            obj = c2690d3.a(this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
            E3.g.set(false);
            E3.g();
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        HandlerC2974o3 handlerC2974o3 = E3.d;
        if (handlerC2974o3 != null) {
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(handlerC2974o3.sendMessage(messageObtain));
        }
        return null;
    }
}
