package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.BRSAaYbLdHgwGPDjt;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.puWeUzyh;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements FVOXoBRS {
    public static final e a = new e();
    public static final /* synthetic */ BRSAaYbLdHgwGPDjt b;

    static {
        BRSAaYbLdHgwGPDjt bRSAaYbLdHgwGPDjt = new BRSAaYbLdHgwGPDjt("com.vungle.ads.internal.network.HttpMethod", 2);
        bRSAaYbLdHgwGPDjt.m21650DjtfZs("GET", false);
        bRSAaYbLdHgwGPDjt.m21650DjtfZs("POST", false);
        b = bRSAaYbLdHgwGPDjt;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        return new S1[0];
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        return g.values()[puweuzyh.mo17379hKqkFVOX(b)];
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        g gVar = (g) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(gVar, "value");
        interfaceC2499zyhKqkFVOX.mo17506YbLdHgwGPDjtfZsN(b, gVar.ordinal());
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
