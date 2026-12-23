package com.vungle.ads.internal.presenter;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ r a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r rVar) {
        super(0);
        this.a = rVar;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        com.vungle.ads.internal.ui.view.f fVar = this.a.a.e;
        if (fVar != null) {
            fVar.close();
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
