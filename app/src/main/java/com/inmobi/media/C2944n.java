package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.inmobi.media.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2944n extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ InterfaceC3213x9 a;
    public final /* synthetic */ InterfaceC2840j b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2944n(InterfaceC3213x9 interfaceC3213x9, InterfaceC2840j interfaceC2840j, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = interfaceC3213x9;
        this.b = interfaceC2840j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2944n(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2944n(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("AdAudioTracker", "Removing audio volume change listener");
        }
        CopyOnWriteArraySet<WeakReference> copyOnWriteArraySet = C3022q.h;
        InterfaceC2840j interfaceC2840j = this.b;
        for (WeakReference weakReference : copyOnWriteArraySet) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(weakReference.get(), interfaceC2840j)) {
                C3022q.h.remove(weakReference);
            }
        }
        if (C3022q.h.isEmpty()) {
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            InterfaceC3213x9 interfaceC3213x11 = this.a;
            Context context = AbstractC2757fj.a;
            if (context == null) {
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                C3022q.a((Float) null);
            } else if (C3022q.d.compareAndSet(true, false)) {
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).c("AdAudioTracker", "Stopping audio volume tracking");
                }
                C3022q.a(context, interfaceC3213x11);
            } else if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).c("AdAudioTracker", "Audio volume tracking is already stopped");
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
