package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3104t4 extends H9 {
    public final String b;
    public final List c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3104t4(String str, String str2, List list, boolean z) {
        super(str);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "accountId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "configRequestContexts");
        this.b = str2;
        this.c = list;
        this.d = z;
    }

    public final Ze a() throws JSONException {
        List<C3130u4> list = this.c;
        JSONArray jSONArray = new JSONArray();
        for (C3130u4 c3130u4 : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("n", c3130u4.b.getType());
            jSONObject.put("t", c3130u4.b.getLastUpdateTimeStamp());
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("im-accid", this.b);
        linkedHashMap.put("p", string);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC2719e7.b();
        if (jSONObjectB != null) {
            String string2 = jSONObjectB.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            linkedHashMap.put("consentObject", string2);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.putAll(E1.e);
        linkedHashMap.putAll(F5.a.a(false));
        linkedHashMap.putAll(H8.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.put("u-appsecure", String.valueOf((int) E1.f));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (this.d) {
            linkedHashMap2.put("rip", "true");
        }
        return new Ze(this.a, linkedHashMap2, null, new C2771g7(linkedHashMap), null, 52);
    }
}
