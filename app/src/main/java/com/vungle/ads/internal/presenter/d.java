package com.vungle.ads.internal.presenter;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ r a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar) {
        super(0);
        this.a = rVar;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        Context context = this.a.a.getContext();
        N.m18281oBRSAaY(context, "adWidget.context");
        return new p0(context, this.a.b);
    }
}
