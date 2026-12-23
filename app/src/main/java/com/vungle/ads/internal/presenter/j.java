package com.vungle.ads.internal.presenter;

import com.vungle.ads.NetworkUnreachable;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.vungle.ads.internal.network.a {
    public final /* synthetic */ r a;

    public j(r rVar) {
        this.a = rVar;
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(com.vungle.ads.internal.network.o oVar) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", "send RI success");
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable th) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", "send RI Failure");
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error RI API calls: ");
        sbA.append(th != null ? th.getLocalizedMessage() : null);
        new NetworkUnreachable(sbA.toString()).setLogEntry$vungle_ads_release(this.a.b()).logErrorNoReturnValue$vungle_ads_release();
    }
}
