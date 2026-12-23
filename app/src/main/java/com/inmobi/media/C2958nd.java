package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1662ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2958nd extends AbstractC1662ZsNJMlC implements InterfaceC1907DjtfZs {
    public C2958nd(C2984od c2984od) {
        super(1, c2984od, C2984od.class, "transitionToFetchFailedState", "transitionToFetchFailedState(S)V", 0);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        C2984od c2984od = (C2984od) this.receiver;
        c2984od.getClass();
        c2984od.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), sShortValue);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
