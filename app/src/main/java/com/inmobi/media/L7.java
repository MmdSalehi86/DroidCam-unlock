package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class L7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ V7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7(vIEcrQTn viecrqtn, V7 v7) {
        super(2, viecrqtn);
        this.a = v7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new L7(viecrqtn, this.a);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new L7((vIEcrQTn) obj2, this.a).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.p.pause();
        this.a.x.a();
        C2617a8 c2617a8 = this.a.y;
        c2617a8.b.mo7494jtfZsNJMlC(0.0f);
        c2617a8.d.a();
        V7 v7 = this.a;
        v7.l.set(Jg.STATE_PAUSED);
        V7 v8 = this.a;
        v8.a(new C2968nn(v8.p.getCurrentPosition()));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
