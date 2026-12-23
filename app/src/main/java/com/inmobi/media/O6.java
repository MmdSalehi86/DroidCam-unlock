package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class O6 {
    public static final JSONObject a(N6 n6) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n6, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", Float.valueOf(N3.a(n6.a)));
        jSONObject.put("y", Float.valueOf(N3.a(n6.b)));
        jSONObject.put("width", n6.c);
        jSONObject.put("height", n6.d);
        return jSONObject;
    }
}
