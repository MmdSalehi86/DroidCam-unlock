package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1936qkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;

/* JADX INFO: renamed from: com.inmobi.media.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2972o1 extends AbstractC1936qkFVOXoB implements InterfaceC2598aYbLdHgwGPDj {
    public final /* synthetic */ C2998p1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2972o1(InterfaceC2598aYbLdHgwGPDj.zyhKqkFVOX zyhkqkfvox, C2998p1 c2998p1) {
        super(zyhkqkfvox);
        this.a = c2998p1;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj
    public final void handleException(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Throwable th) {
        C3239y9 c3239y9 = this.a.c;
        if (c3239y9 != null) {
            c3239y9.b("AdUnitManager", "Exception: " + AbstractC2015x88314b18.m24458EcrQTnpuWeUzy(th));
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(th));
    }
}
