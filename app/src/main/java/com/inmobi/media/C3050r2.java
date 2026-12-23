package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3050r2 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ AbstractC3206x2 a;

    public C3050r2(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, AbstractC3206x2 abstractC3206x2) {
        this.a = abstractC3206x2;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.a.getClass();
        this.a.e.set(zBooleanValue);
        AbstractC3206x2 abstractC3206x2 = this.a;
        if (abstractC3206x2.e.get()) {
            Ng ng = abstractC3206x2.c().a;
            ng.f.set(false);
            ng.a();
        } else {
            Ng ng2 = abstractC3206x2.c().a;
            ng2.b.setValue(EnumC2943mo.HIDDEN);
            ng2.f.set(true);
            P6.a(ng2.e);
            ng2.e = null;
        }
        AbstractC3206x2 abstractC3206x3 = this.a;
        if (abstractC3206x3.e.get()) {
            abstractC3206x3.g.a();
        } else {
            abstractC3206x3.g.b();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
