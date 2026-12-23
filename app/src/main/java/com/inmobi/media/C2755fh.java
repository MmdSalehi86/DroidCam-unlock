package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0217Fd;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C1123qn;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.inmobi.media.C2755fh;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2755fh {
    public static Qg d;
    public static final /* synthetic */ com.dev47apps.obsdroidcam.R1[] b = {AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(C2755fh.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0)), AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(C2755fh.class, "impressionDepth", "getImpressionDepth()Lorg/json/JSONObject;", 0))};
    public static final C2755fh a = new C2755fh();
    public static final List c = AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB("ban", "int", "rew", dlDaqGe.kaZMvlDoMokNHsE);
    public static final M1 e = new M1(new JSONObject(), new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.gw
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return C2755fh.a();
        }
    }, true, true);
    public static final M1 f = new M1(new JSONObject(), new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.hw
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return C2755fh.f();
        }
    }, true, true);
    public static final com.dev47apps.obsdroidcam.U8 g = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);

    public static final JSONObject a(C2755fh c2755fh) throws JSONException {
        c2755fh.getClass();
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = a.b().keys();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            com.dev47apps.obsdroidcam.N.m18273ixm(next);
            if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "obj_", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "auto_", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "dir_", false, 2, null)) {
                jSONObject.put(next, a.b().opt(next));
            }
        }
        return jSONObject;
    }

    public static final Object b(C2755fh c2755fh, Map map, SignalsConfig.PublisherConfig publisherConfig, C2704dh c2704dh) throws Throwable {
        c2755fh.getClass();
        if (!publisherConfig.getDirect().getEnabled()) {
            Xb.a((byte) 1, "PubSignals", "Direct signals are disabled by InMobi");
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        int count = publisherConfig.getDirect().getCount();
        C1123qn c1123qnC = AbstractC2781gh.c(map, publisherConfig);
        String str = (String) c1123qnC.m21275zyhKqkFVOX();
        JSONObject jSONObject = (JSONObject) c1123qnC.m21272EcrQTnpuWeUzy();
        String str2 = (String) c1123qnC.m21274ixm();
        if (jSONObject == null) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c2755fh.a(str2, "d_i_dep");
        Object objA = c2755fh.a(AbstractC2781gh.a(c2755fh.b(), str, jSONObject, count), c2704dh);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final Object c(C2755fh c2755fh, Map map, SignalsConfig.PublisherConfig publisherConfig, C2704dh c2704dh) throws Throwable {
        c2755fh.getClass();
        if (!publisherConfig.getObj().getEnabled()) {
            Xb.a((byte) 1, "PubSignals", "Object signals are disabled by InMobi");
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        int count = publisherConfig.getObj().getCount();
        C1123qn c1123qnB = AbstractC2781gh.b(map, publisherConfig);
        String str = (String) c1123qnB.m21275zyhKqkFVOX();
        JSONObject jSONObject = (JSONObject) c1123qnB.m21272EcrQTnpuWeUzy();
        String str2 = (String) c1123qnB.m21274ixm();
        if (jSONObject == null) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c2755fh.a(str2, "o_i_dep");
        Object objA = c2755fh.a(AbstractC2781gh.a(c2755fh.b(), str, jSONObject, count), c2704dh);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final JSONObject f() {
        a.getClass();
        Context context = AbstractC2757fj.a;
        JSONObject jSONObject = null;
        if (context != null) {
            if (d == null) {
                d = new Qg(context, "pub_signals_store");
            }
            Qg qg = d;
            if (qg == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                qg = null;
            }
            String strA = qg.a("imp_depth");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final LinkedHashMap d() {
        JSONObject jSONObjectB = b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeysAnd = c().getObj().getAllowedKeysAnd();
        Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeys = c().getAuto().getAllowedKeys();
        List<String> list = c;
        SignalsConfig.PublisherConfig publisherConfigC = c();
        for (String str : list) {
            AbstractC2781gh.a(AbstractC2781gh.a(AbstractC2781gh.a(linkedHashMap, jSONObjectB, "obj_", str, AbstractC2781gh.c(allowedKeysAnd)), jSONObjectB, "auto_", str, AbstractC2781gh.c(allowedKeys)), jSONObjectB, "dir_", str, publisherConfigC.getDirect().getAllowedKeys());
        }
        return linkedHashMap;
    }

    public final JSONObject e() {
        JSONObject jSONObjectB = b();
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = jSONObjectB.keys();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            com.dev47apps.obsdroidcam.N.m18273ixm(next);
            if (!com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "obj_", false, 2, null) && !com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "auto_", false, 2, null) && !com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(next, "dir_", false, 2, null)) {
                jSONObject.put(next, jSONObjectB.opt(next));
            }
        }
        for (String str : c) {
            a.getClass();
            if (c().getObj().getEnabled()) {
                Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeysAnd = c().getObj().getAllowedKeysAnd();
                ArrayList arrayList = new ArrayList(allowedKeysAnd.size());
                Iterator<Map.Entry<String, SignalsConfig.PublisherConfig.KeyData>> it = allowedKeysAnd.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue().getName());
                }
                AbstractC2781gh.a(jSONObject, jSONObjectB, str, "obj_", AbstractC2183aYbLdHgw.m25151AaYbLdH(arrayList));
            }
            a.getClass();
            if (c().getAuto().getEnabled()) {
                Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeys = c().getAuto().getAllowedKeys();
                ArrayList arrayList2 = new ArrayList(allowedKeys.size());
                Iterator<Map.Entry<String, SignalsConfig.PublisherConfig.KeyData>> it2 = allowedKeys.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().getValue().getName());
                }
                AbstractC2781gh.a(jSONObject, jSONObjectB, str, "auto_", AbstractC2183aYbLdHgw.m25151AaYbLdH(arrayList2));
            }
            a.getClass();
            if (c().getDirect().getEnabled()) {
                AbstractC2781gh.a(jSONObject, jSONObjectB, str, "dir_", c().getDirect().getAllowedKeys().keySet());
            }
        }
        for (C0239Ib c0239Ib : AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(AbstractC1393wn.m21734zyhKqkFVOX(c().getObj(), "o_i_dep"), AbstractC1393wn.m21734zyhKqkFVOX(c().getDirect(), "d_i_dep"), AbstractC1393wn.m21734zyhKqkFVOX(c().getAuto(), "a_i_dep"))) {
            SignalsConfig.PublisherConfig.BaseInputData baseInputData = (SignalsConfig.PublisherConfig.BaseInputData) c0239Ib.m17687zyhKqkFVOX();
            String str2 = (String) c0239Ib.m17684EcrQTnpuWeUzy();
            if (baseInputData.getDepth().getEnabled()) {
                C2755fh c2755fh = a;
                c2755fh.getClass();
                JSONArray jSONArrayOptJSONArray = ((JSONObject) f.getValue(c2755fh, b[1])).optJSONArray(str2);
                if (jSONArrayOptJSONArray == null) {
                    Map map = AbstractC2781gh.a;
                    jSONArrayOptJSONArray = new JSONArray();
                    jSONArrayOptJSONArray.put(0);
                    jSONArrayOptJSONArray.put(0);
                    jSONArrayOptJSONArray.put(0);
                    jSONArrayOptJSONArray.put(0);
                }
                jSONObject.put(str2, jSONArrayOptJSONArray);
            }
        }
        jSONObject.toString();
        return jSONObject;
    }

    public static final Object a(C2755fh c2755fh, Map map, SignalsConfig.PublisherConfig publisherConfig, C2704dh c2704dh) throws Throwable {
        c2755fh.getClass();
        if (!publisherConfig.getAuto().getEnabled()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        int count = publisherConfig.getAuto().getCount();
        C1123qn c1123qnA = AbstractC2781gh.a(map, publisherConfig);
        String str = (String) c1123qnA.m21275zyhKqkFVOX();
        JSONObject jSONObject = (JSONObject) c1123qnA.m21272EcrQTnpuWeUzy();
        String str2 = (String) c1123qnA.m21274ixm();
        if (jSONObject == null) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c2755fh.a(str2, "a_i_dep");
        Object objA = c2755fh.a(AbstractC2781gh.a(c2755fh.b(), str, jSONObject, count), c2704dh);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static SignalsConfig.PublisherConfig c() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getPublisher();
    }

    public final JSONObject b() {
        return (JSONObject) e.getValue(this, b[0]);
    }

    public static final JSONObject a() {
        a.getClass();
        Context context = AbstractC2757fj.a;
        JSONObject jSONObject = null;
        if (context != null) {
            if (d == null) {
                d = new Qg(context, "pub_signals_store");
            }
            Qg qg = d;
            if (qg == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                qg = null;
            }
            String strA = qg.a("saved_signals");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static void a(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "signals");
        try {
            SignalsConfig.PublisherConfig publisherConfigC = c();
            Map map2 = AbstractC2781gh.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherConfigC, "<this>");
            if (!publisherConfigC.getEnableMCO() && !publisherConfigC.getEnableAB()) {
                Xb.a((byte) 1, "PubSignals", "Publisher signals are disabled from InMobi");
                return;
            }
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.e, null, null, new C2704dh(map, publisherConfigC, null), 3, null);
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e2));
            Xb.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to an Internal Error.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(JSONObject jSONObject, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2729eh c2729eh;
        JSONObject jSONObject2;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C2729eh) {
            c2729eh = (C2729eh) abstractC1771ixm;
            int i = c2729eh.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2729eh.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2729eh = new C2729eh(this, abstractC1771ixm);
            }
        } else {
            c2729eh = new C2729eh(this, abstractC1771ixm);
        }
        Object obj = c2729eh.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2729eh.e;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    a.getClass();
                    if (d == null) {
                        d = new Qg(context, "pub_signals_store");
                    }
                    com.dev47apps.obsdroidcam.U8 u9 = g;
                    c2729eh.a = jSONObject;
                    c2729eh.b = u9;
                    c2729eh.e = 1;
                    if (u9.mo18936EcrQTnpuWeUzy(null, c2729eh) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                    jSONObject2 = jSONObject;
                    u8 = u9;
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c2729eh.b;
            jSONObject2 = c2729eh.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Qg qg = d;
            if (qg == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                qg = null;
            }
            String string = jSONObject2.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            qg.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("saved_signals", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "value");
            qg.a.a("saved_signals", string, true);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            u8.mo18937zyhKqkFVOX(null);
            M1 m1 = e;
            m1.c = m1.a.invoke();
            Xb.a((byte) 2, "PubSignals", "Publisher Signals saved successfully.");
            jSONObject2.toString();
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            u8.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONArray jSONArray) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONArray, "value");
        jSONObject.put(str, jSONArray);
        Context context = AbstractC2757fj.a;
        if (context != null) {
            a.getClass();
            if (d == null) {
                d = new Qg(context, "pub_signals_store");
            }
            jSONObject.toString();
            Qg qg = d;
            if (qg == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("prefDao");
                qg = null;
            }
            String string = jSONObject.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            qg.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("imp_depth", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "value");
            Qa qa = qg.a;
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qa.a("imp_depth", string, false);
            M1 m1 = f;
            m1.c = m1.a.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    public final void a(String str, String str2) throws JSONException {
        int i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adFormat");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "key");
        M1 m1 = f;
        m1.c = m1.a.invoke();
        JSONObject jSONObject = (JSONObject) m1.getValue(this, b[1]);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str2);
        if (jSONArrayOptJSONArray == null) {
            Map map = AbstractC2781gh.a;
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(0);
            jSONArrayOptJSONArray.put(0);
            jSONArrayOptJSONArray.put(0);
            jSONArrayOptJSONArray.put(0);
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97295) {
            if (iHashCode != 104431) {
                if (iHashCode != 108833) {
                    if (iHashCode == 112804 && str.equals("rew")) {
                        i = 2;
                    } else {
                        i = -1;
                    }
                } else if (str.equals("nat")) {
                    i = 3;
                } else {
                    i = -1;
                }
            } else if (str.equals("int")) {
                i = 1;
            } else {
                i = -1;
            }
        } else if (str.equals("ban")) {
            i = 0;
        } else {
            i = -1;
        }
        if (i != -1) {
            jSONArrayOptJSONArray.put(i, jSONArrayOptJSONArray.optInt(i, 0) + 1);
            a(jSONObject, str2, jSONArrayOptJSONArray);
        }
    }
}
