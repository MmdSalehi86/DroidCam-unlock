package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2812hm {
    public static final C2812hm a = new C2812hm();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, C3203x c3203x, ArrayList arrayList, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2786gm c2786gm;
        Ml ml;
        Sl e;
        Ml ml2;
        if (abstractC1771ixm instanceof C2786gm) {
            c2786gm = (C2786gm) abstractC1771ixm;
            int i = c2786gm.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2786gm.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2786gm = new C2786gm(this, abstractC1771ixm);
            }
        } else {
            c2786gm = new C2786gm(this, abstractC1771ixm);
        }
        Object obj = c2786gm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2786gm.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            G g = c3203x.b;
            ml = new Ml(g);
            C2734em c2734em = new C2734em(c3203x.b.a.b.getVastVideo(), ml, c3203x.a.c);
            try {
                Map mapA = Hk.a(g);
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("VastParseStart", mapA, EnumC3276zk.SDK);
                c2786gm.a = ml;
                try {
                    c2786gm.d = 1;
                    Object objA = c2734em.a(str, arrayList, c2786gm);
                    if (objA == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                    obj = objA;
                    ml2 = ml;
                } catch (Sl e2) {
                    e = e2;
                    short s = e.a;
                    Map mapA2 = Hk.a(ml.a);
                    mapA2.put("errorCode", Short.valueOf(s));
                    C3172vk c3172vk2 = C3172vk.a;
                    C3172vk.b("VastParseFailure", mapA2, EnumC3276zk.SDK);
                    throw e;
                }
            } catch (Sl e3) {
                e = e3;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ml2 = c2786gm.a;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } catch (Sl e4) {
                e = e4;
                ml = ml2;
                short s2 = e.a;
                Map mapA3 = Hk.a(ml.a);
                mapA3.put("errorCode", Short.valueOf(s2));
                C3172vk c3172vk3 = C3172vk.a;
                C3172vk.b("VastParseFailure", mapA3, EnumC3276zk.SDK);
                throw e;
            }
        }
        Map mapA4 = Hk.a(ml2.a);
        C3172vk c3172vk4 = C3172vk.a;
        C3172vk.b("VastParseSuccess", mapA4, EnumC3276zk.SDK);
        return obj;
    }
}
