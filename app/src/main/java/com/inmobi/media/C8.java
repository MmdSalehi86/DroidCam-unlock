package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1936qkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;

/* JADX INFO: loaded from: classes3.dex */
public final class C8 extends AbstractC1936qkFVOXoB implements InterfaceC2598aYbLdHgwGPDj {
    public final /* synthetic */ D8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8(InterfaceC2598aYbLdHgwGPDj.zyhKqkFVOX zyhkqkfvox, D8 d8) {
        super(zyhkqkfvox);
        this.a = d8;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj
    public final void handleException(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Throwable th) {
        InterfaceC3213x9 interfaceC3213x9 = this.a.c;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HybridVideoPlayerHandler", "Unhandled exception: " + th.getMessage());
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(th));
    }
}
