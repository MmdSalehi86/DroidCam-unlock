package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.AdMetaInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class Bd extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Cd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bd(Cd cd, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = cd;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Bd(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Bd(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC3213x9 interfaceC3213x9L = this.a.l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeLoadedState", "Initialize - notifying publisher of load success");
        }
        Cd cd = this.a;
        Uc uc = cd.i;
        C3011pe c3011pe = cd.f;
        G g = cd.a.b;
        uc.a(c3011pe, new AdMetaInfo(g.e, g.l));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
