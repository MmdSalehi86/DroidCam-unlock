package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1272u0;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2553EcrQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class X4 {
    public static final InterfaceC2206gwGPDjtfZsNJM a(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
        return AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().plus(AbstractC1272u0.m21555zyhKqkFVOX((InterfaceC0912m0) interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq))));
    }

    public static final InterfaceC2206gwGPDjtfZsNJM a(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC2598aYbLdHgwGPDj interfaceC2598aYbLdHgwGPDj) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq);
        InterfaceC2553EcrQTnpuWeUzyh interfaceC2553EcrQTnpuWeUzyhM19724zyhKqkFVOX = interfaceC0912m0 != null ? AbstractC0450bl.m19724zyhKqkFVOX(interfaceC0912m0) : AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(interfaceC2553EcrQTnpuWeUzyhM19724zyhKqkFVOX.plus(C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB()).plus(interfaceC2598aYbLdHgwGPDj));
        return interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX == null ? AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(interfaceC2553EcrQTnpuWeUzyhM19724zyhKqkFVOX.plus(C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB())) : interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
    }

    public static final InterfaceC0912m0 a(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "block");
        return AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, C2350wGPDjtfZsNJMl.m25590ixm(), null, interfaceC1999vIEcrQ, 2, null);
    }

    public static final void a(com.dev47apps.obsdroidcam.S8 s8, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, AbstractC2983oc abstractC2983oc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new W4(s8, abstractC2983oc, null), 3, null);
    }

    public static final void a(C2502rQTnpuWeU c2502rQTnpuWeU, Object obj) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2502rQTnpuWeU, "<this>");
        if (c2502rQTnpuWeU.m25894eUzyhK()) {
            try {
                c2502rQTnpuWeU.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(obj));
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static final void a(List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX((InterfaceC0912m0) it.next(), null, 1, null);
        }
        list.clear();
    }
}
