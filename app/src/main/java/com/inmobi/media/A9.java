package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class A9 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public A9(vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new A9(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new A9((vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Kb kb = (Kb) Lb.a.getValue();
        C3265z9 c3265z9 = B9.c;
        kb.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3265z9, "listener");
        kb.b = new WeakReference(c3265z9);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
