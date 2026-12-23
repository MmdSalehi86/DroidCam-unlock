package com.vungle.ads.internal.downloader;

import androidx.work.impl.utils.futures.TGgc.DkmxfR;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final void c(long j) {
        this.c = j;
    }

    public final void a(int i) {
        this.b = i;
    }

    public final void b(int i) {
        this.a = i;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Progress(status=");
        sbA.append(this.a);
        sbA.append(DkmxfR.sJuFKl);
        sbA.append(this.b);
        sbA.append(", startAt=");
        sbA.append(this.c);
        sbA.append(", readed=");
        sbA.append(this.d);
        sbA.append(", total=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public final void a(long j) {
        this.d = j;
    }

    public final void b(long j) {
        this.e = j;
    }
}
