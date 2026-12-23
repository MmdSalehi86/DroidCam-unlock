package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbn extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public zzgbn(vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new zzgbn(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbn) create((zzgax) obj, (vIEcrQTn) obj2)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        zzgax zzgaxVarM36712RSAaYbLdHg = zzgax.m36712RSAaYbLdHg();
        N.m18281oBRSAaY(zzgaxVarM36712RSAaYbLdHg, "getDefaultInstance(...)");
        return zzgaxVarM36712RSAaYbLdHg;
    }
}
