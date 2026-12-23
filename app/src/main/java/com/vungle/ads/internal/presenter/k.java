package com.vungle.ads.internal.presenter;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.MraidTemplateError;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ r a;
    public final /* synthetic */ MraidTemplateError b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, MraidTemplateError mraidTemplateError, boolean z, String str) {
        super(0);
        this.a = rVar;
        this.b = mraidTemplateError;
        this.c = z;
        this.d = str;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        this.a.a(this.b, this.c, this.d);
        return Ho.f16996zyhKqkFVOX;
    }
}
