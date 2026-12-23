package com.vungle.ads.internal.executor;

import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final h a(Runnable runnable, Runnable runnable2) {
        int i = j.b;
        return runnable instanceof com.vungle.ads.internal.task.j ? new e(runnable, runnable2) : new f(runnable, runnable2);
    }

    public static Callable b(final Callable callable, final i iVar) {
        return new Callable() { // from class: com.dev47apps.obsdroidcam.jw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.vungle.ads.internal.executor.g.a(callable, iVar);
            }
        };
    }

    public static final Object a(Callable callable, gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(callable, "$command");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "$failFallback");
        try {
            return callable.call();
        } catch (OutOfMemoryError unused) {
            gwgpdjtfz.invoke();
            return null;
        }
    }
}
