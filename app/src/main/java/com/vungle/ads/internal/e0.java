package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.BaseAdListener;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ i0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var) {
        super(0);
        this.a = i0Var;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        BaseAdListener adListener = this.a.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(this.a);
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
