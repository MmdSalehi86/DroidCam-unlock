package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.C0217Fd;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2705di {
    public static final /* synthetic */ com.dev47apps.obsdroidcam.R1[] a = {AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(C2705di.class, "areImraidLogsEnabled", "getAreImraidLogsEnabled()Z", 0))};

    public static JSONObject a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "browser");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("browser", str);
        jSONObject.put("event", str2);
        return jSONObject;
    }
}
