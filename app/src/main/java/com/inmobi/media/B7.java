package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class B7 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ V7 a;

    public B7(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, V7 v7) {
        this.a = v7;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        V7 v7 = this.a;
        v7.x.a();
        v7.l.set(Jg.STATE_PLAYBACK_COMPLETED);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
