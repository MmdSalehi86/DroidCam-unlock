package com.vungle.ads.internal.executor;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.vungle.ads.internal.task.j {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ Runnable b;

    public e(Runnable runnable, Runnable runnable2) {
        this.a = runnable;
        this.b = runnable2;
    }

    @Override // com.vungle.ads.internal.task.j
    public final int a() {
        return ((com.vungle.ads.internal.task.j) this.a).a();
    }

    @Override // com.vungle.ads.internal.task.j, java.lang.Comparable
    public final int compareTo(Object obj) {
        N.m18278jtfZsNJMlC(obj, "other");
        if (!(obj instanceof com.vungle.ads.internal.task.j)) {
            return 0;
        }
        return N.m18279qkFVOXoBRSAaY(((com.vungle.ads.internal.task.j) obj).a(), a());
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = j.b;
        Runnable runnable = this.a;
        Runnable runnable2 = this.b;
        try {
            runnable.run();
        } catch (OutOfMemoryError unused) {
            runnable2.run();
        }
    }
}
