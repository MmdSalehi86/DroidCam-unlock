package com.vungle.ads.internal.network;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.ServiceLocator;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context) {
        super(0);
        this.a = context;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        return ServiceLocator.d.a(this.a).getService(com.vungle.ads.internal.signals.j.class);
    }
}
