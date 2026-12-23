package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.iab.omid.library.inmobi.adsession.AdSession;

/* JADX INFO: renamed from: com.inmobi.media.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2688d1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ AbstractC2739f1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2688d1(AbstractC2739f1 abstractC2739f1, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = abstractC2739f1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2688d1(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2688d1(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        AdSession adSession = this.a.c;
        if (adSession != null) {
            adSession.finish();
        }
        this.a.c = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
