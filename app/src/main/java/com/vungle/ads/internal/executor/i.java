package com.vungle.ads.internal.executor;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.OutOfMemory;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.a = jVar;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        StringBuilder sbA = l.a("submit callable error in ");
        sbA.append(this.a.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
        return Ho.f16996zyhKqkFVOX;
    }
}
