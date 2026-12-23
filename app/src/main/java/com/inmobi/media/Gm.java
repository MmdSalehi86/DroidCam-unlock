package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Gm implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy a;

    public Gm(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy) {
        this.a = interfaceC2025vIEcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        Fm fm;
        if (viecrqtn instanceof Fm) {
            fm = (Fm) viecrqtn;
            int i = fm.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                fm.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                fm = new Fm(this, viecrqtn);
            }
        } else {
            fm = new Fm(this, viecrqtn);
        }
        Object obj2 = fm.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = fm.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.a;
            AbstractC3045qm abstractC3045qm = (AbstractC3045qm) obj;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(abstractC3045qm, Hn.a) || (abstractC3045qm instanceof C2993om)) {
                fm.b = 1;
                if (interfaceC2025vIEcrQTnpuWeUzy.emit(obj, fm) == objM18390jtfZsNJMlC) {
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
