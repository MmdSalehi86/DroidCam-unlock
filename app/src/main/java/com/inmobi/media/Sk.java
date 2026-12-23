package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import com.google.android.gms.appset.AppSetIdInfo;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Sk {
    public static String a(Map map, String str) throws JSONException {
        Map map2;
        String string;
        C3239y9 c3239y9A = AbstractC2627ai.a("getToken", "AB");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("AB", "placementType");
        Map map3 = AbstractC3179w1.a("AB", map).a;
        if (map3 != null) {
            String str2 = (String) map3.get("tp");
            if (!TextUtils.isEmpty(str2)) {
                AbstractC2783gj.b = str2;
            }
            String str3 = (String) map3.get("tp-v");
            if (!TextUtils.isEmpty(str3)) {
                AbstractC2783gj.a = str3;
            }
        }
        a();
        if (!AbstractC2757fj.d()) {
            if (c3239y9A != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
                c3239y9A.b("com.inmobi.media.Sk", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, jCurrentTimeMillis, c3239y9A);
            return null;
        }
        Context context = AbstractC2757fj.a;
        C3115tf c3115tf = context != null ? new C3115tf(context, c3239y9A) : null;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        C3027q4 c3027q5 = AbstractC2768g4.a;
        if (((RootConfig) c3027q5.a(RootConfig.class)).getMonetizationDisabled()) {
            a(2012, jCurrentTimeMillis, c3239y9A);
            if (c3239y9A != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
                c3239y9A.b("com.inmobi.media.Sk", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        Zk zk = new Zk(((AdConfig) c3027q5.a(AdConfig.class)).getIncludeIds());
        Tk tk = new Tk(str, map3);
        C3063rf c3063rfA = c3115tf != null ? c3115tf.a() : null;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zk, "uidMap");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tk, "metaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("https://www.123.com", "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("https://www.123.com", "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        SignalsConfig signalsConfig = (SignalsConfig) c3027q5.a(SignalsConfig.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strA = F8.a();
        if (strA != null) {
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C2992ol c2992olA = AbstractC2966nl.a();
        String str4 = c2992olA.a;
        if (str4 != null) {
        }
        linkedHashMap.put("is-unifid-service-used", String.valueOf(c2992olA.b));
        H9.d(linkedHashMap);
        linkedHashMap.put("d-media-volume", String.valueOf(F5.a.a(AbstractC2757fj.a, false)));
        linkedHashMap.putAll(zk.a());
        String str5 = tk.a;
        if (str5 != null) {
        }
        HashMap map4 = new HashMap();
        map4.putAll(AbstractC2742f4.a);
        linkedHashMap.putAll(map4);
        Map map5 = tk.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (map5 != null) {
            for (Map.Entry entry : map5.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!linkedHashMap.containsKey(str6)) {
                    linkedHashMap.put(str6, str7);
                }
            }
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C3027q4 c3027q6 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        JSONObject ext = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getExt();
        if (ext != null && ext.length() > 0) {
            String string2 = ext.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            linkedHashMap.put("im-ext", string2);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        F5 f5 = F5.a;
        f5.getClass();
        if (F5.s()) {
            if (R5.e) {
                string = null;
            } else {
                string = R5.c;
                if (string == null) {
                    Context context2 = AbstractC2757fj.a;
                    if (context2 == null) {
                        string = null;
                    } else {
                        ConcurrentHashMap concurrentHashMap = Qa.b;
                        Qa qaA = Pa.a(context2, "display_info_store");
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("gesture_margin", "key");
                        string = qaA.a.getString("gesture_margin", null);
                    }
                    R5.c = string;
                }
            }
            if (string != null) {
                linkedHashMap.put("d-device-gesture-margins", string);
            }
        }
        H9.c(linkedHashMap);
        H9.e(linkedHashMap);
        H9.a(linkedHashMap);
        H9.b(linkedHashMap);
        linkedHashMap.put("h-user-agent", AbstractC2757fj.c());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        String str8 = AbstractC2936mh.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str9 = AbstractC2936mh.a;
        if (str9 != null) {
            linkedHashMap2.put(SnuEYR.pyTKCNlJXM, str9);
        } else {
            linkedHashMap2 = null;
        }
        if (linkedHashMap2 != null) {
            linkedHashMap.putAll(linkedHashMap2);
        }
        linkedHashMap.putAll(AbstractC2884kh.a());
        linkedHashMap.putAll(R5.c());
        linkedHashMap.putAll(T2.a());
        if (c3063rfA != null && (map2 = c3063rfA.a) != null) {
            linkedHashMap.putAll(map2);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        InterfaceC1049p2 interfaceC1049p2 = F0.c;
        if (!((CopyOnWriteArrayList) interfaceC1049p2.getValue()).isEmpty()) {
            String string3 = new JSONArray((Collection) interfaceC1049p2.getValue()).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string3, "toString(...)");
            linkedHashMap.put("u-r-crid", string3);
        }
        JSONObject jSONObjectA = C2773g9.c.a();
        if (jSONObjectA.length() > 0) {
            String string4 = jSONObjectA.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string4, "toString(...)");
            linkedHashMap.put("audioObject", string4);
        }
        AppSetIdInfo appSetIdInfo = F1.a;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        F1.a(linkedHashMap3);
        linkedHashMap.putAll(linkedHashMap3);
        if (signalsConfig.getPublisher().getEnableAB()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
            JSONObject jSONObjectE = C2755fh.a.e();
            if (jSONObjectE.length() > 0) {
                String string5 = jSONObjectE.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string5, "toString(...)");
                linkedHashMap.put("extData", string5);
            }
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.put("u-appsecure", String.valueOf((int) E1.f));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (S4.e() && N3.a(S4.d())) {
            linkedHashMap.put("ik", S4.f);
            linkedHashMap.put("c_data", S4.d());
            Context context3 = AbstractC2757fj.a;
            int i = 1;
            if (context3 != null) {
                ConcurrentHashMap concurrentHashMap2 = Qa.b;
                Qa qaA2 = Pa.a(context3, "c_data_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("akv", "key");
                i = qaA2.a.getInt("akv", 1);
            }
            linkedHashMap.put("aKV", String.valueOf(i));
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC2719e7.b();
        if (jSONObjectB != null) {
            String string6 = jSONObjectB.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string6, "toString(...)");
            linkedHashMap.put("consentObject", string6);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.putAll(E1.e);
        linkedHashMap.putAll(f5.a(false));
        linkedHashMap.putAll(H8.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "mHttpHeaders");
        linkedHashMap.put("User-Agent", AbstractC2757fj.c());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "payload");
        if (!AbstractC2719e7.a()) {
            if (c3239y9A != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
                c3239y9A.b("com.inmobi.media.Sk", "get Signals failed - GDPR Compliance");
            }
            a(2141, jCurrentTimeMillis, c3239y9A);
            return null;
        }
        a(jCurrentTimeMillis, c3239y9A);
        if (c3239y9A != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
            c3239y9A.a("com.inmobi.media.Sk", "get signals success");
        }
        byte[] bArrEncode = Base64.encode(new oBRSAaYbLdH().writeUtf8(N3.a(linkedHashMap)).readByteArray(), 8);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bArrEncode, "encode(...)");
        return new String(bArrEncode, EcrQTnpu.f22756EcrQTnpuWeUzy);
    }

    public static final void b() {
        HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.o()), AbstractC1393wn.m21734zyhKqkFVOX("plType", "AB"));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdGetSignalsCalled", mapM19185qkFVOXoBRSAaY, EnumC3276zk.SDK);
    }

    public static void a(final int i, final long j, C3239y9 c3239y9) {
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
            c3239y9.c("com.inmobi.media.Sk", "submitAdGetSignalsFailed - errorCode - " + i + ", startTime - " + j);
        }
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.Dj
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Sk.a(j, i);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
        if (c3239y9 != null) {
            c3239y9.a();
        }
    }

    public static final void a(long j, int i) {
        HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("latency", Long.valueOf(System.currentTimeMillis() - j)), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.o()), AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Integer.valueOf(i)), AbstractC1393wn.m21734zyhKqkFVOX("plType", "AB"));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdGetSignalsFailed", mapM19185qkFVOXoBRSAaY, EnumC3276zk.SDK);
    }

    public static void a(final long j, C3239y9 c3239y9) {
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("com.inmobi.media.Sk", "LOG_TAG");
            c3239y9.c("com.inmobi.media.Sk", "submitAdGetSignalsSucceeded - startTime - " + j);
        }
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.Cj
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Sk.a(j);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
        if (c3239y9 != null) {
            c3239y9.a();
        }
    }

    public static final void a(long j) {
        HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("latency", Long.valueOf(System.currentTimeMillis() - j)), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.o()), AbstractC1393wn.m21734zyhKqkFVOX("plType", "AB"));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdGetSignalsSucceeded", mapM19185qkFVOXoBRSAaY, EnumC3276zk.SDK);
    }

    public static void a() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.Bj
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Sk.b();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }
}
