package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.inmobi.media.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2892l extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ InterfaceC3213x9 a;
    public final /* synthetic */ InterfaceC2840j b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2892l(InterfaceC3213x9 interfaceC3213x9, InterfaceC2840j interfaceC2840j, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = interfaceC3213x9;
        this.b = interfaceC2840j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2892l(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2892l(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + C3022q.h.size());
        }
        for (WeakReference weakReference : C3022q.h) {
            if (weakReference.get() == null) {
                C3022q.h.remove(weakReference);
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = C3022q.h;
        boolean zIsEmpty = copyOnWriteArraySet.isEmpty();
        copyOnWriteArraySet.add(new WeakReference(this.b));
        InterfaceC2840j interfaceC2840j = this.b;
        Float f = (Float) C3022q.e.get();
        ((C2782gi) interfaceC2840j).a(f != null ? AbstractC2253ZsNJMlC.m25399ixm(N3.a(f.floatValue() * 100.0f)) : null);
        if (zIsEmpty) {
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).c("AdAudioTracker", "Starting audio volume change listener");
            }
            C3022q.a(this.a);
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.a;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).c("AdAudioTracker", "Resuming audio volume change listener");
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
