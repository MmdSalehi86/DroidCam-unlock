package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.AdMetaInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class V6 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2906ld a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V6(C2906ld c2906ld, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2906ld;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new V6(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new V6(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2906ld c2906ld = this.a;
        Uc uc = c2906ld.d;
        G g = c2906ld.a.b;
        uc.onAdFetchSuccessful(new AdMetaInfo(g.e, g.l));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
