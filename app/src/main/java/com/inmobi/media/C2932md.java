package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1662ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;

/* JADX INFO: renamed from: com.inmobi.media.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2932md extends AbstractC1662ZsNJMlC implements InterfaceC1999vIEcrQ {
    public C2932md(C2984od c2984od) {
        super(2, c2984od, C2984od.class, "transitionToFetchedState", "transitionToFetchedState(Lcom/inmobi/media/ads/context/AdComponent;Lcom/inmobi/media/ads/network/inmobiJson/model/InMobiJsonResponse;)V", 0);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C3203x c3203x = (C3203x) obj;
        InMobiJsonResponse inMobiJsonResponse = (InMobiJsonResponse) obj2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "p0");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "p1");
        C2984od c2984od = (C2984od) this.receiver;
        C3239y9 c3239y9 = c2984od.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-NativeFetchingState", "transitionToFetchedState");
        }
        c2984od.r.a(new C2906ld(c3203x, inMobiJsonResponse, c2984od.p, c2984od.q, c2984od.r), c2984od);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
