package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 extends m2 {
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        N.m18278jtfZsNJMlC(sDKMetricType, "metricType");
    }

    public final boolean d() {
        return this.d;
    }

    public final void e() {
        this.d = true;
    }
}
