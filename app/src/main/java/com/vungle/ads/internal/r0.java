package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements com.vungle.ads.internal.network.a {
    public final /* synthetic */ InterfaceC1907DjtfZs a;
    public final /* synthetic */ Context b;

    public r0(Context context, q2 q2Var) {
        this.a = q2Var;
        this.b = context;
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(com.vungle.ads.internal.network.o oVar) {
        if (oVar != null && oVar.c() && oVar.a() != null) {
            ConfigManager.INSTANCE.a(this.b, (com.vungle.ads.internal.model.v2) oVar.a(), false, new m2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT));
            this.a.invoke(Boolean.TRUE);
        } else {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("config API: ");
            sbA.append(oVar != null ? Integer.valueOf(oVar.b()) : null);
            new APIFailedStatusCodeError(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
            this.a.invoke(Boolean.FALSE);
        }
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable th) {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while fetching config: ");
        sbA.append(th != null ? th.getMessage() : null);
        new NetworkUnreachable(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
        this.a.invoke(Boolean.FALSE);
    }
}
