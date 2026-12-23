package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3123tn implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy a;

    public C3123tn(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy) {
        this.a = interfaceC2025vIEcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        C3097sn c3097sn;
        if (viecrqtn instanceof C3097sn) {
            c3097sn = (C3097sn) viecrqtn;
            int i = c3097sn.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3097sn.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3097sn = new C3097sn(this, viecrqtn);
            }
        } else {
            c3097sn = new C3097sn(this, viecrqtn);
        }
        Object obj2 = c3097sn.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3097sn.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.a;
            Boolean boolM25400zyhKqkFVOX = AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(((EnumC2943mo) obj) == EnumC2943mo.VISIBLE);
            c3097sn.b = 1;
            if (interfaceC2025vIEcrQTnpuWeUzy.emit(boolM25400zyhKqkFVOX, c3097sn) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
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
