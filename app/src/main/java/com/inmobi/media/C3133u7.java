package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.u7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3133u7 extends AbstractC3013pg {
    public static final /* synthetic */ int h = 0;
    public final com.dev47apps.obsdroidcam.U8 f;
    public InterfaceC0912m0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3133u7(Fg fg, M8 m8, C3193wf c3193wf) {
        super(fg, m8, c3193wf);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(m8, "listener");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3193wf, "networkHandler");
        this.f = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    }

    @Override // com.inmobi.media.AbstractC3013pg
    public final com.dev47apps.obsdroidcam.Ho b() {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = L9.d;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new C3004p7(this, null), 3, null);
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new C3030q7(this, null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c6 -> B:34:0x00c9). Please report as a decompilation issue!!! */
    public final Object c(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2926m7 c2926m7;
        int i;
        long j;
        List listM25159SAaYbLdH;
        if (abstractC1771ixm instanceof C2926m7) {
            c2926m7 = (C2926m7) abstractC1771ixm;
            int i2 = c2926m7.e;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2926m7.e = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2926m7 = new C2926m7(this, abstractC1771ixm);
            }
        } else {
            c2926m7 = new C2926m7(this, abstractC1771ixm);
        }
        C2926m7 c2926m8 = c2926m7;
        Object objA = c2926m8.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c2926m8.e;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
            int high = AbstractC3013pg.a().getMaxBatchSize().getHigh();
            Fg fg = this.a;
            Integer numM25398RSAaYb = AbstractC2253ZsNJMlC.m25398RSAaYb(high);
            c2926m8.a = jCurrentTimeMillis;
            c2926m8.b = high;
            c2926m8.e = 1;
            Object objA2 = fg.a(numM25398RSAaYb, "high", jCurrentTimeMillis, c2926m8);
            if (objA2 != objM18390jtfZsNJMlC) {
                i = high;
                objA = objA2;
                j = jCurrentTimeMillis;
            }
            return objM18390jtfZsNJMlC;
        }
        if (i3 == 1) {
            i = c2926m8.b;
            j = c2926m8.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c2926m8.b;
            j = c2926m8.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objA) {
            if (!this.e.containsKey(((C2806hg) obj).b)) {
                arrayList.add(obj);
            }
        }
        listM25159SAaYbLdH = AbstractC2183aYbLdHgw.m25159SAaYbLdH(arrayList, i);
        if (!listM25159SAaYbLdH.isEmpty() || this.d != EnumC2935mg.STARTED) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
        listM25159SAaYbLdH.size();
        Iterator it = listM25159SAaYbLdH.iterator();
        while (it.hasNext()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2978o7(this, (C2806hg) it.next(), null), 3, null);
        }
        Fg fg2 = this.a;
        c2926m8.a = j;
        c2926m8.b = i;
        c2926m8.e = 2;
        long j2 = j;
        C2926m7 c2926m9 = c2926m8;
        objA = fg2.a(null, "high", j2, c2926m9);
        if (objA != objM18390jtfZsNJMlC) {
            j = j2;
            c2926m8 = c2926m9;
            ArrayList arrayList2 = new ArrayList();
            while (r1.hasNext()) {
                if (!this.e.containsKey(((C2806hg) obj).b)) {
                    arrayList2.add(obj);
                }
            }
            listM25159SAaYbLdH = AbstractC2183aYbLdHgw.m25159SAaYbLdH(arrayList2, i);
            if (!listM25159SAaYbLdH.isEmpty()) {
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objM18390jtfZsNJMlC;
        listM25159SAaYbLdH = (List) objA;
        if (!listM25159SAaYbLdH.isEmpty()) {
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3055r7 c3055r7;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C3055r7) {
            c3055r7 = (C3055r7) abstractC1771ixm;
            int i = c3055r7.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3055r7.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3055r7 = new C3055r7(this, abstractC1771ixm);
            }
        } else {
            c3055r7 = new C3055r7(this, abstractC1771ixm);
        }
        Object obj = c3055r7.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3055r7.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = this.f;
            c3055r7.a = u8;
            c3055r7.d = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, c3055r7) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.dev47apps.obsdroidcam.U8 u9 = c3055r7.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u9;
        }
        try {
            InterfaceC0912m0 interfaceC0912m0 = this.g;
            if (interfaceC0912m0 != null ? interfaceC0912m0.mo20345ixm() : false) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            long high = AbstractC3013pg.a().getInterval().getHigh();
            if (high <= 0) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = L9.d;
            C1451y c1451y = AbstractC2779gf.a;
            this.g = N3.a(interfaceC2206gwGPDjtfZsNJM, 0L, high * ((long) 1000), new C3081s7(this, null));
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(AbstractC1771ixm abstractC1771ixm) {
        C3107t7 c3107t7;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C3107t7) {
            c3107t7 = (C3107t7) abstractC1771ixm;
            int i = c3107t7.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3107t7.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3107t7 = new C3107t7(this, abstractC1771ixm);
            }
        } else {
            c3107t7 = new C3107t7(this, abstractC1771ixm);
        }
        Object obj = c3107t7.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3107t7.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = this.f;
            c3107t7.a = u9;
            c3107t7.d = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, c3107t7) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c3107t7.a;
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

    /* JADX WARN: Code duplicated, block: B:40:0x00a9 A[Catch: Error -> 0x003e, Exception -> 0x0041, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6 A[Catch: Error -> 0x003e, Exception -> 0x0041, PHI: r0 r4
  0x00b6: PHI (r0v18 java.lang.Object) = (r0v16 java.lang.Object), (r0v1 java.lang.Object) binds: [B:41:0x00b3, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00b6: PHI (r4v8 java.util.List) = (r4v6 java.util.List), (r4v11 java.util.List) binds: [B:41:0x00b3, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be A[Catch: Error -> 0x003e, Exception -> 0x0041, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca A[Catch: Error -> 0x003e, Exception -> 0x0041, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7 A[Catch: Error -> 0x003e, Exception -> 0x0041, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[Catch: Error -> 0x003e, Exception -> 0x0041, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2 A[Catch: Error -> 0x003e, Exception -> 0x0041, LOOP:0: B:57:0x00ec->B:59:0x00f2, LOOP_END, TryCatch #2 {Error -> 0x003e, Exception -> 0x0041, blocks: (B:14:0x0039, B:54:0x00df, B:23:0x004e, B:43:0x00b6, B:45:0x00be, B:47:0x00ca, B:50:0x00d7, B:51:0x00da, B:56:0x00e2, B:57:0x00ec, B:59:0x00f2, B:24:0x0052, B:38:0x00a0, B:40:0x00a9, B:27:0x0058, B:35:0x0091, B:30:0x005f, B:32:0x0068, B:60:0x010b), top: B:66:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dc, code lost:
    
        if (r0 == r3) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2848j7 c2848j7;
        int high;
        List list;
        Iterator it;
        EnumC2935mg enumC2935mg;
        Object objE;
        if (abstractC1771ixm instanceof C2848j7) {
            c2848j7 = (C2848j7) abstractC1771ixm;
            int i = c2848j7.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2848j7.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2848j7 = new C2848j7(this, abstractC1771ixm);
            }
        } else {
            c2848j7 = new C2848j7(this, abstractC1771ixm);
        }
        Object objB = c2848j7.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2848j7.e;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
                if (this.d == EnumC2935mg.STARTED) {
                    high = AbstractC3013pg.a().getMaxBatchSize().getHigh();
                    Fg fg = this.a;
                    long high2 = ((long) AbstractC3013pg.a().getExpiry().getHigh()) * 1000;
                    c2848j7.a = high;
                    c2848j7.e = 1;
                    if (fg.a(high2, c2848j7) == objM18390jtfZsNJMlC) {
                    }
                    return objM18390jtfZsNJMlC;
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 == 1) {
                high = c2848j7.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            } else {
                if (i2 == 2) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
                    list = (List) objB;
                    if (list.isEmpty()) {
                        Fg fg2 = this.a;
                        c2848j7.b = list;
                        c2848j7.e = 3;
                        objB = fg2.b("high", c2848j7);
                        if (objB == objM18390jtfZsNJMlC) {
                            if (((Number) objB).intValue() == 0) {
                                c2848j7.b = null;
                                c2848j7.e = 4;
                                enumC2935mg = EnumC2935mg.STOPPED;
                                if (this.d == EnumC2935mg.STARTED) {
                                    this.d = enumC2935mg;
                                    objE = e(c2848j7);
                                    if (objE != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                        objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                    }
                                } else {
                                    objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                            }
                        }
                        return objM18390jtfZsNJMlC;
                    }
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
                    list.size();
                    it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2900l7(this, (C2806hg) it.next(), null), 3, null);
                    }
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (i2 == 3) {
                    list = c2848j7.b;
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
                    if (((Number) objB).intValue() == 0) {
                        c2848j7.b = null;
                        c2848j7.e = 4;
                        enumC2935mg = EnumC2935mg.STOPPED;
                        if (this.d == EnumC2935mg.STARTED) {
                            this.d = enumC2935mg;
                            objE = e(c2848j7);
                            if (objE != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                        } else {
                            objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    }
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
                    list.size();
                    it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2900l7(this, (C2806hg) it.next(), null), 3, null);
                    }
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            Fg fg3 = this.a;
            Integer numM25398RSAaYb = AbstractC2253ZsNJMlC.m25398RSAaYb(high);
            c2848j7.e = 2;
            objB = fg3.b("high", numM25398RSAaYb, c2848j7);
            if (objB != objM18390jtfZsNJMlC) {
                list = (List) objB;
                if (list.isEmpty()) {
                    Fg fg4 = this.a;
                    c2848j7.b = list;
                    c2848j7.e = 3;
                    objB = fg4.b("high", c2848j7);
                    if (objB == objM18390jtfZsNJMlC) {
                        if (((Number) objB).intValue() == 0) {
                            c2848j7.b = null;
                            c2848j7.e = 4;
                            enumC2935mg = EnumC2935mg.STOPPED;
                            if (this.d == EnumC2935mg.STARTED) {
                                this.d = enumC2935mg;
                                objE = e(c2848j7);
                                if (objE != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                    objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                            } else {
                                objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                        }
                    }
                }
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
                list.size();
                it = list.iterator();
                while (it.hasNext()) {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2900l7(this, (C2806hg) it.next(), null), 3, null);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            return objM18390jtfZsNJMlC;
        } catch (Error e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
            e.getMessage();
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("u7", "TAG");
            e2.getMessage();
        }
    }
}
