package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0189Bh;
import com.dev47apps.obsdroidcam.AbstractC0205Dh;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.C2678ch;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2678ch extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2678ch(Context context, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = context;
    }

    public static final boolean a(String str) {
        com.dev47apps.obsdroidcam.N.m18273ixm(str);
        return com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "auto_", false, 2, null);
    }

    public static final boolean b(String str) {
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "a_i_dep");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2678ch(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2678ch(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            C2755fh c2755fh = C2755fh.a;
            Context context = this.a;
            c2755fh.getClass();
            if (C2755fh.d == null) {
                C2755fh.d = new Qg(context, "pub_signals_store");
            }
            Qg qg = null;
            try {
                Qg qg2 = C2755fh.d;
                if (qg2 == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                    qg2 = null;
                }
                String strA = qg2.a("saved_signals");
                if (strA != null) {
                    JSONObject jSONObject = new JSONObject(strA);
                    Iterator<String> itKeys = jSONObject.keys();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
                    Iterator it = AbstractC0205Dh.m17252RSAaYbLdHgwGP(AbstractC0205Dh.m17250fZsNJMl(AbstractC0189Bh.m17123RSAaYb(itKeys), new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Du
                        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(C2678ch.a((String) obj2));
                        }
                    })).iterator();
                    while (it.hasNext()) {
                        jSONObject.remove((String) it.next());
                    }
                    Qg qg3 = C2755fh.d;
                    if (qg3 == null) {
                        com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                        qg3 = null;
                    }
                    String string = jSONObject.toString();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                    qg3.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("saved_signals", "key");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "value");
                    qg3.a.a("saved_signals", string, true);
                }
            } catch (Exception e) {
                Qg qg4 = C2755fh.d;
                if (qg4 == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                    qg4 = null;
                }
                qg4.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("saved_signals", "key");
                qg4.a.a("saved_signals");
                C2755fh.a.getClass();
                C2755fh.e.a();
                Xb.a((byte) 1, "PubSignals", "Publisher signals could not be reset.");
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(e));
            }
            try {
                Qg qg5 = C2755fh.d;
                if (qg5 == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                    qg5 = null;
                }
                String strA2 = qg5.a("imp_depth");
                if (strA2 != null) {
                    JSONObject jSONObject2 = new JSONObject(strA2);
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys2, "keys(...)");
                    Iterator it2 = AbstractC0205Dh.m17252RSAaYbLdHgwGP(AbstractC0205Dh.m17250fZsNJMl(AbstractC0189Bh.m17123RSAaYb(itKeys2), new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Eu
                        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(C2678ch.b((String) obj2));
                        }
                    })).iterator();
                    while (it2.hasNext()) {
                        jSONObject2.remove((String) it2.next());
                    }
                    Qg qg6 = C2755fh.d;
                    if (qg6 == null) {
                        com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                        qg6 = null;
                    }
                    String string2 = jSONObject2.toString();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
                    qg6.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("imp_depth", "key");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string2, "value");
                    Qa qa = qg6.a;
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    qa.a("imp_depth", string2, false);
                }
            } catch (Exception unused) {
                Qg qg7 = C2755fh.d;
                if (qg7 == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                } else {
                    qg = qg7;
                }
                qg.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("imp_depth", "key");
                qg.a.a("imp_depth");
            }
            C2755fh.a.getClass();
            M1 m1 = C2755fh.e;
            m1.c = m1.a.invoke();
            M1 m2 = C2755fh.f;
            m2.c = m2.a.invoke();
        } catch (Exception e2) {
            Xb.a((byte) 1, "PubSignals", "Publisher signals could not be reset.");
            InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
            AbstractC3109t9.a(e2);
        }
        C2755fh.a.getClass();
        M1 m3 = C2755fh.e;
        m3.c = m3.a.invoke();
        M1 m4 = C2755fh.f;
        m4.c = m4.a.invoke();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
