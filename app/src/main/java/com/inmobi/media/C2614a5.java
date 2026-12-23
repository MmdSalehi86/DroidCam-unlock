package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2614a5 extends B5 implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2614a5(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C5 c5) {
        super(c5);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c5, "listener");
        this.b = uncaughtExceptionHandler;
    }

    @Override // com.inmobi.media.B5
    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // com.inmobi.media.B5
    public final void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.b);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(thread, "t");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(th, "e");
        this.a.a(new C2640b5(thread, th));
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
