package com.inmobi.media;

import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2859ji extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2859ji(ViewGroup viewGroup, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = viewGroup;
        this.b = gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2859ji(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2859ji(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.removeView(this.b);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
