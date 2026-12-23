package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;

/* JADX INFO: renamed from: com.inmobi.media.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2998p1 implements E8 {
    public final C3024q1 a;
    public final Context b;
    public final C3239y9 c;
    public final C2661c0 d;
    public final InterfaceC2206gwGPDjtfZsNJM e;
    public final C2919m0 f;

    public C2998p1(Context context, Tc tc, C3024q1 c3024q1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3024q1, "adManagerContext");
        this.a = c3024q1;
        C2972o1 c2972o1 = new C2972o1(InterfaceC2598aYbLdHgwGPDj.f23654jtfZsNJMlC, this);
        this.b = context;
        this.c = tc.a;
        C2661c0 c2661c0 = new C2661c0();
        this.d = c2661c0;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy().plus(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null)).plus(c2972o1));
        this.e = interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
        this.f = new C2919m0(interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, c3024q1, c2661c0);
    }

    @Override // com.inmobi.media.E8
    public final InterfaceC2206gwGPDjtfZsNJM a() {
        return this.e;
    }

    @Override // com.inmobi.media.E8
    public final C2919m0 b() {
        return this.f;
    }

    @Override // com.inmobi.media.E8
    public final InterfaceC3213x9 c() {
        return this.c;
    }
}
