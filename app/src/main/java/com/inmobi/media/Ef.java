package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Ef extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Gf a;
    public final /* synthetic */ AdConfig.OmidConfig b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ef(Gf gf, AdConfig.OmidConfig omidConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = gf;
        this.b = omidConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ef(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ef(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Qa qa = this.a.a.a;
        qa.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("last_ts", "key");
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX((System.currentTimeMillis() / ((long) 1000)) - qa.a.getLong("last_ts", 0L) > this.b.getExpiry());
    }
}
