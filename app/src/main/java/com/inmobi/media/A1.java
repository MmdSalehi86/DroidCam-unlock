package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class A1 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public final /* synthetic */ C1 a;
    public final /* synthetic */ D1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(C1 c1, D1 d1, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.a = c1;
        this.b = d1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new A1(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new A1(this.a, this.b, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.a.a(this.b);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
