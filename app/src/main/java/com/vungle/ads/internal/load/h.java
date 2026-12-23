package com.vungle.ads.internal.load;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends j {
    @Override // com.vungle.ads.internal.load.j
    public final com.vungle.ads.internal.network.m a(String str, VungleAdSize vungleAdSize) {
        N.m18278jtfZsNJMlC(str, "placement");
        return h().a(str, vungleAdSize, b().b());
    }

    @Override // com.vungle.ads.internal.load.j
    public final String l() {
        return "CSB";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.m mVar, PathProvider pathProvider, b bVar) {
        super(context, vungleApiClient, dVar, cVar, mVar, pathProvider, bVar);
        N.m18278jtfZsNJMlC(context, dlDaqGe.imQXE);
        N.m18278jtfZsNJMlC(vungleApiClient, "vungleApiClient");
        N.m18278jtfZsNJMlC(dVar, "sdkExecutors");
        N.m18278jtfZsNJMlC(cVar, "omInjector");
        N.m18278jtfZsNJMlC(mVar, "downloader");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        N.m18278jtfZsNJMlC(bVar, "adRequest");
    }

    @Override // com.vungle.ads.internal.load.g
    public final VungleError a(h0 h0Var) {
        N.m18278jtfZsNJMlC(h0Var, "adPayload");
        VungleError vungleErrorA = super.a(h0Var);
        if (vungleErrorA != null) {
            return vungleErrorA;
        }
        if (h0Var.m() == null) {
            return new AdResponseEmptyError("CSB response is missing from ad payload");
        }
        return null;
    }
}
