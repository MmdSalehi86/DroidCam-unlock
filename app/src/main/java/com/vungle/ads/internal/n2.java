package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public class n2 extends h1 {
    public Long c;
    public Long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        N.m18278jtfZsNJMlC(sDKMetricType, "metricType");
        N.m18278jtfZsNJMlC(sDKMetricType, "metricType");
    }

    public final long c() {
        long jNanoTime = System.nanoTime();
        Long l = this.d;
        long jLongValue = l != null ? l.longValue() : jNanoTime;
        Long l2 = this.c;
        if (l2 != null) {
            jNanoTime = l2.longValue();
        }
        return (jLongValue - jNanoTime) / ((long) 1000000);
    }

    public void d() {
        this.d = Long.valueOf(System.nanoTime());
    }

    public void e() {
        this.c = Long.valueOf(System.nanoTime());
    }
}
