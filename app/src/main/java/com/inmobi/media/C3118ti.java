package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3118ti implements InterfaceC3064rg {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C3118ti(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a(String str, int i, String str2, long j, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(GestureDetectorOnGestureListenerC3222xi.i1, "access$getTAG$cp(...)");
        JSONObject jSONObjectA = AbstractC3092si.a("code", i);
        if (str2 != null) {
            jSONObjectA.put("msg", str2);
        }
        jSONObjectA.put("retryCount", i2);
        String string = jSONObjectA.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.a.h("window.imraidview.broadcastEvent('onPingComplete', '" + str + "', " + j + ", '" + string + "');");
    }
}
