package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1662ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3269zd extends AbstractC1662ZsNJMlC implements InterfaceC1907DjtfZs {
    public C3269zd(Ad ad) {
        super(1, ad, Ad.class, "transitionToFetchFailedState", "transitionToFetchFailedState(S)V", 0);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        Ad ad = (Ad) this.receiver;
        ad.getClass();
        ad.a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf(sShortValue))), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
