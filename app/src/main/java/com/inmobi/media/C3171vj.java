package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.vj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3171vj extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;

    public C3171vj(vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C3171vj(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C3171vj((vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3223xj.b, "access$getTAG$p(...)");
            C2938mj c2938mj = C2938mj.a;
            boolean sessionEnabled = AbstractC3223xj.a().getSessionEnabled();
            c2938mj.getClass();
            C2938mj.e = sessionEnabled;
            if (!sessionEnabled) {
                C2938mj.d = null;
            }
            C2938mj.c();
            if (AbstractC2757fj.b() == null || AbstractC3223xj.a().getLocationEnabled()) {
                C3267zb c3267zb = C3267zb.a;
                this.a = 1;
                if (c3267zb.a(this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
