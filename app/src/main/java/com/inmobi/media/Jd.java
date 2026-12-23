package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Jd implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy a;

    public Jd(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy) {
        this.a = interfaceC2025vIEcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        Id id;
        if (viecrqtn instanceof Id) {
            id = (Id) viecrqtn;
            int i = id.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                id.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                id = new Id(this, viecrqtn);
            }
        } else {
            id = new Id(this, viecrqtn);
        }
        Object obj2 = id.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = id.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.a;
            if (((AbstractC2983oc) obj) instanceof AbstractC3045qm) {
                id.b = 1;
                if (interfaceC2025vIEcrQTnpuWeUzy.emit(obj, id) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
