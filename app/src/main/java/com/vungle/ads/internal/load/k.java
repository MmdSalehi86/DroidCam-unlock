package com.vungle.ads.internal.load;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.network.VungleApiClient;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public final VungleApiClient a;

    public k(VungleApiClient vungleApiClient) {
        N.m18278jtfZsNJMlC(vungleApiClient, "apiClient");
        this.a = vungleApiClient;
    }

    public final void a(String str) {
        N.m18278jtfZsNJMlC(str, "adm");
        this.a.d(str);
    }
}
