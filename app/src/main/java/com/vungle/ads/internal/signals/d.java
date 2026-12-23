package com.vungle.ads.internal.signals;

import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.U1;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.model.r3;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar) {
        super(0);
        this.a = jVar;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("unclosedad: ");
        A0 a0 = this.a.b;
        List listC = this.a.b().c();
        S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19662YbLdHgwGPDjtfZsN(List.class, U1.f17840ixm.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(r3.class))));
        N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        sbA.append(a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, listC));
        return sbA.toString();
    }
}
