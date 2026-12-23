package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Vo {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : this.a.entrySet()) {
                jSONObject.put(String.valueOf(Uf.a((Tf) entry.getKey())), ((Uo) entry.getValue()).a());
            }
            return jSONObject;
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            return new JSONObject();
        }
    }
}
