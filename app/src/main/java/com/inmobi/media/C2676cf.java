package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0100;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2676cf implements InterfaceC2650bf {
    public final int a;
    public final C0100 b;
    public final We c;

    public C2676cf(String str, int i, C0100 c0100, We we) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "resolvedUrl");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c0100, "bodyBytes");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(we, "responseMetaData");
        this.a = i;
        this.b = c0100;
        this.c = we;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final Object a() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(C3156v4.class, "clazz");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(C3156v4.class, "type");
        JSONObject jSONObject = new JSONObject(this.b.mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(C3156v4.class, "type");
        return C3156v4.class.cast(AbstractC3240ya.a(jSONObject, C3156v4.class, null, null));
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final We b() {
        return this.c;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final int c() {
        return this.a;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final C0100 d() {
        return this.b;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final String e() {
        return null;
    }
}
