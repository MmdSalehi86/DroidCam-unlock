package com.vungle.ads.internal.network;

import androidx.coordinatorlayout.vvWU.tyUi;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C2102zyhKqkFVOXoB;
import com.dev47apps.obsdroidcam.C2303MlCixm;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.Z0;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.p1;
import com.vungle.ads.internal.model.t1;
import com.vungle.ads.internal.model.v2;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public static final A0 c = Z0.m19447EcrQTnpuWeUzy(null, b0.a, 1, null);
    public final InterfaceC2377fZsNJMl.zyhKqkFVOX a;
    public final com.vungle.ads.internal.network.converters.b b;

    public c0(C0333Ua c0333Ua) {
        N.m18278jtfZsNJMlC(c0333Ua, "okHttpClient");
        this.a = c0333Ua;
        this.b = new com.vungle.ads.internal.network.converters.b();
    }

    public static C1250tf.zyhKqkFVOX a(c0 c0Var, String str, String str2, String str3, Map map, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        c0Var.getClass();
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21477zyhKqkFVOX = new C1250tf.zyhKqkFVOX().m21470lCixm(str2).m21477zyhKqkFVOX("User-Agent", str).m21477zyhKqkFVOX("Vungle-Version", "7.1.0").m21477zyhKqkFVOX("Content-Type", "application/json");
        if (map != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21469lCixm(C2303MlCixm.f23048EcrQTnpuWeUz.m25489qkFVOXoBRSAaY(map));
        }
        if (str3 != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-Vungle-Placement-Ref-Id", str3);
        }
        String strC = d0.c();
        if (strC != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-VUNGLE-APP-VERSION", strC);
        }
        String strB = d0.b();
        if (strB != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-Vungle-App-Id", strB);
        }
        return zyhkqkfvoxM21477zyhKqkFVOX;
    }

    public final m b(String str, String str2, t1 t1Var) {
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "path");
        N.m18278jtfZsNJMlC(t1Var, "body");
        try {
            A0 a0 = c;
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(t1.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            try {
                return new m(this.a.mo18975zyhKqkFVOX(a(this, str, str2, null, null, 12).m21478YbLdHgwGPDjtfZsN(AbstractC1295uf.Companion.m21595lCixm(a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, t1Var), null)).m21464EcrQTnpuWeUzy()), new com.vungle.ads.internal.network.converters.d(AbstractC0399af.m19657fZsNJMl(v2.class)));
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    public final m c(String str, String str2, t1 t1Var) {
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "path");
        N.m18278jtfZsNJMlC(t1Var, "body");
        try {
            A0 a0 = c;
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(t1.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            try {
                return new m(this.a.mo18975zyhKqkFVOX(a(this, str, str2, null, null, 12).m21478YbLdHgwGPDjtfZsN(AbstractC1295uf.Companion.m21595lCixm(a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, t1Var), null)).m21464EcrQTnpuWeUzy()), this.b);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    public final m b(String str, String str2, AbstractC1295uf abstractC1295uf) {
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "path");
        N.m18278jtfZsNJMlC(abstractC1295uf, "requestBody");
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21477zyhKqkFVOX = new C1250tf.zyhKqkFVOX().m21474ixm(C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24749RSAaYb(str2).m24731fZsNJMl().m24776zyhKqkFVOX()).m21477zyhKqkFVOX("User-Agent", str).m21477zyhKqkFVOX("Vungle-Version", "7.1.0").m21477zyhKqkFVOX("Content-Type", "application/x-protobuf");
        String strB = d0.b();
        if (strB != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-Vungle-App-Id", strB);
        }
        String strC = d0.c();
        if (strC != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-VUNGLE-APP-VERSION", strC);
        }
        return new m(this.a.mo18975zyhKqkFVOX(zyhkqkfvoxM21477zyhKqkFVOX.m21478YbLdHgwGPDjtfZsN(abstractC1295uf).m21464EcrQTnpuWeUzy()), this.b);
    }

    public final m a(String str, String str2, t1 t1Var) {
        List listA;
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "path");
        N.m18278jtfZsNJMlC(t1Var, "body");
        try {
            A0 a0 = c;
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(t1.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String strMo16912EcrQTnpuWeUzy = a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, t1Var);
            p1 p1VarC = t1Var.c();
            try {
                return new m(this.a.mo18975zyhKqkFVOX(a(this, str, str2, (p1VarC == null || (listA = p1VarC.a()) == null) ? null : (String) AbstractC2183aYbLdHgw.m25150OXoBRS(listA), null, 8).m21478YbLdHgwGPDjtfZsN(AbstractC1295uf.Companion.m21595lCixm(strMo16912EcrQTnpuWeUzy, null)).m21464EcrQTnpuWeUzy()), new com.vungle.ads.internal.network.converters.d(AbstractC0399af.m19657fZsNJMl(h0.class)));
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    public final m a(String str, String str2, g gVar, Map map, AbstractC1295uf abstractC1295uf) {
        C1250tf c1250tfM21464EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "url");
        N.m18278jtfZsNJMlC(gVar, "requestType");
        C1250tf.zyhKqkFVOX zyhkqkfvoxA = a(this, str, str2, null, map, 4);
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            c1250tfM21464EcrQTnpuWeUzy = zyhkqkfvoxA.m21466RSAaYb().m21464EcrQTnpuWeUzy();
        } else {
            if (iOrdinal != 1) {
                throw new C0572ea();
            }
            if (abstractC1295uf == null) {
                abstractC1295uf = AbstractC1295uf.zyhKqkFVOX.m21589RSAaYbLdHgwGP(AbstractC1295uf.Companion, new byte[0], null, 0, 0, 6, null);
            }
            c1250tfM21464EcrQTnpuWeUzy = zyhkqkfvoxA.m21478YbLdHgwGPDjtfZsN(abstractC1295uf).m21464EcrQTnpuWeUzy();
        }
        return new m(this.a.mo18975zyhKqkFVOX(c1250tfM21464EcrQTnpuWeUzy), this.b);
    }

    public final m a(String str, String str2, AbstractC1295uf abstractC1295uf) {
        N.m18278jtfZsNJMlC(str, "ua");
        N.m18278jtfZsNJMlC(str2, "path");
        N.m18278jtfZsNJMlC(abstractC1295uf, tyUi.CptuuuHzmA);
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21477zyhKqkFVOX = new C1250tf.zyhKqkFVOX().m21474ixm(C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24749RSAaYb(str2).m24731fZsNJMl().m24776zyhKqkFVOX()).m21477zyhKqkFVOX("User-Agent", str).m21477zyhKqkFVOX("Vungle-Version", "7.1.0").m21477zyhKqkFVOX("Content-Type", "application/x-protobuf");
        String strB = d0.b();
        if (strB != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-Vungle-App-Id", strB);
        }
        String strC = d0.c();
        if (strC != null) {
            zyhkqkfvoxM21477zyhKqkFVOX.m21477zyhKqkFVOX("X-VUNGLE-APP-VERSION", strC);
        }
        return new m(this.a.mo18975zyhKqkFVOX(zyhkqkfvoxM21477zyhKqkFVOX.m21478YbLdHgwGPDjtfZsN(abstractC1295uf).m21464EcrQTnpuWeUzy()), this.b);
    }

    public final m a(AbstractC1295uf abstractC1295uf) {
        N.m18278jtfZsNJMlC("https://events.ads.vungle.com/rtadebugging", "path");
        N.m18278jtfZsNJMlC(abstractC1295uf, "requestBody");
        return new m(this.a.mo18975zyhKqkFVOX(a(this, "debug", C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24749RSAaYb("https://events.ads.vungle.com/rtadebugging").m24731fZsNJMl().m24776zyhKqkFVOX().toString(), null, null, 12).m21478YbLdHgwGPDjtfZsN(abstractC1295uf).m21464EcrQTnpuWeUzy()), this.b);
    }
}
