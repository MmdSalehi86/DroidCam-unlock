package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class M7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ V7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7(vIEcrQTn viecrqtn, V7 v7) {
        super(2, viecrqtn);
        this.a = v7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new M7(viecrqtn, this.a);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new M7((vIEcrQTn) obj2, this.a).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (this.a.b() == Jg.STATE_PLAYBACK_COMPLETED) {
            this.a.p.mo7341OXoBRSAaYbL(0L);
            V7 v7 = this.a;
            v7.l.set(Jg.STATE_PREPARED);
        }
        C2617a8 c2617a8 = this.a.y;
        if (c2617a8.e) {
            c2617a8.a();
            c2617a8.d.a();
        } else {
            X4.a(c2617a8.a, new Z7(c2617a8, null));
        }
        C6 c6 = this.a.x;
        if (!c6.d.getAndSet(true)) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = c6.b;
            long j = c6.k;
            A6 a6 = new A6(c6, null);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a6, "action");
            c6.e = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB(), null, new K3(j, null, a6), 2, null);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = c6.b;
            long j2 = c6.l;
            B6 b6 = new B6(c6, null);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM2, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(b6, "action");
            c6.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM2, C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB(), null, new K3(j2, null, b6), 2, null);
        }
        this.a.p.mo7340qkFVOXoBRSAaY();
        V7 v8 = this.a;
        v8.l.set(Jg.STATE_PLAYING);
        V7 v9 = this.a;
        v9.a(new Gn(v9.p.getCurrentPosition()));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
