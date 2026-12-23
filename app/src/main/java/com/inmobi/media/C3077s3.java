package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.inmobi.media.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3077s3 {
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(Z2 z2, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3051r3 c3051r3;
        String str;
        Exception e;
        Z2 z3 = z2;
        if (abstractC1771ixm instanceof C3051r3) {
            c3051r3 = (C3051r3) abstractC1771ixm;
            int i = c3051r3.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3051r3.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3051r3 = new C3051r3(this, abstractC1771ixm);
            }
        } else {
            c3051r3 = new C3051r3(this, abstractC1771ixm);
        }
        Object objA = c3051r3.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3051r3.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
            int i3 = z3.a;
            str = "access$getTAG$p(...)";
            Xe xe = new Xe(z3.b, E3.a(z3), new Ok(E3.c().getPingTimeout() * 1000, E3.c().getPingTimeout() * 1000, E3.c().getPingTimeout() * 1000), z3.c, null, z3.d, 16);
            try {
                F9 f9 = (F9) Ve.f.getValue();
                c3051r3.a = z3;
                c3051r3.d = 1;
                objA = f9.a.a(xe, c3051r3);
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } catch (CancellationException unused) {
                E3 e4 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", str);
                return EnumC2822i6.n;
            } catch (Exception e2) {
                e = e2;
                E3 e5 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", str);
                e.getMessage();
                return EnumC2822i6.d;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = c3051r3.a;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                str = "access$getTAG$p(...)";
            } catch (CancellationException unused2) {
                str = "access$getTAG$p(...)";
                E3 e6 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", str);
                return EnumC2822i6.n;
            } catch (Exception e7) {
                e = e7;
                str = "access$getTAG$p(...)";
                E3 e8 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", str);
                e.getMessage();
                return EnumC2822i6.d;
            }
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objA;
        E3 e9 = E3.a;
        if (Fl.a(interfaceC2650bf)) {
            return null;
        }
        int iC = interfaceC2650bf.c();
        if (200 <= iC && iC < 300) {
            return null;
        }
        if (!z3.d) {
            C2770g6 c2770g6 = EnumC2822i6.b;
            if (303 == iC || 302 == iC) {
                return null;
            }
        }
        EnumC2822i6.b.getClass();
        return C2770g6.a(iC);
    }
}
