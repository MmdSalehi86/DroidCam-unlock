package com.inmobi.media;

import android.widget.FrameLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3278zm extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Nm a;
    public final /* synthetic */ FrameLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3278zm(Nm nm, FrameLayout frameLayout, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = nm;
        this.b = frameLayout;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3278zm(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3278zm(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3239y9 c3239y9 = this.a.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "inflate called - adding media player to parent layout");
        }
        Un.a(this.a.j);
        this.b.addView(this.a.j);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
