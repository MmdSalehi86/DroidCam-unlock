package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.Config;

/* JADX INFO: renamed from: com.inmobi.media.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3027q4 {
    public final C3078s4 a;
    public final C3052r4 b;

    public C3027q4(C3078s4 c3078s4, C3052r4 c3052r4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3078s4, "configManagerState");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3052r4, "configManagerDI");
        this.a = c3078s4;
        this.b = c3052r4;
    }

    public final Config a(Class cls) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(cls, "clazz");
        String strA = B4.a(cls);
        Config config = (Config) this.a.b.get(strA);
        if (config == null) {
            String[] strArr = C3260z4.a;
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                if (this.a.b.get(str) == null) {
                    this.a.b.put(str, AbstractC3131u5.a(str));
                }
            }
            config = (Config) this.a.b.get(strA);
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b.a, null, null, new C2949n4(this, null), 3, null);
        }
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(config, "null cannot be cast to non-null type T of com.inmobi.media.core.config.manager.ConfigManager.getConfig");
        return config;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2975o4 c2975o4;
        if (abstractC1771ixm instanceof C2975o4) {
            c2975o4 = (C2975o4) abstractC1771ixm;
            int i = c2975o4.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2975o4.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2975o4 = new C2975o4(this, abstractC1771ixm);
            }
        } else {
            c2975o4 = new C2975o4(this, abstractC1771ixm);
        }
        Object obj = c2975o4.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2975o4.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            if (this.a.a.getAndSet(true)) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            c2975o4.c = 1;
            if (a(c2975o4) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        String[] strArr = C3260z4.a;
        for (int i3 = 0; i3 < 5; i3++) {
            String str = strArr[i3];
            if (this.a.b.get(str) == null) {
                this.a.b.put(str, AbstractC3131u5.a(str));
            }
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b.a, null, null, new C3001p4(this, null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2897l4 c2897l4;
        if (abstractC1771ixm instanceof C2897l4) {
            c2897l4 = (C2897l4) abstractC1771ixm;
            int i = c2897l4.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2897l4.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2897l4 = new C2897l4(this, abstractC1771ixm);
            }
        } else {
            c2897l4 = new C2897l4(this, abstractC1771ixm);
        }
        Object objA = c2897l4.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2897l4.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C2820i4 c2820i4 = (C2820i4) this.b.b.getValue();
            c2897l4.c = 1;
            objA = c2820i4.a(c2897l4);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        for (Config config : (Iterable) objA) {
            config.getType();
            this.a.b.put(config.getType(), config);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
