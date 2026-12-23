package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: loaded from: classes3.dex */
public class Y extends RuntimeException {
    public final InMobiAdRequestStatus a;
    public final V b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(InMobiAdRequestStatus inMobiAdRequestStatus, V v) {
        super(inMobiAdRequestStatus.getMessage());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(v, "adFetchError");
        this.a = inMobiAdRequestStatus;
        this.b = v;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AdFetchFailureException(statusCode=" + this.a.getStatusCode() + ", statusMessage=" + this.a.getMessage() + ", adFetchError=" + this.b + ")";
    }
}
