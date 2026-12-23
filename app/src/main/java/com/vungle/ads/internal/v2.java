package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.InitializationListener;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class v2 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ w2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(w2 w2Var) {
        super(0);
        this.a = w2Var;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        Iterator it = this.a.c.iterator();
        while (it.hasNext()) {
            ((InitializationListener) it.next()).onSuccess();
        }
        this.a.c.clear();
        return Ho.f16996zyhKqkFVOX;
    }
}
