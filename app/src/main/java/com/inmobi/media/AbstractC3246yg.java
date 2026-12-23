package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3246yg {
    public final Fg a;
    public final ConcurrentHashMap b;
    public final C3193wf c;

    public AbstractC3246yg(Fg fg) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        this.a = fg;
        this.b = new ConcurrentHashMap();
        this.c = new C3193wf(a());
    }

    public static void a(C2806hg c2806hg, short s) {
        Bi bi = c2806hg.k;
        if (bi == null) {
            C2680cj c2680cj = AbstractC3272zg.a;
            AbstractC3272zg.a("PingFailed", com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", c2806hg.e), AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf(s)), AbstractC1393wn.m21734zyhKqkFVOX("retryCount", Integer.valueOf(c2806hg.g))));
            return;
        }
        Hi hi = new Hi(bi);
        String str = c2806hg.e;
        int i = c2806hg.g;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "priority");
        Map mapA = hi.a();
        mapA.put("errorCode", Short.valueOf(s));
        mapA.put("trigger", str);
        mapA.put("retryCount", String.valueOf(i));
        AbstractC3272zg.a("PingFailed", mapA);
    }

    public static AdConfig.PingsV2Config a() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getPingV2();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
    
        if (r12 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c3, code lost:
    
        if (r12 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) {
        C3220xg c3220xg;
        C2806hg c2806hg;
        int i;
        if (abstractC1771ixm instanceof C3220xg) {
            c3220xg = (C3220xg) abstractC1771ixm;
            int i2 = c3220xg.d;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3220xg.d = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3220xg = new C3220xg(this, abstractC1771ixm);
            }
        } else {
            c3220xg = new C3220xg(this, abstractC1771ixm);
        }
        Object objA = c3220xg.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3220xg.d;
        boolean z = true;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            Fg fg = this.a;
            c3220xg.a = str;
            c3220xg.d = 1;
            C3057r9 c3057r9 = fg.a;
            c3057r9.getClass();
            objA = c3057r9.a(new C2825i9(c3057r9, "SELECT COUNT(*) FROM pings", null), c3220xg);
            if (objA != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                str = c3220xg.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                c2806hg = (C2806hg) objA;
                if (c2806hg == null) {
                    Fg fg2 = this.a;
                    c3220xg.a = str;
                    c3220xg.d = 3;
                    objA = fg2.a("high", c3220xg);
                }
                if (c2806hg != null) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "high")) {
                        i = 2259;
                    } else {
                        i = 2260;
                    }
                    a(c2806hg, (short) i);
                } else {
                    z = false;
                }
                return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c3220xg.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                c2806hg = (C2806hg) objA;
                if (c2806hg != null) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "high")) {
                        i = 2259;
                    } else {
                        i = 2260;
                    }
                    a(c2806hg, (short) i);
                } else {
                    z = false;
                }
                return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
            }
            str = c3220xg.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            c2806hg = (C2806hg) objA;
            if (c2806hg != null) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "high")) {
                    i = 2259;
                } else {
                    i = 2260;
                }
                a(c2806hg, (short) i);
            } else {
                z = false;
            }
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
        }
        str = c3220xg.a;
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        if (((Number) objA).intValue() < a().getMaxEntries()) {
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
        }
        C2680cj c2680cj = AbstractC3272zg.a;
        AbstractC3272zg.a("PingDBMaxLimitReached", new LinkedHashMap());
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "high")) {
            Fg fg3 = this.a;
            c3220xg.a = str;
            c3220xg.d = 2;
            objA = fg3.a("normal", c3220xg);
            if (objA != objM18390jtfZsNJMlC) {
                c2806hg = (C2806hg) objA;
                if (c2806hg == null) {
                    Fg fg4 = this.a;
                    c3220xg.a = str;
                    c3220xg.d = 3;
                    objA = fg4.a("high", c3220xg);
                }
                if (c2806hg != null) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "high")) {
                        i = 2259;
                    } else {
                        i = 2260;
                    }
                    a(c2806hg, (short) i);
                } else {
                    z = false;
                }
                return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
            }
        } else {
            Fg fg5 = this.a;
            c3220xg.a = str;
            c3220xg.d = 4;
            objA = fg5.a("normal", c3220xg);
        }
        return objM18390jtfZsNJMlC;
    }

    public static void a(int i, String str, short s, C2806hg c2806hg, long j, InterfaceC3168vg interfaceC3168vg) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2806hg, "ping");
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3246yg.class.getSimpleName(), "getSimpleName(...)");
        String str2 = c2806hg.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3246yg.class.getSimpleName(), "getSimpleName(...)");
        Objects.toString(interfaceC3168vg);
        if (interfaceC3168vg != null) {
            ((C3142ug) interfaceC3168vg).a(c2806hg, i, str, c2806hg.g, j);
        } else {
            a(c2806hg, s);
        }
    }

    public static void a(C2961ng c2961ng, InterfaceC3168vg interfaceC3168vg) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3246yg.class.getSimpleName(), "getSimpleName(...)");
        String str = c2961ng.a.a;
        Objects.toString(interfaceC3168vg);
        if (interfaceC3168vg != null) {
            ((C3142ug) interfaceC3168vg).a(c2961ng.a, c2961ng.b, c2961ng.d);
            return;
        }
        C2806hg c2806hg = c2961ng.a;
        Bi bi = c2806hg.k;
        if (bi != null) {
            Hi hi = new Hi(bi);
            String str2 = c2806hg.e;
            long j = c2806hg.i;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "priority");
            Map mapA = hi.a();
            mapA.put("trigger", str2);
            mapA.put("latency", Long.valueOf(j));
            AbstractC3272zg.a("PingSuccess", mapA);
            return;
        }
        C2680cj c2680cj = AbstractC3272zg.a;
        AbstractC3272zg.a("PingSuccess", com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", c2806hg.e), AbstractC1393wn.m21734zyhKqkFVOX("retryCount", Integer.valueOf(c2806hg.g))));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a(C2961ng c2961ng, InterfaceC3168vg interfaceC3168vg, vIEcrQTn viecrqtn) {
        C3194wg c3194wg;
        int maxRetries;
        C0239Ib c0239Ib;
        C2806hg c2806hg;
        C2806hg c2806hg2;
        InterfaceC3168vg interfaceC3168vg2;
        C2961ng c2961ng2 = c2961ng;
        InterfaceC3168vg interfaceC3168vg3 = interfaceC3168vg;
        if (viecrqtn instanceof C3194wg) {
            c3194wg = (C3194wg) viecrqtn;
            int i = c3194wg.f;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3194wg.f = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3194wg = new C3194wg(this, viecrqtn);
            }
        } else {
            c3194wg = new C3194wg(this, viecrqtn);
        }
        C3194wg c3194wg2 = c3194wg;
        Object obj = c3194wg2.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3194wg2.f;
        if (i2 != 0) {
            if (i2 == 1) {
                InterfaceC3168vg interfaceC3168vg4 = c3194wg2.b;
                C2961ng c2961ng3 = c3194wg2.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                interfaceC3168vg2 = interfaceC3168vg4;
                c2961ng2 = c2961ng3;
                a(c2961ng2.b, "Redirect URL is malformed", (short) 2258, c2961ng2.a, c2961ng2.d, interfaceC3168vg2);
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 == 2) {
                C2806hg c2806hg3 = c3194wg2.c;
                interfaceC3168vg3 = c3194wg2.b;
                C2961ng c2961ng4 = c3194wg2.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                c2806hg2 = c2806hg3;
                c2961ng2 = c2961ng4;
                a(c2961ng2.b, c2961ng2.c, (short) 2249, c2806hg2, c2961ng2.d, interfaceC3168vg3);
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2806hg c2806hg4 = c3194wg2.c;
            interfaceC3168vg3 = c3194wg2.b;
            C2961ng c2961ng5 = c3194wg2.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            c2806hg = c2806hg4;
            c2961ng2 = c2961ng5;
            a(c2961ng2.b, c2961ng2.c, (short) 2247, c2806hg, c2961ng2.d, interfaceC3168vg3);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        String str = c2961ng2.a.a;
        int i3 = c2961ng2.b;
        C2770g6 c2770g6 = EnumC2822i6.b;
        if (i3 == 178) {
            String str2 = c2961ng2.a.a;
            Fg fg = this.a;
            C2806hg c2806hg5 = c2961ng2.a;
            c3194wg2.a = c2961ng2;
            c3194wg2.b = interfaceC3168vg3;
            c3194wg2.f = 1;
            Object objA = fg.a.a("pings", "id=?", new String[]{c2806hg5.b}, c3194wg2);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA != objM18390jtfZsNJMlC) {
                interfaceC3168vg2 = interfaceC3168vg3;
                a(c2961ng2.b, "Redirect URL is malformed", (short) 2258, c2961ng2.a, c2961ng2.d, interfaceC3168vg2);
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            C2806hg c2806hg6 = c2961ng2.a;
            int i4 = c2806hg6.g + 1;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2806hg6.e, "high")) {
                maxRetries = a().getRetryConfig().getHigh().getMaxRetries();
            } else {
                maxRetries = a().getRetryConfig().getNormal().getMaxRetries();
            }
            if (i4 > maxRetries) {
                Fg fg2 = this.a;
                c3194wg2.a = c2961ng2;
                c3194wg2.b = interfaceC3168vg3;
                c3194wg2.c = c2806hg6;
                c3194wg2.f = 2;
                Object objA2 = fg2.a.a("pings", "id=?", new String[]{c2806hg6.b}, c3194wg2);
                if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA2 != objM18390jtfZsNJMlC) {
                    c2806hg2 = c2806hg6;
                    a(c2961ng2.b, c2961ng2.c, (short) 2249, c2806hg2, c2961ng2.d, interfaceC3168vg3);
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2806hg6.e, "high")) {
                    c0239Ib = new C0239Ib(AbstractC2253ZsNJMlC.m25402oBRSAaY(a().getRetryConfig().getHigh().getRetryInterval()), AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(a().getRetryConfig().getHigh().getFactor()));
                } else {
                    c0239Ib = new C0239Ib(AbstractC2253ZsNJMlC.m25402oBRSAaY(a().getRetryConfig().getNormal().getRetryInterval()), AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(a().getRetryConfig().getNormal().getFactor()));
                }
                Long lM25402oBRSAaY = AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() + ((long) (Math.pow(((Number) c0239Ib.m17684EcrQTnpuWeUzy()).doubleValue(), i4) * ((Number) c0239Ib.m17687zyhKqkFVOX()).longValue() * 1000)));
                String str3 = c2806hg6.a;
                String str4 = c2806hg6.b;
                Map map = c2806hg6.c;
                boolean z = c2806hg6.d;
                String str5 = c2806hg6.e;
                boolean z2 = c2806hg6.f;
                String str6 = c2806hg6.h;
                long j = c2806hg6.i;
                Bi bi = c2806hg6.k;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "url");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "id");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "headers");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str5, "priority");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str6, "ownerId");
                C2806hg c2806hg7 = new C2806hg(str3, str4, map, z, str5, z2, i4, str6, j, lM25402oBRSAaY, bi);
                Fg fg3 = this.a;
                c3194wg2.a = c2961ng2;
                c3194wg2.b = interfaceC3168vg3;
                c3194wg2.c = c2806hg6;
                c3194wg2.f = 3;
                Object objA3 = C3057r9.a(fg3.a, "pings", Gg.a(c2806hg7), "id=?", new String[]{str4}, c3194wg2, 16);
                if (objA3 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA3 != objM18390jtfZsNJMlC) {
                    c2806hg = c2806hg6;
                    a(c2961ng2.b, c2961ng2.c, (short) 2247, c2806hg, c2961ng2.d, interfaceC3168vg3);
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
        return objM18390jtfZsNJMlC;
    }
}
