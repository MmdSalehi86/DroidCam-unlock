package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.VungleError;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ i0 a;
    public final /* synthetic */ VungleError b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, VungleError vungleError) {
        super(0);
        this.a = i0Var;
        this.b = vungleError;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        BaseAdListener adListener = this.a.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(this.a, this.b);
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
