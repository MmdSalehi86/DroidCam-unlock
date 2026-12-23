package com.inmobi.media;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3038qf extends AbstractC3013pg {
    public final com.dev47apps.obsdroidcam.U8 f;
    public InterfaceC0912m0 g;

    @Override // com.inmobi.media.AbstractC3013pg
    public final com.dev47apps.obsdroidcam.Ho b() {
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2934mf(this, null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2960nf c2960nf;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C2960nf) {
            c2960nf = (C2960nf) abstractC1771ixm;
            int i = c2960nf.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2960nf.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2960nf = new C2960nf(this, abstractC1771ixm);
            }
        } else {
            c2960nf = new C2960nf(this, abstractC1771ixm);
        }
        Object obj = c2960nf.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2960nf.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = this.f;
            c2960nf.a = u8;
            c2960nf.d = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, c2960nf) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.dev47apps.obsdroidcam.U8 u9 = c2960nf.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u9;
        }
        try {
            InterfaceC0912m0 interfaceC0912m0 = this.g;
            if (interfaceC0912m0 != null) {
                com.dev47apps.obsdroidcam.N.m18273ixm(interfaceC0912m0);
                if (interfaceC0912m0.mo20342RSAaYb()) {
                    InterfaceC0912m0 interfaceC0912m1 = this.g;
                    com.dev47apps.obsdroidcam.N.m18273ixm(interfaceC0912m1);
                    if (!interfaceC0912m1.isCancelled()) {
                    }
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            long normal = AbstractC3013pg.a().getInterval().getNormal();
            if (normal <= 0) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            this.g = N3.a(L9.c, 0L, normal * ((long) 1000), new C2986of(this, null));
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(AbstractC1771ixm abstractC1771ixm) {
        C3012pf c3012pf;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C3012pf) {
            c3012pf = (C3012pf) abstractC1771ixm;
            int i = c3012pf.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3012pf.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3012pf = new C3012pf(this, abstractC1771ixm);
            }
        } else {
            c3012pf = new C3012pf(this, abstractC1771ixm);
        }
        Object obj = c3012pf.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3012pf.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = this.f;
            c3012pf.a = u9;
            c3012pf.d = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, c3012pf) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c3012pf.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            InterfaceC0912m0 interfaceC0912m0 = this.g;
            if (interfaceC0912m0 != null) {
                InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
            }
            this.g = null;
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3038qf(Fg fg, C3157v5 c3157v5, C3193wf c3193wf) {
        super(fg, c3157v5, c3193wf);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3157v5, xcsxTCsNzokgj.kmBidjFHaENyTJK);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3193wf, "networkHandler");
        this.f = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5 A[PHI: r2 r14
  0x00a5: PHI (r2v8 java.util.List) = (r2v6 java.util.List), (r2v11 java.util.List) binds: [B:31:0x00a2, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r14v16 java.lang.Object) = (r14v13 java.lang.Object), (r14v1 java.lang.Object) binds: [B:31:0x00a2, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db A[LOOP:0: B:47:0x00d5->B:49:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        if (r14 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2856jf c2856jf;
        int normal;
        List list;
        Iterator it;
        EnumC2935mg enumC2935mg;
        Object objD;
        if (abstractC1771ixm instanceof C2856jf) {
            c2856jf = (C2856jf) abstractC1771ixm;
            int i = c2856jf.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2856jf.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2856jf = new C2856jf(this, abstractC1771ixm);
            }
        } else {
            c2856jf = new C2856jf(this, abstractC1771ixm);
        }
        Object objA = c2856jf.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2856jf.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            if (this.d == EnumC2935mg.STARTED) {
                normal = AbstractC3013pg.a().getMaxBatchSize().getNormal();
                Fg fg = this.a;
                long normal2 = ((long) AbstractC3013pg.a().getExpiry().getNormal()) * 1000;
                c2856jf.a = normal;
                c2856jf.e = 1;
                if (fg.a(normal2, c2856jf) != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (i2 == 1) {
            normal = c2856jf.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        } else {
            if (i2 == 2) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                list = (List) objA;
                if (list.isEmpty()) {
                    Fg fg2 = this.a;
                    c2856jf.b = list;
                    c2856jf.e = 3;
                    objA = fg2.b("normal", c2856jf);
                    if (objA != objM18390jtfZsNJMlC) {
                        if (((Number) objA).intValue() == 0) {
                            c2856jf.b = null;
                            c2856jf.e = 4;
                            enumC2935mg = EnumC2935mg.STOPPED;
                            if (this.d == EnumC2935mg.STARTED) {
                                this.d = enumC2935mg;
                                objD = d(c2856jf);
                                if (objD != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                    objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                            } else {
                                objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                        }
                    }
                    return objM18390jtfZsNJMlC;
                }
                it = list.iterator();
                while (it.hasNext()) {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2908lf(this, (C2806hg) it.next(), null), 3, null);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 == 3) {
                list = c2856jf.b;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                if (((Number) objA).intValue() == 0) {
                    c2856jf.b = null;
                    c2856jf.e = 4;
                    enumC2935mg = EnumC2935mg.STOPPED;
                    if (this.d == EnumC2935mg.STARTED) {
                        this.d = enumC2935mg;
                        objD = d(c2856jf);
                        if (objD != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                            objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    } else {
                        objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2908lf(this, (C2806hg) it.next(), null), 3, null);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        Fg fg3 = this.a;
        Integer numM25398RSAaYb = AbstractC2253ZsNJMlC.m25398RSAaYb(normal);
        c2856jf.e = 2;
        objA = fg3.a("normal", numM25398RSAaYb, c2856jf);
        if (objA != objM18390jtfZsNJMlC) {
            list = (List) objA;
            if (list.isEmpty()) {
                Fg fg4 = this.a;
                c2856jf.b = list;
                c2856jf.e = 3;
                objA = fg4.b("normal", c2856jf);
                if (objA != objM18390jtfZsNJMlC) {
                    if (((Number) objA).intValue() == 0) {
                        c2856jf.b = null;
                        c2856jf.e = 4;
                        enumC2935mg = EnumC2935mg.STOPPED;
                        if (this.d == EnumC2935mg.STARTED) {
                            this.d = enumC2935mg;
                            objD = d(c2856jf);
                            if (objD != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                        } else {
                            objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    }
                }
            }
            it = list.iterator();
            while (it.hasNext()) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2908lf(this, (C2806hg) it.next(), null), 3, null);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objM18390jtfZsNJMlC;
    }
}
