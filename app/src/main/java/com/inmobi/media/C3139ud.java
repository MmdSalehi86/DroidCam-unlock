package com.inmobi.media;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3139ud implements Ya {
    public final /* synthetic */ C3191wd a;

    public C3139ud(C3191wd c3191wd) {
        this.a = c3191wd;
    }

    @Override // com.inmobi.media.Ya
    public final void a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
    }

    @Override // com.inmobi.media.Ya
    public final void b(String str, String str2, String str3) {
    }

    @Override // com.inmobi.media.Ya
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.a.a.g;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "User left application");
        }
        AbstractC2789h abstractC2789h = (AbstractC2789h) this.a.a.f;
        abstractC2789h.getClass();
        Bj bj = ((Nc) abstractC2789h).c;
        Mi mi = bj instanceof Mi ? (Mi) bj : null;
        if (mi != null) {
            InterfaceC3213x9 interfaceC3213x9L = mi.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("AUM-RenderedState", "onUserLeftApplication");
            }
            X4.a(mi.k(), new Li(mi, null));
        }
    }

    @Override // com.inmobi.media.Ya
    public final void a(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        InterfaceC3213x9 interfaceC3213x9 = this.a.a.g;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("PublisherViewClickHandler", "Landing page error: " + str2 + " " + str3);
        }
    }

    @Override // com.inmobi.media.Ya
    public final void a(Intent intent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        InterfaceC3213x9 interfaceC3213x9 = this.a.a.g;
        if (interfaceC3213x9 != null) {
            ComponentName component = intent.getComponent();
            ((C3239y9) interfaceC3213x9).a("PublisherViewClickHandler", "Starting activity: " + (component != null ? component.getClassName() : null));
        }
        this.a.a(intent);
    }
}
