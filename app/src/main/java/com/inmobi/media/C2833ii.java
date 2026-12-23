package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2833ii {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C2833ii(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str, "onCCTLifeCycleEvent");
        }
        this.a.c(jSONObject);
    }
}
