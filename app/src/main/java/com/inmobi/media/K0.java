package com.inmobi.media;

/* JADX INFO: loaded from: classes3.dex */
public final class K0 implements Vg {
    public final /* synthetic */ M0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C2707dk c;
    public final /* synthetic */ String d;

    public K0(M0 m0, boolean z, C2707dk c2707dk, String str) {
        this.a = m0;
        this.b = z;
        this.c = c2707dk;
        this.d = str;
    }

    @Override // com.inmobi.media.Vg
    public final void onError(Exception exc) {
        this.a.a(exc, this.c);
    }

    @Override // com.inmobi.media.Vg
    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "result");
        this.a.a("file saved - " + str + " , isReporting - " + this.b);
        this.a.a(str, this.c, this.d, this.b);
    }
}
