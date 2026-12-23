package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Dm implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ Nm a;

    public Dm(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Nm nm) {
        this.a = nm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        AbstractC2983oc abstractC2983oc = (AbstractC2983oc) obj;
        C3239y9 c3239y9 = this.a.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "observeCompanionAdEvents - received companion event: " + abstractC2983oc);
        }
        Object objEmit = this.a.d.emit(abstractC2983oc, viecrqtn);
        return objEmit == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objEmit : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
