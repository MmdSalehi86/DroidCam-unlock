package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.SdkNotInitialized;

/* JADX INFO: loaded from: classes3.dex */
public final class t2 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ w2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(w2 w2Var) {
        super(0);
        this.a = w2Var;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        this.a.a(new SdkNotInitialized("Network permissions not granted").logError$vungle_ads_release());
        return Ho.f16996zyhKqkFVOX;
    }
}
