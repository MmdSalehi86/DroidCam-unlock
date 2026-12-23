package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3206x2 implements G8 {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final Wn b;
    public final com.dev47apps.obsdroidcam.T8 c;
    public final com.dev47apps.obsdroidcam.U8 d;
    public final AtomicBoolean e;
    public InterfaceC0912m0 f;
    public final Se g;

    public AbstractC3206x2(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Tn tn, Wn wn, com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tn, "viewabilityModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wn, "viewabilityCriteria");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "lifecycleObserver");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = wn;
        this.c = t8;
        this.d = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
        this.e = new AtomicBoolean(false);
        this.g = new Se(interfaceC2206gwGPDjtfZsNJM, tn);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(AbstractC3206x2 abstractC3206x2, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3102t2 c3102t2;
        com.dev47apps.obsdroidcam.U8 u8;
        abstractC3206x2.getClass();
        if (abstractC1771ixm instanceof C3102t2) {
            c3102t2 = (C3102t2) abstractC1771ixm;
            int i = c3102t2.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3102t2.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3102t2 = new C3102t2(abstractC3206x2, abstractC1771ixm);
            }
        } else {
            c3102t2 = new C3102t2(abstractC3206x2, abstractC1771ixm);
        }
        Object obj = c3102t2.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3102t2.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = abstractC3206x2.d;
            c3102t2.a = u9;
            c3102t2.d = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, c3102t2) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c3102t2.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            C2633ao c2633aoC = abstractC3206x2.c();
            Ng ng = c2633aoC.a;
            ng.f.set(true);
            P6.a(ng.e);
            ng.e = null;
            P6.a(c2633aoC.d.a);
            c2633aoC.d.a = null;
            P6.a(c2633aoC.e);
            c2633aoC.e = null;
            abstractC3206x2.g.b();
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(AbstractC3206x2 abstractC3206x2, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3128u2 c3128u2;
        com.dev47apps.obsdroidcam.U8 u8;
        abstractC3206x2.getClass();
        if (abstractC1771ixm instanceof C3128u2) {
            c3128u2 = (C3128u2) abstractC1771ixm;
            int i = c3128u2.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3128u2.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3128u2 = new C3128u2(abstractC3206x2, abstractC1771ixm);
            }
        } else {
            c3128u2 = new C3128u2(abstractC3206x2, abstractC1771ixm);
        }
        Object obj = c3128u2.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3128u2.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = abstractC3206x2.d;
            c3128u2.a = u9;
            c3128u2.d = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, c3128u2) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c3128u2.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            if (abstractC3206x2.e.get()) {
                abstractC3206x2.g.a();
            } else {
                abstractC3206x2.g.b();
            }
            if (abstractC3206x2.e.get()) {
                Ng ng = abstractC3206x2.c().a;
                ng.f.set(false);
                ng.a();
            } else {
                Ng ng2 = abstractC3206x2.c().a;
                ng2.b.setValue(EnumC2943mo.HIDDEN);
                ng2.f.set(true);
                P6.a(ng2.e);
                ng2.e = null;
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    public abstract C2633ao c();

    @Override // com.inmobi.media.G8
    public final void a() {
        this.e.set(false);
        this.g.b();
        C2633ao c2633aoC = c();
        Ng ng = c2633aoC.a;
        ng.f.set(true);
        P6.a(ng.e);
        ng.e = null;
        P6.a(c2633aoC.d.a);
        c2633aoC.d.a = null;
        P6.a(c2633aoC.e);
        c2633aoC.e = null;
        P6.a(this.f);
        this.f = null;
    }

    @Override // com.inmobi.media.G8
    public final crQTnpuWeUzyh b() {
        if (this.f == null) {
            this.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new C3076s2(this.c, null, this), 3, null);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        C2633ao c2633aoC = c();
        if (c2633aoC.e == null) {
            Ng ng = c2633aoC.a;
            ng.a();
            c2633aoC.e = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2633aoC.b.a, null, null, new Yn(ng.b, null, c2633aoC), 3, null);
            com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return jtfZsNJMl.m22686DjtfZsNJMl(jtfZsNJMl.m22684lCixm(c2633aoC.c, new C3154v2(this, null)), new C3180w2(this, null));
    }
}
