package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class o {
    public final Handler a = new Handler(Looper.getMainLooper());

    public final void a(Runnable runnable, long j) {
        N.m18278jtfZsNJMlC(runnable, "runnable");
        this.a.postAtTime(runnable, SystemClock.uptimeMillis() + j);
    }
}
