package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2675ce extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2778ge a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2675ce(C2778ge c2778ge, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2778ge;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2675ce(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2675ce(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            this.a.j.release();
        } catch (Exception e) {
            C3239y9 c3239y9 = this.a.c;
            if (c3239y9 != null) {
                c3239y9.a("NativeMediaPlayer", "Failed to release MediaPlayer", e);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
