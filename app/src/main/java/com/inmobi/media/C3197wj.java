package com.inmobi.media;

import android.location.LocationManager;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: renamed from: com.inmobi.media.wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3197wj extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public C3197wj(vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C3197wj(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C3197wj((vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3223xj.b, "access$getTAG$p(...)");
        C3267zb c3267zb = C3267zb.a;
        if (C3267zb.d()) {
            LocationManager locationManager = C3267zb.b;
            if (locationManager != null) {
                locationManager.removeUpdates(c3267zb);
            }
            GoogleApiClient googleApiClient = C3267zb.d;
            if (googleApiClient != null) {
                googleApiClient.mo27965oBRSAaY();
            }
        }
        C3267zb.d = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
