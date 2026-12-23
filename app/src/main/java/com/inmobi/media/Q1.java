package com.inmobi.media;

import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0691h2;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0538dk;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1478yi;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Q1 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final ViewGroup b;
    public final com.dev47apps.obsdroidcam.T8 c;
    public final long d;
    public final InterfaceC3213x9 e;
    public InterfaceC0912m0 f;

    public Q1(long j, ViewGroup viewGroup, InterfaceC3213x9 interfaceC3213x9, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "observableView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "visibilityStateFlow");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = viewGroup;
        this.c = t8;
        this.d = j;
        this.e = interfaceC3213x9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r12.collect(r13, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d5, code lost:
    
        if (r14.collect(r4, r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Q1 q1, ViewGroup viewGroup, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        O1 o1;
        q1.getClass();
        if (abstractC1771ixm instanceof O1) {
            o1 = (O1) abstractC1771ixm;
            int i = o1.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                o1.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                o1 = new O1(q1, abstractC1771ixm);
            }
        } else {
            o1 = new O1(q1, abstractC1771ixm);
        }
        Object obj = o1.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = o1.c;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                throw new C0691h2();
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            throw new C0691h2();
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        F5.a.getClass();
        if (F5.B()) {
            InterfaceC3213x9 interfaceC3213x9 = q1.e;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WindowLifecycleHandler", "startObservingVisibility - Using window visibility observer (UDC+)");
            }
            InterfaceC0538dk interfaceC0538dkM22696xm = jtfZsNJMl.m22696xm(jtfZsNJMl.m22682EcrQTnpuWeU(jtfZsNJMl.m22690ixm(new dp(viewGroup, null)), C2350wGPDjtfZsNJMl.m25590ixm()), interfaceC2206gwGPDjtfZsNJM, InterfaceC1478yi.f20361zyhKqkFVOX.m21965zyhKqkFVOX(), AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(viewGroup.getWindowVisibility() == 0));
            P1 p1 = new P1(q1);
            o1.c = 1;
        } else {
            InterfaceC3213x9 interfaceC3213x10 = q1.e;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("WindowLifecycleHandler", "startObservingVisibility - Using window focus observer (pre-UDC)");
            }
            InterfaceC0538dk interfaceC0538dkM22696xm2 = jtfZsNJMl.m22696xm(jtfZsNJMl.m22682EcrQTnpuWeU(jtfZsNJMl.m22690ixm(new bp(viewGroup, null)), C2350wGPDjtfZsNJMl.m25590ixm()), interfaceC2206gwGPDjtfZsNJM, InterfaceC1478yi.f20361zyhKqkFVOX.m21965zyhKqkFVOX(), AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(viewGroup.isFocused()));
            C2694d7 c2694d7 = new C2694d7(q1.d, viewGroup, q1.e, interfaceC2206gwGPDjtfZsNJM, q1.c);
            o1.c = 2;
        }
        return objM18390jtfZsNJMlC;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final /* bridge */ /* synthetic */ Object emit(Object obj, vIEcrQTn viecrqtn) {
        return a(((Boolean) obj).booleanValue());
    }

    public final com.dev47apps.obsdroidcam.Ho a(boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("WindowLifecycleHandler", "AttachedStateCollector - view attachment state changed: " + z);
        }
        if (z) {
            InterfaceC3213x9 interfaceC3213x10 = this.e;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("WindowLifecycleHandler", "AttachedStateCollector - starting visibility observation");
            }
            this.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new N1(this, null), 3, null);
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.e;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a("WindowLifecycleHandler", "AttachedStateCollector - view detached, stopping observation");
            }
            this.c.setValue(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(false));
            P6.a(this.f);
            this.f = null;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
