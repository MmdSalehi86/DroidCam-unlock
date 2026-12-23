package com.vungle.ads.internal.executor;

import com.dev47apps.obsdroidcam.N;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements ThreadFactory {
    public final String a;
    public final ThreadFactory b;
    public final AtomicInteger c;

    public c(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        this.a = str;
        this.b = Executors.defaultThreadFactory();
        this.c = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        N.m18278jtfZsNJMlC(runnable, "r");
        Thread threadNewThread = this.b.newThread(runnable);
        threadNewThread.setName(this.a + "-th-" + this.c.incrementAndGet());
        N.m18281oBRSAaY(threadNewThread, "t");
        return threadNewThread;
    }
}
