package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2883kg {
    public static N8 b;
    public static C3209x5 c;
    public static final C2883kg a = new C2883kg();
    public static final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00da, code lost:
    
        if (r7 == r1) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2831ig c2831ig;
        com.dev47apps.obsdroidcam.Ho hoB;
        com.dev47apps.obsdroidcam.Ho hoB2;
        if (abstractC1771ixm instanceof C2831ig) {
            c2831ig = (C2831ig) abstractC1771ixm;
            int i = c2831ig.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2831ig.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2831ig = new C2831ig(this, abstractC1771ixm);
            }
        } else {
            c2831ig = new C2831ig(this, abstractC1771ixm);
        }
        Object obj = c2831ig.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2831ig.c;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        if (!((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getPingV2().getEnabled()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (d.compareAndSet(false, true)) {
            Fg fg = new Fg(AbstractC3083s9.b());
            b = new N8(fg);
            c = new C3209x5(fg);
            N8 n8 = b;
            if (n8 != null) {
                c2831ig.c = 1;
                C3133u7 c3133u7 = n8.d;
                c3133u7.getClass();
                EnumC2935mg enumC2935mg = EnumC2935mg.STARTED;
                if (c3133u7.d == EnumC2935mg.STOPPED) {
                    c3133u7.d = enumC2935mg;
                    hoB = c3133u7.b();
                    if (hoB != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        hoB = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                } else {
                    hoB = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (hoB != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    hoB = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (hoB != objM18390jtfZsNJMlC) {
                }
            }
            return objM18390jtfZsNJMlC;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        C3209x5 c3209x5 = c;
        if (c3209x5 != null) {
            c2831ig.c = 2;
            C3038qf c3038qf = c3209x5.d;
            c3038qf.getClass();
            EnumC2935mg enumC2935mg2 = EnumC2935mg.STARTED;
            if (c3038qf.d == EnumC2935mg.STOPPED) {
                c3038qf.d = enumC2935mg2;
                hoB2 = c3038qf.b();
                if (hoB2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    hoB2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else {
                hoB2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (hoB2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                hoB2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        if (r7 == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2857jg c2857jg;
        Object objE;
        Object objD;
        if (abstractC1771ixm instanceof C2857jg) {
            c2857jg = (C2857jg) abstractC1771ixm;
            int i = c2857jg.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2857jg.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2857jg = new C2857jg(this, abstractC1771ixm);
            }
        } else {
            c2857jg = new C2857jg(this, abstractC1771ixm);
        }
        Object obj = c2857jg.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2857jg.c;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (d.compareAndSet(true, false)) {
            N8 n8 = b;
            if (n8 != null) {
                c2857jg.c = 1;
                C3133u7 c3133u7 = n8.d;
                c3133u7.getClass();
                EnumC2935mg enumC2935mg = EnumC2935mg.STOPPED;
                if (c3133u7.d == EnumC2935mg.STARTED) {
                    c3133u7.d = enumC2935mg;
                    objE = c3133u7.e(c2857jg);
                    if (objE != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                } else {
                    objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objE != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objE = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objE != objM18390jtfZsNJMlC) {
                }
            }
            return objM18390jtfZsNJMlC;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        C3209x5 c3209x5 = c;
        if (c3209x5 != null) {
            c2857jg.c = 2;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("x5", "TAG");
            C3038qf c3038qf = c3209x5.d;
            c3038qf.getClass();
            EnumC2935mg enumC2935mg2 = EnumC2935mg.STOPPED;
            if (c3038qf.d == EnumC2935mg.STARTED) {
                c3038qf.d = enumC2935mg2;
                objD = c3038qf.d(c2857jg);
                if (objD != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else {
                objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objD != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objD = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
