package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Fd extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Qd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fd(Qd qd, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = qd;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Fd(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Fd(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        int i = AbstractC3245yf.a;
        Context applicationContext = this.a.a.a.b.getApplicationContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(AbstractC3245yf.a(applicationContext));
    }
}
