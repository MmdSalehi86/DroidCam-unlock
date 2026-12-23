package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3013pg {
    public final Fg a;
    public final InterfaceC2909lg b;
    public final C3193wf c;
    public volatile EnumC2935mg d;
    public final ConcurrentHashMap e;

    public AbstractC3013pg(Fg fg, InterfaceC2909lg interfaceC2909lg, C3193wf c3193wf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3193wf, "networkHandler");
        this.a = fg;
        this.b = interfaceC2909lg;
        this.c = c3193wf;
        this.d = EnumC2935mg.STOPPED;
        this.e = new ConcurrentHashMap();
    }

    public static C2961ng a(C2806hg c2806hg, InterfaceC2650bf interfaceC2650bf) {
        String str = c2806hg.a;
        interfaceC2650bf.c();
        interfaceC2650bf.e();
        return new C2961ng(c2806hg, interfaceC2650bf.c(), interfaceC2650bf.e());
    }

    public abstract com.dev47apps.obsdroidcam.Ho b();

    public static AdConfig.PingsV2Config a() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getPingV2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b0, code lost:
    
        if (r5.invoke(r2, r3) == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C2806hg c2806hg, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2987og c2987og;
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ2;
        C2806hg c2806hg2 = c2806hg;
        if (abstractC1771ixm instanceof C2987og) {
            c2987og = (C2987og) abstractC1771ixm;
            int i = c2987og.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2987og.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2987og = new C2987og(this, abstractC1771ixm);
            }
        } else {
            c2987og = new C2987og(this, abstractC1771ixm);
        }
        Object objA = c2987og.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2987og.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            if (this.d == EnumC2935mg.STARTED) {
                if (this.e.containsKey(c2806hg2.b)) {
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                this.e.put(c2806hg2.b, c2806hg2.a);
                C3193wf c3193wf = this.c;
                c2987og.a = c2806hg2;
                interfaceC1999vIEcrQ2 = interfaceC1999vIEcrQ;
                c2987og.b = interfaceC1999vIEcrQ2;
                c2987og.e = 1;
                c3193wf.getClass();
                HashMap map = new HashMap(c2806hg2.c);
                map.put("User-Agent", AbstractC2757fj.c());
                objA = c3193wf.a.a.a(new Xe(c2806hg2.a, map, null, null, null, c2806hg2.d, 28), c2987og);
                if (objA != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (i2 == 1) {
            InterfaceC1999vIEcrQ interfaceC1999vIEcrQ3 = c2987og.b;
            C2806hg c2806hg3 = c2987og.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            interfaceC1999vIEcrQ2 = interfaceC1999vIEcrQ3;
            c2806hg2 = c2806hg3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2806hg2 = c2987og.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        this.e.remove(c2806hg2.b);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        C2961ng c2961ngA = a(c2806hg2, (InterfaceC2650bf) objA);
        c2987og.a = c2806hg2;
        c2987og.b = null;
        c2987og.e = 2;
    }

    public final Object a(AbstractC1771ixm abstractC1771ixm) {
        EnumC2935mg enumC2935mg = this.d;
        EnumC2935mg enumC2935mg2 = EnumC2935mg.STARTED;
        EnumC2935mg enumC2935mg3 = EnumC2935mg.STOPPED;
        Objects.toString(enumC2935mg);
        if (this.d == enumC2935mg3) {
            this.d = enumC2935mg2;
            com.dev47apps.obsdroidcam.Ho hoB = b();
            return hoB == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? hoB : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
