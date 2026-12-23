package com.inmobi.media;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class M9 implements ThreadFactory {
    public final boolean a;
    public final String b;

    public M9(String str, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "name");
        this.a = z;
        this.b = "TIM-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "r");
        try {
            Thread thread = new Thread(runnable, this.b);
            thread.setDaemon(this.a);
            return thread;
        } catch (InternalError e) {
            e.toString();
            return null;
        }
    }
}
