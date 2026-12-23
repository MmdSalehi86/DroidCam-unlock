package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Na extends Pi {
    public final JSONObject a;

    public Na(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        this.a = jSONObject;
    }

    @Override // com.inmobi.media.Pi
    public final void a(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "bufferedSink");
        String string = this.a.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        interfaceC2087eUzyhKqkFVOX.writeUtf8(string);
    }

    @Override // com.inmobi.media.Pi
    public final String a() {
        return "application/json";
    }
}
