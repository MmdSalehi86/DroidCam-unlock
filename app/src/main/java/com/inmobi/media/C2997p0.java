package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.media.core.config.models.AdConfig;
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

/* JADX INFO: renamed from: com.inmobi.media.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2997p0 extends H9 {
    public final Zk b;
    public final C2945n0 c;
    public final Ok d;
    public final C3063rf e;
    public final C3239y9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2997p0(String str, Zk zk, C2945n0 c2945n0, Ok ok, C3063rf c3063rf, C3239y9 c3239y9, boolean z) {
        super(str == null ? AdConfig.DEFAULT_AD_SERVER_URL : str);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2945n0, "metaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ok, "timeoutConfig");
        this.b = zk;
        this.c = c2945n0;
        this.d = ok;
        this.e = c3063rf;
        this.f = c3239y9;
    }

    public final Ze a() throws JSONException {
        String string;
        Map map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = AbstractC2757fj.c;
        if (str == null) {
            throw new IllegalArgumentException("Account Id cannot be null");
        }
        linkedHashMap.put("account_id", str);
        linkedHashMap.putAll(R5.c());
        String str2 = E1.b;
        if (str2 != null) {
        }
        linkedHashMap.put("client-request-id", this.c.a);
        linkedHashMap.put("sdk-flavor", "row");
        this.c.getClass();
        linkedHashMap.put("format", "unifiedSdkJson");
        String str3 = this.c.e;
        if (str3 != null) {
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C2992ol c2992olA = AbstractC2966nl.a();
        String str4 = c2992olA.a;
        if (str4 != null) {
        }
        linkedHashMap.put("is-unifid-service-used", String.valueOf(c2992olA.b));
        long j = this.c.c;
        if (j != Long.MIN_VALUE) {
            linkedHashMap.put("im-plid", String.valueOf(j));
        }
        H9.d(linkedHashMap);
        linkedHashMap.putAll(T2.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.putAll(T2.b());
        linkedHashMap.putAll(T2.c());
        C3063rf c3063rf = this.e;
        if (c3063rf != null && (map = c3063rf.a) != null) {
            linkedHashMap.putAll(map);
        }
        HashMap map2 = new HashMap();
        map2.putAll(AbstractC2742f4.a);
        linkedHashMap.putAll(map2);
        String str5 = this.c.g;
        if (str5 != null) {
        }
        Map map3 = this.c.f;
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        this.c.getClass();
        linkedHashMap.put("int-origin", "im");
        H9.c(linkedHashMap);
        H9.e(linkedHashMap);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        InterfaceC1049p2 interfaceC1049p2 = F0.c;
        if (!((CopyOnWriteArrayList) interfaceC1049p2.getValue()).isEmpty()) {
            String string2 = new JSONArray((Collection) interfaceC1049p2.getValue()).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            linkedHashMap.put("u-r-crid", string2);
        }
        linkedHashMap.put("m10n_context", com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("others", this.c.d) ? "M10N_CONTEXT_OTHER" : "M10N_CONTEXT_ACTIVITY");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        F5.a.getClass();
        if (F5.s()) {
            if (R5.e) {
                string = null;
            } else {
                string = R5.c;
                if (string == null) {
                    Context context = AbstractC2757fj.a;
                    if (context == null) {
                        string = null;
                    } else {
                        ConcurrentHashMap concurrentHashMap = Qa.b;
                        Qa qaA = Pa.a(context, "display_info_store");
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
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        JSONObject ext = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getExt();
        if (ext != null && ext.length() > 0) {
            String string3 = ext.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string3, "toString(...)");
            linkedHashMap.put("im-ext", string3);
        }
        Map map4 = this.c.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (map4 != null) {
            for (Map.Entry entry : map4.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!linkedHashMap.containsKey(str6)) {
                    linkedHashMap.put(str6, str7);
                }
            }
        }
        H9.a(linkedHashMap);
        C2945n0 c2945n0 = this.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2945n0, "metaData");
        String str8 = c2945n0.e;
        if (str8 != null && H9.a(str8).length() > 0) {
            String string4 = H9.a(str8).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string4, "toString(...)");
            linkedHashMap.put("audioObject", string4);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        String str9 = AbstractC2936mh.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str10 = AbstractC2936mh.a;
        if (str10 != null) {
            linkedHashMap2.put("u-nip", str10);
        } else {
            linkedHashMap2 = null;
        }
        if (linkedHashMap2 != null) {
            linkedHashMap.putAll(linkedHashMap2);
        }
        linkedHashMap.putAll(AbstractC2884kh.a());
        AppSetIdInfo appSetIdInfo = F1.a;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        F1.a(linkedHashMap3);
        linkedHashMap.putAll(linkedHashMap3);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (S4.e() && N3.a(S4.d())) {
            linkedHashMap.put("ik", S4.f);
            linkedHashMap.put("c_data", S4.d());
            Context context2 = AbstractC2757fj.a;
            int i = 1;
            if (context2 != null) {
                ConcurrentHashMap concurrentHashMap2 = Qa.b;
                Qa qaA2 = Pa.a(context2, "c_data_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("akv", "key");
                i = qaA2.a.getInt("akv", 1);
            }
            linkedHashMap.put("aKV", String.valueOf(i));
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.put("u-appsecure", String.valueOf((int) E1.f));
        Zk zk = this.b;
        HashMap mapA = zk != null ? zk.a() : null;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (mapA != null) {
            for (Map.Entry entry2 : mapA.entrySet()) {
                linkedHashMap.put((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        C3027q4 c3027q5 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        if (((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getPublisher().getEnableMCO()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
            JSONObject jSONObjectE = C2755fh.a.e();
            if (jSONObjectE.length() > 0) {
                String string5 = jSONObjectE.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string5, "toString(...)");
                linkedHashMap.put("extData", string5);
            }
        }
        H9.b(linkedHashMap);
        boolean z = this.c.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.putAll(E1.e);
        linkedHashMap.putAll(F5.a.a(z));
        linkedHashMap.putAll(H8.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC2719e7.b();
        if (jSONObjectB != null) {
            String string6 = jSONObjectB.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string6, "toString(...)");
            linkedHashMap.put("consentObject", string6);
        }
        this.c.getClass();
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            c3239y9.c("AdNetworkRequest", linkedHashMap.toString());
        }
        String str11 = this.a;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap4, "mHttpHeaders");
        linkedHashMap4.put("User-Agent", AbstractC2757fj.c());
        return new Ze(str11, linkedHashMap4, this.d, new C2771g7(linkedHashMap), null, 48);
    }
}
