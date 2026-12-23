package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2511kFVOXoBRSAa;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ud implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ Wd a;
    public final /* synthetic */ InterfaceC1203sd b;

    public Ud(Wd wd, InterfaceC1203sd interfaceC1203sd) {
        this.a = wd;
        this.b = interfaceC1203sd;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        AbstractC2983oc abstractC2983oc = (AbstractC2983oc) obj;
        if (abstractC2983oc instanceof C3201wn) {
            Wd wd = this.a;
            C3201wn c3201wn = (C3201wn) abstractC2983oc;
            InterfaceC1203sd interfaceC1203sd = this.b;
            if (!wd.c) {
                Long l = wd.d;
                if (l != null) {
                    if (c3201wn.a >= l.longValue() + wd.a.b && AbstractC2511kFVOXoBRSAa.m25939jtfZsNJMlC(interfaceC1203sd.mo21371zyhKqkFVOX(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX))) {
                        wd.c = true;
                        wd.d = null;
                        wd.b.set(false);
                    }
                } else {
                    wd.d = Long.valueOf(c3201wn.a);
                    wd.b.set(true);
                }
            }
        } else if ((abstractC2983oc instanceof Jn) || (abstractC2983oc instanceof C2968nn)) {
            Wd wd2 = this.a;
            wd2.d = null;
            wd2.b.set(false);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
