package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl;
import com.dev47apps.obsdroidcam.N;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements InterfaceC2555ZsNJMl {
    public final /* synthetic */ m a;
    public final /* synthetic */ a b;

    public l(m mVar, a aVar) {
        this.a = mVar;
        this.b = aVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl
    public final void onFailure(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl, IOException iOException) throws Throwable {
        N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "call");
        N.m18278jtfZsNJMlC(iOException, "e");
        try {
            this.b.a(iOException);
        } catch (Throwable th) {
            h.a(th);
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("OkHttpCall", "Cannot pass failure to callback", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2555ZsNJMl
    public final void onResponse(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl, C0187Bf c0187Bf) throws Throwable {
        N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "call");
        N.m18278jtfZsNJMlC(c0187Bf, "response");
        try {
            try {
                this.b.a(this.a.a(c0187Bf));
            } catch (Throwable th) {
                h.a(th);
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("OkHttpCall", "Cannot pass response to callback", th);
            }
        } catch (Throwable th2) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("[enqueue] Failed to parse response: ");
            sbA.append(th2.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("OkHttpCall", sbA.toString());
            h.a(th2);
            try {
                this.b.a(th2);
            } catch (Throwable th3) {
                h.a(th3);
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("OkHttpCall", "Cannot pass failure to callback", th3);
            }
        }
    }
}
