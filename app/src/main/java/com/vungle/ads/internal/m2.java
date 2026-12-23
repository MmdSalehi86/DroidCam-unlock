package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public class m2 extends h1 {
    public Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        N.m18278jtfZsNJMlC(sDKMetricType, "metricType");
    }

    public final void a(Long l) {
        this.c = l;
    }

    public final long c() {
        Long l = this.c;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
