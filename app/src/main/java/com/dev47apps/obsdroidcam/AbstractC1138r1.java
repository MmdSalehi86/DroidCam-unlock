package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1138r1 implements S1 {
    public final S1 tSerializer;

    public AbstractC1138r1(S1 s1) {
        N.m18278jtfZsNJMlC(s1, "tSerializer");
        this.tSerializer = s1;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        K0 k0M18735RSAaYb = S0.m18735RSAaYb(puweuzyh);
        return k0M18735RSAaYb.mo17854RSAaYb().m16913RSAaYb(this.tSerializer, transformDeserialize(k0M18735RSAaYb.mo17855RSAaYbLdHgwGP()));
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(obj, "value");
        T0 t0M18741oBRSAaY = S0.m18741oBRSAaY(interfaceC2499zyhKqkFVOX);
        t0M18741oBRSAaY.mo18890zyhKqkFVO(transformSerialize(AbstractC1078pn.m21186ixm(t0M18741oBRSAaY.mo18889RSAaYb(), obj, this.tSerializer)));
    }

    public abstract N0 transformDeserialize(N0 n0);

    public N0 transformSerialize(N0 n0) {
        N.m18278jtfZsNJMlC(n0, "element");
        return n0;
    }
}
