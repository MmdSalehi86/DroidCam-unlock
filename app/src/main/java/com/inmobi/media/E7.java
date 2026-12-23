package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class E7 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy a;

    public E7(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy) {
        this.a = interfaceC2025vIEcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        D7 d7;
        if (viecrqtn instanceof D7) {
            d7 = (D7) viecrqtn;
            int i = d7.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                d7.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                d7 = new D7(this, viecrqtn);
            }
        } else {
            d7 = new D7(this, viecrqtn);
        }
        Object obj2 = d7.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = d7.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.a;
            if (((AbstractC3045qm) obj) instanceof C2993om) {
                d7.b = 1;
                if (interfaceC2025vIEcrQTnpuWeUzy.emit(obj, d7) == objM18390jtfZsNJMlC) {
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
