package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: loaded from: classes3.dex */
public final class T6 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ U6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T6(U6 u6, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = u6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new T6(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new T6(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        U6 u6 = this.a;
        Uc uc = u6.f;
        InMobiAdRequestStatus inMobiAdRequestStatus = u6.e;
        uc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        uc.onAdLoadFailed(inMobiAdRequestStatus);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
