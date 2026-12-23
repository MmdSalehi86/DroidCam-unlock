package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class L1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ M1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(M1 m1, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = m1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new L1(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new L1(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.dev47apps.obsdroidcam.Ho, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        M1 m1;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        boolean z = 0;
        z = 0;
        try {
            try {
                M1 m2 = this.a;
                m2.c = m2.a.invoke();
                m1 = this.a;
            } catch (Exception e) {
                e.getMessage();
                m1 = this.a;
            }
            m1.d.set(false);
            z = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            return z;
        } catch (Throwable th) {
            this.a.d.set(z);
            throw th;
        }
    }
}
