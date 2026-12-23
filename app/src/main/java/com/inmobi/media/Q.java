package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1662ZsNJMlC;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q extends AbstractC1662ZsNJMlC implements gwGPDjtfZ {
    public Q(Object obj) {
        super(0, obj, U.class, "calculateMetrics", "calculateMetrics()V", 0);
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        U u = (U) this.receiver;
        u.getClass();
        u.n = AbstractC2757fj.d.get();
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        O o = u.m;
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(o, "runnable");
        executorC2853jc.a.postAtFrontOfQueue(o);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
