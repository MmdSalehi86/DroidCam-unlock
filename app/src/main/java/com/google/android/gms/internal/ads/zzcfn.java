package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.aYbLdHgwGPD;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzcfn extends ScheduledThreadPoolExecutor implements AutoCloseable {
    public zzcfn(int i, ThreadFactory threadFactory) {
        super(3, threadFactory);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        aYbLdHgwGPD.m22797zyhKqkFVOX(this);
    }
}
