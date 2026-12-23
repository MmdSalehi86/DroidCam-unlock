package com.inmobi.media;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3199wl extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;

    public C3199wl(vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3199wl(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3199wl((vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                throw new IllegalStateException(OinyKsWeRKQE.aaiKrL);
            }
        } else {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            String strB = AbstractC2757fj.b();
            if (strB == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strB, AbstractC2757fj.c)) {
                C3027q4 c3027q4 = AbstractC2768g4.a;
                this.a = 1;
                Object objA = C3057r9.a(((C2820i4) AbstractC2768g4.a.b.b.getValue()).a, "config_db", null, this, 6);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
