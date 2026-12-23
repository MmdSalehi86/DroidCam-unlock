package com.vungle.ads.internal.task;

import com.dev47apps.obsdroidcam.N;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Runnable {
    public WeakReference a;

    public r(WeakReference weakReference) {
        N.m18278jtfZsNJMlC(weakReference, "runner");
        this.a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = (s) this.a.get();
        if (sVar != null) {
            sVar.a();
        }
    }
}
