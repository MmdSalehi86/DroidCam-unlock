package com.inmobi.media;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC1662ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;

/* JADX INFO: renamed from: com.inmobi.media.yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3243yd extends AbstractC1662ZsNJMlC implements InterfaceC1999vIEcrQ {
    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C3203x c3203x = (C3203x) obj;
        InMobiJsonResponse inMobiJsonResponse = (InMobiJsonResponse) obj2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "p0");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "p1");
        Ad ad = (Ad) this.receiver;
        C3239y9 c3239y9 = ad.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-NativeLoadResponseState", "transitionToFetchedState - validation successful, transitioning to fetched state");
        }
        ad.r.a(new C2906ld(c3203x, inMobiJsonResponse, ad.p, ad.q, ad.r), ad);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public C3243yd(Ad ad) {
        super(2, ad, Ad.class, SqRlGGiSd.cqsHCqfvJunL, "transitionToFetchedState(Lcom/inmobi/media/ads/context/AdComponent;Lcom/inmobi/media/ads/network/inmobiJson/model/InMobiJsonResponse;)V", 0);
    }
}
