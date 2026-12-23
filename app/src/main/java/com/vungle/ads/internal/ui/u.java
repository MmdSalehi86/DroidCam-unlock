package com.vungle.ads.internal.ui;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str) {
        super(0);
        this.a = str;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("mraid Injecting JS ");
        sbA.append(this.a);
        return sbA.toString();
    }
}
