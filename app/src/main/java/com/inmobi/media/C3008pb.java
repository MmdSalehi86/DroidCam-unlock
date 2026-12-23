package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3008pb extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C3034qb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3008pb(C3034qb c3034qb, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c3034qb;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3008pb(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3008pb(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3034qb c3034qb = this.a;
        Uc uc = c3034qb.f;
        InMobiAdRequestStatus inMobiAdRequestStatus = c3034qb.e;
        uc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        uc.onAdLoadFailed(inMobiAdRequestStatus);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
