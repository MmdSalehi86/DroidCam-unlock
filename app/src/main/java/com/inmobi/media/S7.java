package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1936qkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;

/* JADX INFO: loaded from: classes3.dex */
public final class S7 extends AbstractC1936qkFVOXoB implements InterfaceC2598aYbLdHgwGPDj {
    public final /* synthetic */ V7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7(InterfaceC2598aYbLdHgwGPDj.zyhKqkFVOX zyhkqkfvox, V7 v7) {
        super(zyhkqkfvox);
        this.a = v7;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj
    public final void handleException(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Throwable th) {
        InterfaceC3213x9 interfaceC3213x9 = this.a.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "Unhandled exception: " + th.getMessage());
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(th));
    }
}
