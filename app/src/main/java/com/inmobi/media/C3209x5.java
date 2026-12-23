package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.inmobi.media.x5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3209x5 extends AbstractC3246yg {
    public final C3038qf d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3209x5(Fg fg) {
        super(fg);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        this.d = new C3038qf(fg, new C3157v5(this), this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (r13.a(r0) == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C2806hg c2806hg, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3183w5 c3183w5;
        if (abstractC1771ixm instanceof C3183w5) {
            c3183w5 = (C3183w5) abstractC1771ixm;
            int i = c3183w5.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3183w5.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3183w5 = new C3183w5(this, abstractC1771ixm);
            }
        } else {
            c3183w5 = new C3183w5(this, abstractC1771ixm);
        }
        Object objA = c3183w5.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3183w5.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("x5", "TAG");
            String str = c2806hg.b;
            String str2 = c2806hg.e;
            c3183w5.a = c2806hg;
            c3183w5.d = 1;
            objA = a(str2, c3183w5);
            if (objA != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            c2806hg = c3183w5.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        } else if (i2 == 2) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3038qf c3038qf = this.d;
            c3183w5.d = 3;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        C2806hg c2806hg2 = c2806hg;
        if (!((Boolean) objA).booleanValue()) {
            WeakReference weakReference = (WeakReference) this.b.get(c2806hg2.h);
            AbstractC3246yg.a(0, "Database capacity exceeded for pings", (short) 2248, c2806hg2, System.currentTimeMillis(), weakReference != null ? (InterfaceC3168vg) weakReference.get() : null);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Fg fg = this.a;
        c3183w5.a = null;
        c3183w5.d = 2;
        Object objA2 = fg.a.a("pings", Gg.a(c2806hg2), 4, c3183w5);
        if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (objA2 != objM18390jtfZsNJMlC) {
            C3038qf c3038qf2 = this.d;
            c3183w5.d = 3;
        }
        return objM18390jtfZsNJMlC;
    }
}
