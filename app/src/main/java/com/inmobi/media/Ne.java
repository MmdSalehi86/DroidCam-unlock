package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;

/* JADX INFO: loaded from: classes3.dex */
public final class Ne extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Oe a;
    public final /* synthetic */ AdSessionConfiguration b;
    public final /* synthetic */ AdSessionContext c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ne(Oe oe, AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = oe;
        this.b = adSessionConfiguration;
        this.c = adSessionContext;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ne(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Ne) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Oe oe = this.a;
        AdSessionConfiguration adSessionConfiguration = this.b;
        com.dev47apps.obsdroidcam.N.m18273ixm(adSessionConfiguration);
        AdSessionContext adSessionContext = this.c;
        int i = Oe.i;
        oe.a(adSessionConfiguration, adSessionContext);
        this.a.b();
        this.a.c();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
