package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.U1;
import com.dev47apps.obsdroidcam.Vh;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.model.c3;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public final VungleApiClient a;
    public final Executor b;
    public final com.vungle.ads.internal.signals.j c;
    public final FilePreferences d;
    public final Object e;

    public r(VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.j jVar, com.vungle.ads.internal.executor.j jVar2, PathProvider pathProvider, com.vungle.ads.internal.signals.j jVar3) {
        N.m18278jtfZsNJMlC(vungleApiClient, "vungleApiClient");
        N.m18278jtfZsNJMlC(jVar, "ioExecutor");
        N.m18278jtfZsNJMlC(jVar2, "jobExecutor");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        this.a = vungleApiClient;
        this.b = jVar2;
        this.c = jVar3;
        this.d = FilePreferences.d.a(jVar, pathProvider, "vngFailedTpats");
        this.e = new Object();
    }

    public final void b() {
        for (Map.Entry entry : a().entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            p pVar = new p(str);
            pVar.g = true;
            pVar.e = Boolean.FALSE;
            pVar.c = dVar.b;
            pVar.d = dVar.c;
            pVar.h = dVar.e;
            p pVarA = pVar.a(dVar.a);
            pVarA.i = dVar.f;
            a(pVarA.a(), true);
        }
    }

    public final void a(final q qVar, final boolean z) {
        N.m18278jtfZsNJMlC(qVar, "request");
        final String strI = qVar.i();
        N.m18278jtfZsNJMlC(strI, "url");
        com.vungle.ads.internal.signals.j jVar = this.c;
        String strD = jVar != null ? jVar.d() : null;
        if (strD == null) {
            strD = "";
        }
        if (strD.length() > 0) {
            String strQuote = Pattern.quote("{{{session_id}}}");
            N.m18281oBRSAaY(strQuote, "quote(Constants.SESSION_ID)");
            strI = new C0488cf(strQuote).m19756ixm(strI, strD);
        }
        this.b.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.pB
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.network.r.a(this.f19783hKqkFVOX, qVar, strI, z);
            }
        });
    }

    public static final void a(r rVar, q qVar, String str, boolean z) {
        boolean zBooleanValue;
        String str2;
        c3 c3VarA;
        Sdk.SDKError.Reason reason;
        N.m18278jtfZsNJMlC(rVar, "this$0");
        N.m18278jtfZsNJMlC(qVar, "$request");
        N.m18278jtfZsNJMlC(str, "$urlWithSessionId");
        rVar.getClass();
        Boolean bool = qVar.e;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            String str3 = qVar.i;
            zBooleanValue = N.m18265EcrQTnpuWeUzy(str3, "checkpoint.0") || N.m18265EcrQTnpuWeUzy(str3, "clickUrl") || N.m18265EcrQTnpuWeUzy(str3, "impression") || N.m18265EcrQTnpuWeUzy(str3, "load_ad");
        }
        int i = 0;
        while (true) {
            str2 = str;
            c3VarA = rVar.a.a(str2, qVar.b(), qVar.a(), qVar.d(), qVar.c());
            if (!zBooleanValue || c3VarA == null || !c3VarA.b() || (i = i + 1) >= qVar.e()) {
                break;
            } else {
                str = str2;
            }
        }
        if (c3VarA != null) {
            if (i >= qVar.e()) {
                reason = Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
            } else {
                reason = Sdk.SDKError.Reason.TPAT_ERROR;
            }
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("tpat key: ");
            sbA.append(qVar.i);
            sbA.append(", error: ");
            sbA.append(c3VarA.a);
            sbA.append(", errorIsTerminal: ");
            sbA.append(c3VarA.b);
            sbA.append(" url: ");
            sbA.append(str2);
            String string = sbA.toString();
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("TpatSender", string);
            new TpatError(reason, string).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
        }
        if (qVar.f()) {
            if (c3VarA == null || !c3VarA.a()) {
                if (c3VarA != null || z) {
                    synchronized (rVar.e) {
                        try {
                            Map mapA = rVar.a();
                            d dVar = (d) mapA.get(qVar.i());
                            int iA = dVar != null ? dVar.a() : 0;
                            if (c3VarA == null && iA > 0) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                            } else if (c3VarA != null && iA >= qVar.g()) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                                Sdk.SDKError.Reason reason2 = Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
                                String str4 = "tpat key: " + qVar.i + ", error: " + c3VarA.a + ", errorIsTerminal: " + c3VarA.b + " url: " + str2;
                                boolean z3 = com.vungle.ads.internal.util.u.a;
                                com.vungle.ads.internal.util.t.b("TpatSender", str4);
                                new TpatError(reason2, str4).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
                            } else if (c3VarA != null) {
                                d dVar2 = (d) mapA.get(qVar.i());
                                mapA.put(qVar.i(), dVar2 != null ? d.a(dVar2, iA + 1) : new d(qVar.d(), qVar.b(), qVar.a(), 1, qVar.g(), qVar.h()));
                                rVar.a(mapA);
                            }
                            Ho ho = Ho.f16996zyhKqkFVOX;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final Map a() {
        Object objM17575EcrQTnpuWeUzy;
        String string = this.d.getString("FAILED_TPATS");
        if (string != null) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                A0.zyhKqkFVOX zyhkqkfvox2 = A0.f16460RSAaYb;
                Vh vhMo16915zyhKqkFVOX = zyhkqkfvox2.mo16915zyhKqkFVOX();
                U1.zyhKqkFVOX zyhkqkfvox3 = U1.f17840ixm;
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(vhMo16915zyhKqkFVOX, AbstractC0399af.m19656RSAaYb(AbstractC0399af.m19655DjtfZs(Map.class, zyhkqkfvox3.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(String.class)), zyhkqkfvox3.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(d.class)))));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy((Map) zyhkqkfvox2.mo16914ixm(s1M18910EcrQTnpuWeUzy, string));
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
            if (thM17583oBRSAaY != null) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.b("TpatSender", "Failed to decode stored tpats: " + thM17583oBRSAaY);
            }
            if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
                objM17575EcrQTnpuWeUzy = new LinkedHashMap();
            }
            Map map = (Map) objM17575EcrQTnpuWeUzy;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    public final void a(Map map) {
        Object objM17575EcrQTnpuWeUzy;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            FilePreferences filePreferences = this.d;
            A0.zyhKqkFVOX zyhkqkfvox2 = A0.f16460RSAaYb;
            Vh vhMo16915zyhKqkFVOX = zyhkqkfvox2.mo16915zyhKqkFVOX();
            U1.zyhKqkFVOX zyhkqkfvox3 = U1.f17840ixm;
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(vhMo16915zyhKqkFVOX, AbstractC0399af.m19656RSAaYb(AbstractC0399af.m19655DjtfZs(Map.class, zyhkqkfvox3.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(String.class)), zyhkqkfvox3.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(d.class)))));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.a("FAILED_TPATS", zyhkqkfvox2.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, map)).b();
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("TpatSender", "Failed to encode the about to storing tpats: " + map);
        }
    }
}
