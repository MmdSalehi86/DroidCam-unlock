package com.vungle.ads.internal.downloader;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final int a;
    public final Throwable b;
    public final int c;

    public b(int i, Exception exc, int i2) {
        N.m18278jtfZsNJMlC(exc, "cause");
        this.a = i;
        this.b = exc;
        this.c = i2;
    }

    public final Throwable a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("DownloadError(serverCode=");
        sbA.append(this.a);
        sbA.append(", reason=");
        sbA.append(this.c);
        sbA.append(", cause=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
