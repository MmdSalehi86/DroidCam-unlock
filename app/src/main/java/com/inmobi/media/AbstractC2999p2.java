package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2999p2 implements Bj, InterfaceC2763g {
    public final AbstractC3101t1 a;
    public final E8 b;
    public final Nc c;

    public AbstractC2999p2(AbstractC3101t1 abstractC3101t1, E8 e8, Nc nc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(e8, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.a = abstractC3101t1;
        this.b = e8;
        this.c = nc;
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        this.c.a(new C3261z5(this.b), this);
    }
}
