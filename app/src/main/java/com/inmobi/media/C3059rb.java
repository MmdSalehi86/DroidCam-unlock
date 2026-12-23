package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3059rb extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C3085sb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3059rb(C3085sb c3085sb, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c3085sb;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3059rb(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3059rb(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3085sb c3085sb = this.a;
        c3085sb.f.onAdLoadFailed(c3085sb.e);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
