package com.vungle.ads.internal.ui;

import androidx.coordinatorlayout.vvWU.tyUi;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends AbstractC1004o2 implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ z a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar) {
        super(2);
        this.a = zVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        N.m18278jtfZsNJMlC(str, tyUi.FlB);
        this.a.a(str, iIntValue);
        return Ho.f16996zyhKqkFVOX;
    }
}
