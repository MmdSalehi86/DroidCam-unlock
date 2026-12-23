package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Ej {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final com.dev47apps.obsdroidcam.U8 b;

    public Ej(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    }

    public abstract Bj a();

    public abstract void a(Bj bj);

    public final void a(Bj bj, Bj bj2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bj, "newState");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bj2, "callerState");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new Cj(this, bj, bj2, null), 3, null);
    }

    public final void b(Bj bj, Bj bj2) {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(a(), bj2) && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(a(), bj)) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(getClass().getSimpleName(), "getSimpleName(...)");
            a().getClass();
            bj.getClass();
            a().c();
            a(bj);
            a().a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C2829id c2829id, Bj bj, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Dj dj;
        com.dev47apps.obsdroidcam.U8 u8;
        Bj bj2;
        if (abstractC1771ixm instanceof Dj) {
            dj = (Dj) abstractC1771ixm;
            int i = dj.f;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                dj.f = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                dj = new Dj(this, abstractC1771ixm);
            }
        } else {
            dj = new Dj(this, abstractC1771ixm);
        }
        Object obj = dj.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = dj.f;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = this.b;
            dj.a = c2829id;
            dj.b = bj;
            dj.c = u8;
            dj.f = 1;
            bj2 = c2829id;
            if (u8.mo18936EcrQTnpuWeUzy(null, dj) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.dev47apps.obsdroidcam.U8 u9 = dj.c;
            bj = dj.b;
            Bj bj3 = dj.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u9;
            bj2 = bj3;
        }
        try {
            b(bj2, bj);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }
}
