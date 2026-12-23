package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 extends AbstractC1004o2 implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(r1 r1Var) {
        super(2);
        this.a = r1Var;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue > 0 && iIntValue2 > 0) {
            this.a.x = iIntValue / iIntValue2;
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
