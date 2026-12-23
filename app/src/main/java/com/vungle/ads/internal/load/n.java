package com.vungle.ads.internal.load;

import android.content.Context;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.InvalidBidPayloadError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.p0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.p;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.m mVar, PathProvider pathProvider, b bVar) {
        super(context, vungleApiClient, dVar, cVar, mVar, pathProvider, bVar);
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(vungleApiClient, "vungleApiClient");
        N.m18278jtfZsNJMlC(dVar, "sdkExecutors");
        N.m18278jtfZsNJMlC(cVar, "omInjector");
        N.m18278jtfZsNJMlC(mVar, "downloader");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        N.m18278jtfZsNJMlC(bVar, "adRequest");
    }

    @Override // com.vungle.ads.internal.load.g
    public final void i() {
        com.vungle.ads.internal.model.i iVarK;
        h0 h0Var = this.n;
        List list = (h0Var == null || (iVarK = h0Var.k()) == null) ? null : iVarK.q;
        if (list == null || !list.isEmpty()) {
            InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new m(d()));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((r) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a(new p((String) it.next()).b("win-notification").a(e()).a(), false);
                }
            }
        }
    }

    @Override // com.vungle.ads.internal.load.g
    public final void k() throws Throwable {
        p0 p0VarA = b().a();
        if (p0VarA == null) {
            a(new InvalidBidPayloadError().setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
            return;
        }
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.q()) {
            try {
                String strB = p0VarA.b();
                boolean z = u.a;
                t.a("RTA_DEBUGGER", String.valueOf(strB));
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new l(d()));
                if (strB != null) {
                    new k((VungleApiClient) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a(strB);
                }
            } catch (Throwable unused) {
            }
        }
        h0 h0VarA = p0VarA.a();
        Integer numC = p0VarA.c();
        if (numC == null || numC.intValue() != 2 || h0VarA == null) {
            a(new AdMarkupInvalidError("The ad response did not contain valid ad markup").setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
        } else {
            a(h0VarA, new m2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_ADM_LOAD));
        }
    }
}
