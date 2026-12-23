package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.puWeUzyh;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements FVOXoBRS {
    public static final j0 a;
    public static final /* synthetic */ C1337vc b;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.AppNode", j0Var, 3);
        c1337vc.m21650DjtfZs("bundle", false);
        c1337vc.m21650DjtfZs("ver", false);
        c1337vc.m21650DjtfZs("id", false);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{ak, ak, ak};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        String strMo17341lCixm;
        String strMo17341lCixm2;
        String strMo17341lCixm3;
        int i;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
            strMo17341lCixm3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 1);
            strMo17341lCixm2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 2);
            i = 7;
        } else {
            strMo17341lCixm = null;
            String strMo17341lCixm4 = null;
            String strMo17341lCixm5 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    strMo17341lCixm5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 1);
                    i2 |= 2;
                } else {
                    if (iMo17986DjtfZsNJMl != 2) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    strMo17341lCixm4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 2);
                    i2 |= 4;
                }
            }
            strMo17341lCixm2 = strMo17341lCixm4;
            strMo17341lCixm3 = strMo17341lCixm5;
            i = i2;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new l0(i, strMo17341lCixm, strMo17341lCixm3, strMo17341lCixm2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        l0 l0Var = (l0) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(l0Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        l0.a(l0Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
